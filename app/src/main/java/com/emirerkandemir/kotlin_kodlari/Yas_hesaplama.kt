package com.emirerkandemir.kotlin_kodlari

fun main(){
    print("Dogum yili giriniz :")
    var dogumyili : String = readLine()!!

    print("Simdiki yili giriniz :")
    val simdikiyil : String = readLine()!!
    val sonuc = simdikiyil.toInt() - dogumyili.toInt()
    println("Yasiniz :" + sonuc)
}