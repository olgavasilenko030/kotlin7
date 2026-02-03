import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    println("Задача 1")
      launch {
        repeat(5) {
            println("Работаю в корутине")
            delay(10)
        }
    }
     repeat(5) {
        println("Работаю в main")
        delay(10)
    }
    println("Задача 2")

    val deferredResult = async {
        println("Начало вычислений")
        delay(1000)
        10
    }

    println("Корутина запущена")

    val result = deferredResult.await()
    println("Результат: $result")
}