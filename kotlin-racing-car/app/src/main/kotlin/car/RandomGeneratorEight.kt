package org.example.app.car

import kotlin.random.Random

class DefaultRandomGenerator : RandomGenerator {
    override fun generateRandomNumber(): Int {
        val SEED = 101010
        val random = Random(SEED)
        println(random.nextInt(10))
        return random.nextInt(10)
    }
}