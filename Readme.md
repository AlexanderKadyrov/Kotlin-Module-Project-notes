# Описание

Консольное приложение по добавлению заметок в архивы

# FileSystemEntity

В данном консолном приложении основным классом абстракции является data class FileSystemEntity

Данный класс предоставляет абстракцию над архивами и заметками, как будто мы оперируем данными сущностями на уровне файловой системы

```
data class FileSystemEntity(
    val title: String,
    val children: MutableList<FileSystemEntity> = mutableListOf(),
    val level: Int
)
```

FileSystemEntity позволяет вкладывать архивы в архивы, а в архивы заметки, благодаря полю children

По заданию необходимо было реализовать два уровня вложенности для архивов и заметок, данный параметр управляется в константе MAX_LEVEL = 1

```
data class FileSystemEntity(
    val title: String,
    val children: MutableList<FileSystemEntity> = mutableListOf(),
    val level: Int
) {
    companion object {
        const val MAX_LEVEL = 1
    }
}
```

Таким образом, в данный момент консоольное приложение поддерживает два уровня вложенности (0-1), но данный параметр в любое время можно изменить, тем самым расширив функционал приложения, если в будущем понадобится более глубокая вложенность.

# FileSystemEntityBuilder

Так же в приложении есть общий класс билдер FileSystemEntityBuilder, который строит дерево архивов и заметок и выводит информацию на экран

```
class FileSystemEntityBuilder {
    companion object {
        fun build(entity: FileSystemEntity, scanner: Scanner) {}
    }
}
```

# LocalizableString

Все строки для вывода на экран собраны в одном enum LocalizableString

```
enum class LocalizableString(
    val text: String
) {
    ADD_SUCCESSFULLY("Элемент успешно добавлен"),
    LIST_OF_ARCHIVES("Список архивов:"),
    CHOOSE_WRONG("Неверный выбор. Попробуйте снова."),
    CHOOSE_ITEM("Выберите пункт:"),
    INPUT_HEADER("Введите заголовок:"),
    INPUT_TEXT("Введите текст:"),
    ADD_ARCHIVE("Добавить архив."),
    TEXT_NOTE("--- Текст заметки ---"),
    ADD_NOTE("Добавить заметку."),
    BACK("Назад"),
    EXIT("Выход");
}
```

