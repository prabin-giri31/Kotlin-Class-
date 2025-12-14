package com.example.mobileapp.week1

fun main() {
    // ----- Arithmetic Operators -----
    var a = 10
    var b = 3

    println("Arithmetic Operators:")
    println("a + b = ${a + b}")
    println("a - b = ${a - b}")
    println("a * b = ${a * b}")
    println("a / b = ${a / b}")
    println("a % b = ${a % b}")

    // ----- Assignment Operators -----
    println("\nAssignment Operators:")
    a += 5     // a = a + 5
    println("a += 5 → $a")
    a -= 2     // a = a - 2
    println("a -= 2 → $a")
    a *= 3     // a = a * 3
    println("a *= 3 → $a")
    a /= 4     // a = a / 4
    println("a /= 4 → $a")

    // ----- Comparison Operators -----
    println("\nComparison Operators:")
    println("a == b → ${a == b}")
    println("a != b → ${a != b}")
    println("a > b  → ${a > b}")
    println("a < b  → ${a < b}")
    println("a >= b → ${a >= b}")
    println("a <= b → ${a <= b}")

    // ----- Logical Operators -----
    println("\nLogical Operators:")
    val x = true
    val y = false
    println("x && y → ${x && y}")
    println("x || y → ${x || y}")
    println("!x → ${!x}")

    // ----- Increment & Decrement -----
    println("\nIncrement & Decrement:")
    var count = 5
    println("count++ → ${count++}")  // prints 5, then becomes 6
    println("++count → ${++count}")  // increments first, prints 7
    println("count-- → ${count--}")  // prints 7, then becomes 6
    println("--count → ${--count}")  // decrements first, prints 5

    // ----- Range Operator -----
    println("\nRange Operator:")
    for (i in 1..5) {
        print("$i ")
    }

    // ----- Type Checking Operators -----
    println("\n\nType Checking:")
    val name = "Prabin"
    println("name is String → ${name is String}")
    println("name !is Int → ${name !is Int}")
}
