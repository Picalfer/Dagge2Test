package com.example.dagge2test

class Processor {
    override fun toString() = "AB2024"
}

class Motherboard {
    override fun toString() = "X7 4000"
}

class RAM {
    override fun toString() = "16 GB"
}

data class Computer(
    val processor: Processor,
    val motherboard: Motherboard,
    val ram: RAM
)