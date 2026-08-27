//建立給後面使用的精簡範例類別
class Wolf {
    var hunger = 10
    val food = "meat"

    fun eat() {
        println("The Wolf is eating $food")
    }
}

fun main(args: Array<String>) {
    //nullable型態是可以設為null值的形態
    //宣告nullable型態是在型態的結尾加上?
    var w: Wolf? = Wolf()

    if (w != null) {
        w.eat()
    }
}