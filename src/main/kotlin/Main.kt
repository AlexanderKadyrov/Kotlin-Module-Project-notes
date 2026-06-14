import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    val rootFileSystemEntity = FileSystemEntity(title = LocalizableString.LIST_OF_ARCHIVES.text, level = 0)

    FileSystemEntityBuilder.build(rootFileSystemEntity, scanner)
}