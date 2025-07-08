# HW 19.3

## AuthTests

Тесты реализованы на основе методов классов `UiAutomatorAuthScreen` и `UiAutomatorSettingsScreen`.

`logoutTest()` проверяет выход из аккаунта.

`checkNameInSettingsTest()` проверяет подстановку имени в экран настроек после авторизации.

## SearchTests

Тесты реализованы на основе методов классов `EspressoSearchScreen` и `EspressoCatCardScreen`. Добавлена небольшая задержка для загрузки данных.

`positiveSearchTest()` проверяет позитивный исход поиска котиков.

`goToDetailsTest()` проверяет переход из поиска котиков в детали.

## AddCatTests

Тесты реализованы на основе методов класса `EspressoAddCatScreen`. Добавлена небольшая задержка для загрузки данных.

`successfulAddCatTest()` проверяет успешное добавление котика.

`openPhotoPickerTest()` проверяет открытие системного фотопикера для выбора фотографий.

## RatingDetailsTests

Тесты реализованы на основе методов классов `EspressoRatingScreen` и `EspressoCatCardScreen`. Для нажатия системной кнопки назад используется UiAutomator, так
как аналогичный метод из Espresso некорректно работал. Добавлена небольшая задержка для загрузки данных.

`likeTopLikedCatTest()` проверяет возможность лайка топового котика. 

`editTopDislikedCatDescriptionTest()` проверяет редактирование описания кота.

## FavoritesTests

Тесты реализованы на основе методов классов `EspressoFavoritesScreen`, `EspressoRatingScreen` и `EspressoCatCardScreen`. Для нажатия системной кнопки назад используется UiAutomator, так 
как аналогичный метод из Espresso некорректно работал. Добавлена небольшая задержка для загрузки данных.

`addCatToFavoritesFromRatingTest()` проверяет добавление в избранное из перехода в детали через рейтинг.

`removeCatFromFavoritesTest()` проверяет удаление из избранного.

## Требования к запуску

- Kotlin 1.3 или новее
- Android Studio

## Запуск программ

1. Склонировать репозиторий
2. Открыть проект `Meeowle` в Android Studio
3. Перейти в директорию `Meeowle\app\src\androidTest\java\ru\tinkoff\fintech\meowle\hw_19`
4. Щёлкнуть правой кнопкой по нужному тесту в папке `tests`, в открывшейся панели нажать 'Run'

Примечание: `AuthTests` лучше запускать по очереди
