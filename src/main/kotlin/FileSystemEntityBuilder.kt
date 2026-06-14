import java.util.Scanner

class FileSystemEntityBuilder {

    companion object {
        fun build(entity: FileSystemEntity, scanner: Scanner) {
            while (true) {
                entity.browseList()

                val input = scanner.nextLine().toIntOrNull()
                if (input == null || input < 1 || input > entity.children.size + 2) {
                    LocalizableString.CHOOSE_WRONG.log()
                    continue
                }

                when (input) {
                    in 1..entity.children.size -> {
                        val entitySelected = entity.children[input - 1]
                        entitySelected.action?.let {
                            it()
                        } ?: run {
                            build(entitySelected, scanner)
                        }
                    }

                    entity.children.size + 1 -> {
                        entity.addObject(scanner)
                    }

                    entity.children.size + 2 -> {
                        break
                    }
                }
            }
        }
    }
}