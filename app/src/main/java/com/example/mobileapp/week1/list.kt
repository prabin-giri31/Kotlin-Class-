package com.example.mobileapp.week1

fun main() {
    val number: List<String> = listOf("hello","hi","bye","good")

    println("Number of elements: ${number.size}")
    println("Third element is :${number.get(3)}")

//    mutable list {where list can be chnaged}

    val fruits =mutableListOf("apple", "mango", "banana","orange")
   fruits.add("grapes")
    println(fruits)

//    immutable list{where list cannot be changed or modified}
    val numbers =listOf("one", "two", "three")
    println(numbers)
}

