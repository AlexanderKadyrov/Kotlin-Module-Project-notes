import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Scanner

data class FileSystemEntity(
    val title: String,
    val children: MutableList<FileSystemEntity> = mutableListOf(),
    val level: Int
) {
    companion object {
        const val MAX_LEVEL = 1
    }

    var action: (() -> Unit)? = null

    fun addObject(scanner: Scanner) {
        LocalizableString.INPUT_HEADER.log()

        val input = scanner.nextLine()
        val title = configureTitle(input)

        val entity = FileSystemEntity(title = title, level = level + 1)
        if (level >= FileSystemEntity.MAX_LEVEL) {
            LocalizableString.INPUT_TEXT.log()
            val message = scanner.nextLine()
            entity.action = {
                LocalizableString.TEXT_NOTE.log()
                println("${message}")
            }
        }
        children.add(entity)

        LocalizableString.ADD_SUCCESSFULLY.log()
    }

    private fun configureTitle(input: String?): String {
        val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")
        val dateTime = LocalDateTime.now().format(formatter)
        if (input == null || input.isEmpty()) {
            return "[${dateTime}]"
        }
        return "${input} [${dateTime}]"
    }
}