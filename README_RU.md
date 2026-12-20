# BrawlDodgeAI — исправленный Android-проект

## Что исправлено
- Упрощена сборка: Java + стандартные Android API, без Kotlin и Jetpack Compose.
- Модуль `:app` подключён в `settings.gradle.kts`.
- Убраны дополнительные библиотеки приложения, чтобы не требовать их скачивания из Maven.
- Добавлен Gradle Wrapper с Gradle 8.9.

## Структура
`settings.gradle.kts` и папка `app/` находятся в корне проекта.
Файл модуля: `app/build.gradle.kts`.

## Открытие
1. Распакуйте архив полностью.
2. В Android Studio откройте именно папку `BrawlDodgeAI_Fixed`, в которой лежит `settings.gradle.kts`.
3. Дождитесь загрузки Gradle и синхронизации.
4. Соберите APK через Build → Build APK(s).

APK обычно появится в `app/build/outputs/apk/debug/app-debug.apk`.

## Важно
Это базовый автономный тренажёр. Он не распознаёт настоящий экран Brawl Stars и не управляет персонажем в сетевых матчах.
Если среда Code On The Go не умеет скачивать Gradle или Android Gradle Plugin, сборка всё равно не запустится до появления доступа к нужным инструментам.


## Сборка APK через GitHub Actions (без компьютера)
1. Создайте репозиторий на github.com и загрузите туда содержимое этой папки.
2. Откройте вкладку Actions в репозитории и разрешите запуск workflows, если GitHub попросит.
3. Workflow `Build Android APK` запускается автоматически после загрузки в ветку `main`. Его также можно запустить вручную через Run workflow.
4. После успешного запуска откройте завершённый workflow run и скачайте artifact `BrawlDodgeAI-debug-apk`.
5. Распакуйте скачанный artifact ZIP — внутри будет `app-debug.apk`.

GitHub Actions собирает APK на облачном сервере; телефон нужен только для загрузки проекта и APK.
