package ru.netology

fun main(){
    println(agoToText(0, "Alex"))
    println(agoToText(65, "Vasya"))
    println(agoToText(3_480, "Oleg"))
    println(agoToText(10_800, "Crazy Frog"))

}


//1 час это 3600 секунд
fun agoToText(seconds: Int, name: String ) = when {
    (seconds < 60) -> "$name was there just now" //was there just now был(а) только что "через переводчик"
    (seconds in 61..3600) -> {
        val minutes = seconds / 60
        "$name was $minutes there a minute ago" // was there a minute ago - был(а)  минут назад "через переводчик"
    }
    //2,3,4 часа
    (seconds === 3600 || (seconds === 75_600)) -> "$name was there an hour ago" //was there an hour ago - был(а) час назад "через переводчик"

    ((seconds in 7_200..14_400) || (seconds === 82_800) || (seconds===79_200) || (seconds === 85_400)) -> {
        val hors = seconds / 3_600
        "$name $hors was there an hour ago" // был(а) часа назад
    }
    (seconds in 18_000 .. 72_000) -> {
        val hours = seconds / 3_600
        "$name $hours was there hours ago" //was there hours ago был(а) часов назад -
    }
    seconds in 86_401..172_800 -> "$name I was there yesterday"
    seconds in 172_801..259_200 -> "$name I was there the day before yesterday"
    else -> "$name I was there a long time ago"


}


//fun user (name: String) = when (name){
//    "Alex" -> 60
//    "Вася" -> 3_599
//    "Олег" -> 3_600
//    "Женя :)" -> 3_600
//    "Александр" -> 7_200
//    "Crazy Frog" ->  10_800
//    else -> 0.0
//}