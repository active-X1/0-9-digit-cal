package com.activex.quickcalc

import kotlin.math.pow

/** Small, safe arithmetic parser. It never evaluates user input as code. */
class ExpressionParser(private val source: String) {
    private var pos = 0

    fun parse(): Double {
        val value = expression()
        skipSpaces()
        require(pos == source.length) { "Unexpected input" }
        require(value.isFinite()) { "Result is not finite" }
        return value
    }

    private fun expression(): Double {
        var value = term()
        while (true) {
            skipSpaces()
            value = when {
                eat('+') -> value + term()
                eat('-') -> value - term()
                else -> return value
            }
        }
    }

    private fun term(): Double {
        var value = unary()
        while (true) {
            skipSpaces()
            value = when {
                eat('*') || eat('×') -> value * unary()
                eat('/') || eat('÷') -> value / unary()
                nextStartsPrimary() -> value * unary()
                else -> return value
            }
        }
    }

    private fun unary(): Double {
        skipSpaces()
        return when {
            eat('+') -> unary()
            eat('-') -> -unary()
            eat('√') -> kotlin.math.sqrt(unary()).also { require(it.isFinite()) { "Invalid square root" } }
            else -> power()
        }
    }

    private fun power(): Double {
        val base = primary()
        skipSpaces()
        return if (eat('^')) base.pow(unary()) else base
    }

    private fun primary(): Double {
        skipSpaces()
        if (eat('(')) {
            val value = expression()
            skipSpaces()
            require(eat(')')) { "Missing closing bracket" }
            return value
        }
        val start = pos
        var dots = 0
        while (pos < source.length && (source[pos].isDigit() || source[pos] == '.')) {
            if (source[pos] == '.') dots++
            pos++
        }
        require(pos > start && dots <= 1) { "Number expected" }
        return source.substring(start, pos).toDouble()
    }

    private fun nextStartsPrimary(): Boolean {
        skipSpaces()
        return pos < source.length && source[pos] == '('
    }

    private fun eat(c: Char): Boolean {
        if (pos < source.length && source[pos] == c) { pos++; return true }
        return false
    }

    private fun skipSpaces() { while (pos < source.length && source[pos].isWhitespace()) pos++ }

}
