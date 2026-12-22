# AnimOff (Fabric, Minecraft 1.21.11)

Меню в игре открывается клавишей **O**. "ВЫКЛ" на кнопке = анимация убрана.
Настройки сохраняются в config/animoff.properties. Fabric API не нужен.

## Как получить .jar

### Способ 1: без установки программ (GitHub)
1. Создайте репозиторий на github.com.
2. Загрузите в него всё содержимое папки animoff, ВКЛЮЧАЯ скрытую папку .github.
   Если через сайт она не загрузилась: Add file -> Create new file, имя .github/workflows/build.yml,
   и вставьте содержимое этого файла.
3. Вкладка Actions -> build -> дождитесь зелёной галочки -> скачайте animoff-jar.

### Способ 2: на компьютере
1. Установите JDK 25.
2. В папке animoff выполните: Windows `gradlew.bat build`, Linux/macOS `./gradlew build`.
3. Файл появится в build/libs/animoff-1.0.0.jar.

## Установка
Поставьте Fabric Loader для 1.21.11 и положите jar в папку mods.

Если сборка упала с ошибкой, пришлите её текст целиком.
