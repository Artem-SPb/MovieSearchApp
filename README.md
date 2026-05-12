# MovieSearch App 🎬

[English](#-english-description) | [Русский](#-описание-на-русском)

---

## 🌍 English Description
**MovieSearch** is a simple yet powerful Android application that allows users to search for movies using the [OMDb API](http://www.omdbapi.com/). This project was developed to practice networking, asynchronous tasks, modern UI components, and API key security in Android.

### 🚀 Features
* **Real-time Search:** Search movies by title.
* **Dynamic List:** Smooth scrolling and efficient data handling with `RecyclerView`.
* **Networking:** Integration with a REST API using `Retrofit 2`.
* **Image Loading:** High-performance image caching and loading using `Glide`.
* **Security Best Practices:** API keys are secured via `local.properties` and `BuildConfig` (hidden from the public repository).
* **Empty State UX:** Informative placeholders when the app starts or no results are found.

### 🛠 Tech Stack
* **Language:** Kotlin
* **Architecture:** UI + Data Layer
* **Libraries:** Retrofit 2, Gson, Glide, AndroidX, Material Design.

### 🔑 Installation & Security
To run this project, you need a free API key from OMDb.
1. Get your key at [omdbapi.com](http://www.omdbapi.com/apikey.aspx).
2. Create a `local.properties` file in your project root.
3. Add the following line to the file:
   `OMDB_API_KEY=your_key_here`
   *(The app will automatically inject the key during the build process).*

---

## 🇷🇺 Описание на русском
**MovieSearch** — это мобильное приложение для поиска фильмов, работающее с реальной базой данных [OMDb API](http://www.omdbapi.com/). Проект создан для демонстрации навыков работы с сетью, парсингом JSON, построением списков и безопасного хранения ключей авторизации.

### 🎯 Ключевые функции
* **Поиск в реальном времени:** Поиск фильмов по названию на английском языке.
* **Оптимизированные списки:** Использование `RecyclerView` для плавного отображения карточек фильмов.
* **Работа с API:** Реализация асинхронных сетевых запросов через `Retrofit 2`.
* **Загрузка изображений:** Обработка и кэширование постеров с помощью библиотеки `Glide`.
* **Безопасность (Security):** Скрытие API-ключей через `local.properties` и `BuildConfig` по промышленным стандартам.
* **Улучшенный UX:** Грамотная обработка состояний "Пустой экран", "Ничего не найдено" и "Ошибка сети".

### 💻 Стек технологий
* **Язык:** Kotlin
* **Библиотеки:** Retrofit 2, Gson, Glide, Material Components.

### 🔑 Как запустить проект
Для сборки и запуска потребуется бесплатный ключ от OMDb:
1. Получите ключ на [omdbapi.com](http://www.omdbapi.com/apikey.aspx).
2. Создайте файл `local.properties` в корне проекта (если его нет).
3. Добавьте в него строку:
   `OMDB_API_KEY=ваш_ключ_здесь`

---
## 📸 Screenshots / Скриншоты
*(Place the 'app_presentation.png' in the `screenshots/` folder)*

![MovieSearch App Presentation](screenshots/app_presentation.png)


## Author / Автор
**Шенин Артем Валерьевич**
* GitHub: [@Artem-SPb](https://github.com/Artem-SPb)
