# E-Bike Manager — Android starter project

Локальное Android-приложение для личного учёта курьеров, договоров рассрочки и фактически полученных платежей.

## Уже реализовано в версии 0.1.0
- Локальная база Room/SQLite без регистрации и облака.
- Карточки курьеров: ФИО, телефон, заметки.
- Договоры: модель и серийный номер велосипеда, цена, первоначальный взнос, срок и плановый ежемесячный платёж.
- Регистрация платежей, включая частичные платежи, с датой и комментарием.
- Главная сводка: количество курьеров/договоров, получено и остаток по зарегистрированным договорам.
- История платежей.

## Технологии
Kotlin, Jetpack Compose, Room, SQLite, Material 3. Min SDK 26 (Android 8.0).

## Сборка APK
1. Установить Android Studio (актуальную стабильную версию) и Android SDK Platform 35.
2. Открыть папку проекта `ebike_manager` в Android Studio.
3. Дождаться Gradle Sync.
4. Выбрать Build → Build Bundle(s) / APK(s) → Build APK(s).
5. APK появится в `app/build/outputs/apk/debug/app-debug.apk`.

## Важные ограничения прототипа
- Пока нет автоматического календаря еженедельных/ежемесячных взносов и вычисления дней просрочки: это следующий этап.
- Плановый платёж в карточке договора пока справочный; график платежей ещё не генерируется автоматически.
- Экспорт/импорт и экран резервного копирования ещё не добавлены.
- Сводка «остаток» рассчитывает цену договора минус первоначальный взнос и зарегистрированные платежи. Это остаток к оплате по цене договора, не бухгалтерская прибыль.
- Не храните в первой версии паспортные данные и фотографии документов. Добавим защищённое хранение только при необходимости.

## Модель данных
- Courier 1—N Contract
- Contract 1—N Payment
- Денежные суммы хранятся целыми копейками, чтобы избежать ошибок округления.
- Время платежа фиксируется при сохранении; будущий этап добавит редактирование и удаление с журналом изменений.

## Build APK in GitHub Actions (without installing Android Studio)

1. Create a private GitHub repository and upload the contents of this project.
2. Open the repository's **Actions** tab.
3. Select **Build Android APK** and press **Run workflow** (or push to `main`).
4. When the workflow finishes, open its run and download the `ebike-manager-debug-apk` artifact.
5. Extract `app-debug.apk`, transfer it to the Android phone, and open it to install. Android may ask you to allow installation from that file manager/browser.

This workflow builds a debug APK. It is suitable for personal testing; a release build should be signed separately before distribution.
