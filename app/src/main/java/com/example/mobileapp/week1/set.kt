package com.example.mobileapp.week1

//collectioin of unique elements, duplication are not allowed. can be mutable or immutable

fun main() {
    val numbers =setOf(1,2,3,4,1,3)
    println(numbers)

    val fruits= mutableListOf("apple","mango")
    fruits.add("banana")
    fruits.remove("apple")

    println(fruits)


    val a = setOf(1, 2, 3)
    val b = setOf(3, 4, 5)

// Union – combine both sets
    println(a union b)  // [1, 2, 3, 4, 5]

// Intersection – common elements
    println(a intersect b)  // [3]

// Difference – elements in 'a' but not in 'b'
    println(a subtract b)  // [1, 2]




}