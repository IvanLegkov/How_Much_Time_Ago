fun main() {
    val secAgo: Int = (0..345600).random()
    agoToText(secAgo)
}

fun agoToText(secAgo: Int) {
    println("Пользователь был(а) " + when {
        secAgo < 60 -> "только что"
        secAgo < 3600 -> when {
            secAgo in 300..1200 -> "${secAgo / 60} минут назад"
            (secAgo / 60).toString().last() == '1' -> "${secAgo / 60} минуту назад"
            (secAgo / 60).toString().last() in setOf('2', '3', '4') -> "${secAgo / 60} минуты назад"
            else -> "${secAgo / 60} минут назад"
        }
        secAgo < 86400 -> when {
            secAgo in 18000..72000 -> "${secAgo / 60 / 60} часов назад"
            (secAgo / 60 / 60).toString() in setOf("1", "21") -> "${secAgo / 60 / 60} час назад"
            else -> "${secAgo / 60 / 60} часа назад"
        }
        secAgo < 172800 -> "вчера"
        secAgo < 259200 -> "позавчера"
        else -> "давно"
    })
    println("(Для проверки: сейчас $secAgo секунд / ${secAgo / 60} минут / ${secAgo / 60 / 60} часов)")
}