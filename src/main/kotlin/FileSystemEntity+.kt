fun FileSystemEntity.actionTitle(): String {
    return if (level < FileSystemEntity.MAX_LEVEL) {
        LocalizableString.ADD_ARCHIVE.text
    } else {
        LocalizableString.ADD_NOTE.text
    }
}

fun FileSystemEntity.goBackTitle(): String {
    return if (level < FileSystemEntity.MAX_LEVEL) {
        LocalizableString.EXIT.text
    } else {
        LocalizableString.BACK.text
    }
}

fun FileSystemEntity.browseList() {
    println("\n--- ${title} ---\n")

    children.forEachIndexed { index, entity ->
        println("${index + 1}. ${entity.title}")
    }
    println("${children.size + 1}. ${actionTitle()}")
    println("${children.size + 2}. ${goBackTitle()}")

    LocalizableString.CHOOSE_ITEM.log()
}