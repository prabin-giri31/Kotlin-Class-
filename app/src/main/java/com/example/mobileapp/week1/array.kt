package com.example.mobileapp.week1

fun main() {
    var age1= ArrayList<Int>()
    age1.add(1)
    age1.add(1,20)
    age1.add(5)

    var age2=arrayListOf<Int>(5,6,10)

    var name=arrayListOf<String>("Prabin","Rasrim","Sandhya","Himanshu")
    name.add(1,"prabin")
    name.addFirst("hari")

    name.remove("hari")
    name.removeAt(2)

    print(name)

    var name1=arrayListOf<Any>(5,8,"Prabin","Giri")
    name1.add(5)
    name1.removeAt(1)

    print(name1)


}