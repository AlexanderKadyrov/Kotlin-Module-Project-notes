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

    fun log() {
        println("\n${text}\n")
    }
}