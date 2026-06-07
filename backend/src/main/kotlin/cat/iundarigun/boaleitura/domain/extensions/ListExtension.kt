package cat.iundarigun.boaleitura.domain.extensions

fun <T> List<T>.shiftUp(): List<T> =
    listOf(last()) + dropLast(1)

fun <T> List<T>.shiftDown(): List<T> =
    drop(1) + first()