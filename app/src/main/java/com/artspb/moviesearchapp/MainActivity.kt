package com.artspb.moviesearchapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    // Ссылка на сервер OMDb. Использую https, так как Android блокирует незащищенный трафик.
    private val imdbBaseUrl = "https://www.omdbapi.com"

    // Инициализирую Retrofit. Добавляю конвертер Gson, чтобы он сам превращал JSON в мои объекты Movie.
    private val retrofit = Retrofit.Builder()
        .baseUrl(imdbBaseUrl)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // Создаю сервис для запросов на основе моего интерфейса IMDbApi.
    private val imdbService = retrofit.create(IMDbApi::class.java)

    // Вьюшки, которые буду инициализировать позже в onCreate.
    private lateinit var searchButton: Button
    private lateinit var queryInput: EditText
    private lateinit var placeholderMessage: TextView
    private lateinit var moviesList: RecyclerView

    // Список для хранения найденных фильмов и мой адаптер для RecyclerView.
    private val movies = ArrayList<Movie>()
    private val adapter = MoviesAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Устанавливаю заголовок экрана, чтобы пользователь понимал, где находится.
        title = "Поиск фильмов"

        // Привязываю переменные к элементам из XML-разметки.
        placeholderMessage = findViewById(R.id.placeholderMessage)
        searchButton = findViewById(R.id.searchButton)
        queryInput = findViewById(R.id.queryInput)
        moviesList = findViewById(R.id.moviesRecyclerView)

        // Настраиваю список: передаю ему массив и задаю вертикальное отображение.
        adapter.movies = movies
        moviesList.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        moviesList.adapter = adapter

        // Сразу при запуске вывожу подсказку, чтобы экран не выглядел пустым (Empty State).
        showMessage("Введите название фильма на английском\n(например: Inception, Matrix, Batman)", "")

        // Логика нажатия на кнопку поиска.
        searchButton.setOnClickListener {
            val query = queryInput.text.toString()

            if (query.isNotEmpty()) {
                // ВАЖНО: Вместо хардкода строки с ключом я использую BuildConfig.
                // Теперь мой ключ лежит в local.properties и не попадет на GitHub.
                imdbService.findMovie(BuildConfig.OMDB_API_KEY, query).enqueue(object : Callback<MoviesResponse> {

                    override fun onResponse(call: Call<MoviesResponse>, response: Response<MoviesResponse>) {
                        if (response.isSuccessful) {
                            movies.clear() // Удаляю результаты предыдущего поиска.
                            val body = response.body()

                            // OMDb возвращает поле Response как строку "True", если всё ок.
                            if (body?.response == "True" && body.results != null) {
                                movies.addAll(body.results)
                                adapter.notifyDataSetChanged()
                                showMessage("", "") // Скрываю заглушки, показываю список.
                            } else {
                                // Если сервер ответил, но фильмов нет (например, опечатка), вывожу ошибку от API.
                                showMessage(body?.errorMessage ?: "Ничего не найдено", "")
                            }
                        } else {
                            // Ошибка самого сервера (например, 500 или 404).
                            showMessage("Что-то пошло не так", "Код ошибки: ${response.code()}")
                        }
                    }

                    // Этот метод сработает, если, например, у пользователя пропал интернет.
                    override fun onFailure(call: Call<MoviesResponse>, t: Throwable) {
                        showMessage("Ошибка связи с сервером", t.message ?: "")
                    }
                })
            }
        }
    }

    /**
     * Моя функция-помощник. Она умеет:
     * 1. Показывать текстовое сообщение по центру экрана.
     * 2. Очищать список, если произошла ошибка.
     * 3. Выводить Toast с техническими деталями для отладки.
     */
    private fun showMessage(text: String, additionalMessage: String) {
        if (text.isNotEmpty()) {
            placeholderMessage.visibility = View.VISIBLE
            placeholderMessage.text = text
            movies.clear()
            adapter.notifyDataSetChanged()

            if (additionalMessage.isNotEmpty()) {
                Toast.makeText(applicationContext, additionalMessage, Toast.LENGTH_LONG).show()
            }
        } else {
            // Если текст пустой, значит данные загружены успешно — прячу сообщение.
            placeholderMessage.visibility = View.GONE
        }
    }
}


