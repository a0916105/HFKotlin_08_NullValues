//建立給後面使用的精簡範例類別
class Wolf {
    var hunger = 10
    val food = "meat"

    fun eat() {
        println("The Wolf is eating $food")
    }
}

class MyWolf {
    //屬性也能宣告為nullable
    var wolf: Wolf? = Wolf()

    fun myFunction() {
        //使用安全呼叫(?.)確保不是null時才呼叫
        wolf?.eat()
    }
}

//可以把函式或建構式參數型態宣告為nullable
fun printInt(x: Int?) {
    println(x)
}

//定義函式回傳型態為nullable
fun getAlphaWolf(): Wolf? {
    return Wolf()
}

fun main(args: Array<String>) {
    //nullable型態是可以設為null值的形態
    //宣告nullable型態是在型態的結尾加上?
    var w: Wolf? = Wolf()

    if (w != null) {
        w.eat()
    }

    //使用安全呼叫(?.)確保不是null時才呼叫
    var x = w?.hunger
    println("The value of x is $x")

    //使用?:(Elvis運算子)取代if else
    var y = w?.hunger ?: -1 //if (w != null && w.hunger != null) w.hunger else -1
    println("The value of y is $y")

    //可以串接安全呼叫
    var myWolf = MyWolf()
    myWolf?.wolf?.hunger = 8    //如果myWolf不是null，且wolf不是null，可以取得或設定hunger。否則，使用null或沒有設定(賦值)
    println("The value of myWolf?.wolf?.hunger is ${myWolf?.wolf?.hunger}")

    //可以把函式或建構式參數型態宣告為nullable，這樣就能傳null給它
    printInt(null)

    //建立nullable型態的陣列
    //var myArray: Array<String?> = arrayOf("Hi", "Hello")
    //但陣列初始化時就含null，編譯器會自動保存為nullable型態
    var myArray = arrayOf("Hi", "Hello", null)  //var myArray: Array<String?> = arrayOf("Hi", "Hello", null)
    for (item in myArray) {
        //使用?.let在值不是null時執行程式，然後在let內文使用it來引用它
        item?.let { println(it) }   //if (item != null) { println(it) }
    }

    //使用?.let在值不是null時執行程式，然後在let內文使用it來引用它
    getAlphaWolf()?.let { it.eat() }

    //非null斷言運算子!!會在物件是null時丟出NullPointerException
    w = null
    var z = w!!.hunger
}