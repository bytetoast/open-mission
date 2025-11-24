package org.example.app.car

import kotlin.random.Random

class RandomGeneratorOne : RandomGenerator {
    override fun generateRandomNumber(): Int {
        val SEED = 10111
        val random = Random(SEED)
        return random.nextInt(10) // 1
    }
}