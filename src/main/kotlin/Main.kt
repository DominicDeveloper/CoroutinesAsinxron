package org.dominic

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

/**
 * Coroutines (Asinxron dasturlash)
 * Android'da
 * API chaqirish
 * Database o`qish
 * Fayl yuklash
 * bularni main threadda qilsa app qotib qoladi
 * Shuning uchun background thread kerak.
 * Coroutines - bu yengil va oson async usuli hisoblanadi.
 */

/**
 * suspend fun -> bu funktsiya kutishi mumkin ekanligini bildiradi
 */

/**
 * BILISH KERAK BO`LGAN NARSA
 * suspend fun faqat coroutine ichidan yoki boshqa suspend fun ichidan chaqiriladi.
 * Oddiy main() ichidan to`gridan-to`g`ri chaqirib bo`lmaydi
 * IntelliJ(JVM project) uchun oddiy yechim runBlocking{} dan foydalanish
 * yoki main funni suspend funktsiyaga aylantirish
 *
 * runBlocking -> coroutine scope ochib beradi ichida suspend fun chaqirsa bo`ladi
 * main suspend -> mainni suspend qilish zamonaviy usullardan biri agar Kotlin versiya 1.3+
 * bo`lsa, mainni suspend qilish mumkin lekin bular faqat IntelliJ uchun
 * Androidda -> lifecyclesScope.launch{} ishlatiladi yoki ViewModel.launch{} orqali
 */

// CoroutineScope + launch va suspend fun ishlatilishi
fun main() = runBlocking{
    // launchda aloxida ishlatish mumkin
    launch {
        val data = getData()
        println(data)
    }
    println("Natija keldi")
    println(fetchData())
}
suspend fun getData(): String{
    delay(2000) // 2 sekund kutadi
    return "Ma`lumot keldi..."
}

// withContext(Thread almashtirish)
// Androidda eng ko`p ishlatiladigani
/**
 * Dispatchers:
 * Main -> UI
 * IO -> Network / Database
 * Default -> Og`ir hisoblash
 */
suspend fun fetchData(): String{
    return withContext(Dispatchers.IO){
        // background thread
        val data = 100
        "Serverdan javob: $data"
    }
}
// android'da ishlatilishi (ViewModel)
/**
viewModelScope/launch{
    val result = repository.getData()
    _state.value = result
 */

/**
 launch va async farqi
 launch -> natija qaytarmaydi
 async -> natija qaytaradi await() bilan
 */

