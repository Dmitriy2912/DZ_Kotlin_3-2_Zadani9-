

fun main(){
    val proba = cardcalculation(40_000.0,  "Visa")
    println(proba)
}




fun cardcalculation ( amountOfTransfers: Double,  card: String) = when {


    //amountOfTransfers > 0 -> {
     //   "The transfer amount must be more than 0" //Сумма перевода должна быть больше 0
   // }

    amountOfTransfers > 150_000.0 -> {
        "Daily limit" //Суточный лимит
    }
    amountOfTransfers  > 600_000.0 -> {
        "Monthly limit exceeded" // Превышен месячный лимит
    }

    //мастер кард
    amountOfTransfers <= nameCard("MasterCard") -> {
        val fee = amountOfTransfers * 0.006 + 20.0
        "$card commission $fee rub."
    }

    amountOfTransfers <= 75_000.0 -> {
        "$card commission-free" //без комиссии
    }

    //Visa
    amountOfTransfers >= 0 ->  {
        val free = amountOfTransfers * nameCard("Visa")
        val free2 = if (free < 35) 35.0 else free
        "$card  commission $free2"
    }


    else -> {"$card  commission-free"}

}

fun nameCard(card: String) = when (card) {
    "MasterCard" -> 75_000.0
    "Visa" -> 0.0075
    else -> 0.0 // карта мир без комиссии

}