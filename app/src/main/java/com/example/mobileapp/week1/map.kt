package com.example.mobileapp.week1

//fun main() {
//    val studentsmarks =mapOf(
//        "ram" to 45,
//        "hari" to 50,
//        "gita" to 40)
//
//    println("enter student name")
//    val input: String =readln().lowercase()
//    println(studentsmarks[input])
//
//
////    mutuable map
//
//    val studentmarks= mutableMapOf("ram" to 50, "shyam" to 45, "gita" to 40)
//
//    studentmarks["ram"]=55
//    studentmarks.put("shyam",80)
//    println("enter student name")
//    val inputs: String =readln().lowercase()
//    println(studentmarks[inputs])
//
//}


//Task

fun main() {
    val taskmean = mapOf("task" to "given work", "words" to "number of letters")
    println("all keys :${taskmean.keys}")
    println("all values :${taskmean.values}")

    val input :String =readln().lowercase()
    println(taskmean[input])

}