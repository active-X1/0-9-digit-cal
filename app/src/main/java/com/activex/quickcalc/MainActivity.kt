package com.activex.quickcalc

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.TextView
import java.text.DecimalFormat
import kotlin.math.abs

class MainActivity : Activity() {
    private lateinit var expressionView: TextView
    private lateinit var resultView: TextView
    private var expression = ""
    private var justEvaluated = false
    private val formatter = DecimalFormat("0.##########")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(16, 20, 38)
        window.navigationBarColor = Color.rgb(16, 20, 38)
        window.decorView.systemUiVisibility = 0
        buildInterface()
        refresh()
    }

    private fun buildInterface() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(18), dp(22), dp(18))
            background = GradientDrawable(GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(24, 31, 58), Color.rgb(14, 18, 34), Color.rgb(31, 24, 57)))
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val brand = TextView(this).apply {
            text = "QUICKCALC"
            textSize = 14f
            letterSpacing = .18f
            setTextColor(Color.rgb(176, 181, 211))
            typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
        }
        val pill = TextView(this).apply {
            text = "FAST · SIMPLE"
            textSize = 10f
            letterSpacing = .08f
            setTextColor(Color.rgb(179, 166, 255))
            background = rounded(Color.argb(35, 145, 126, 255), 30)
            setPadding(dp(12), dp(7), dp(12), dp(7))
        }
        header.addView(brand, LinearLayout.LayoutParams(0, dp(42), 1f))
        header.addView(pill)
        root.addView(header)

        val display = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.BOTTOM or Gravity.END
            setPadding(dp(18), dp(22), dp(18), dp(20))
            background = rounded(Color.argb(75, 255, 255, 255), 26)
        }
        expressionView = TextView(this).apply {
            textSize = 25f
            setTextColor(Color.rgb(199, 202, 222))
            gravity = Gravity.END
            maxLines = 2
            typeface = Typeface.create("sans-serif", Typeface.NORMAL)
        }
        resultView = TextView(this).apply {
            textSize = 42f
            setTextColor(Color.WHITE)
            gravity = Gravity.END
            maxLines = 1
            typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
            text = "0"
        }
        display.addView(expressionView, LinearLayout.LayoutParams(-1, 0, 1f))
        display.addView(resultView, LinearLayout.LayoutParams(-1, dp(62)))
        root.addView(display, LinearLayout.LayoutParams(-1, 0, 1.15f).apply {
            topMargin = dp(22); bottomMargin = dp(18)
        })

        val keys = arrayOf(
            "C", "( )", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "−",
            "1", "2", "3", "+",
            "√", "0", ".", "^",
            "⌫", "x²", "=", ""
        )
        val grid = GridLayout(this).apply {
            columnCount = 4
            rowCount = 6
            useDefaultMargins = false
        }
        keys.forEachIndexed { index, key ->
            if (key.isEmpty()) {
                grid.addView(View(this), GridLayout.LayoutParams().apply {
                    width = 0; height = dp(2); columnSpec = GridLayout.spec(index % 4, 1f); rowSpec = GridLayout.spec(index / 4)
                })
            } else {
                val button = Button(this).apply {
                    text = key
                    textSize = if (key == "⌫" || key == "( )") 17f else 21f
                    isAllCaps = false
                    stateListAnimator = null
                    minWidth = 0; minimumWidth = 0
                    minHeight = 0; minimumHeight = 0
                    setPadding(0, 0, 0, 0)
                    typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                    setTextColor(when (key) {
                        "=" -> Color.WHITE
                        "C", "( )", "%", "÷", "×", "−", "+", "√", "^", "x²", "⌫" -> Color.rgb(190, 179, 255)
                        else -> Color.rgb(245, 246, 255)
                    })
                    background = rounded(when (key) {
                        "=" -> Color.rgb(117, 93, 235)
                        "C" -> Color.rgb(83, 57, 125)
                        "( )", "%", "÷", "×", "−", "+", "√", "^", "x²", "⌫" -> Color.argb(175, 54, 57, 91)
                        else -> Color.argb(105, 255, 255, 255)
                    }, 19)
                    setOnClickListener { onKey(key) }
                }
                val params = GridLayout.LayoutParams().apply {
                    width = 0
                    height = 0
                    columnSpec = GridLayout.spec(index % 4, 1f)
                    rowSpec = GridLayout.spec(index / 4, 1f)
                    setMargins(dp(5), dp(5), dp(5), dp(5))
                }
                grid.addView(button, params)
            }
        }
        root.addView(grid, LinearLayout.LayoutParams(-1, 0, 2f))

        val footer = TextView(this).apply {
            text = "A little calculator. A lot of speed."
            textSize = 11f
            gravity = Gravity.CENTER
            setTextColor(Color.rgb(123, 130, 163))
            setPadding(0, dp(12), 0, 0)
        }
        root.addView(footer)
        setContentView(root)
    }

    private fun onKey(key: String) {
        when (key) {
            "C" -> { expression = ""; justEvaluated = false }
            "⌫" -> { expression = expression.dropLast(1); justEvaluated = false }
            "=" -> {
                val value = evaluate() ?: return
                expression = format(value)
                justEvaluated = true
            }
            "( )" -> {
                if (expression.count { it == '(' } > expression.count { it == ')' } && expression.isNotEmpty()) expression += ")"
                else expression += "("
                justEvaluated = false
            }
            "%" -> { expression += "/100"; justEvaluated = false }
            "x²" -> { expression = if (expression.isNotEmpty()) "($expression)^2" else expression; justEvaluated = false }
            else -> {
                if (justEvaluated && (key.firstOrNull()?.isDigit() == true || key == "." || key == "√")) expression = ""
                expression += when (key) { "×" -> "×"; "÷" -> "÷"; "−" -> "-"; else -> key }
                justEvaluated = false
            }
        }
        refresh()
    }

    private fun evaluate(): Double? = try {
        if (expression.isBlank()) null else ExpressionParser(expression).parse()
    } catch (_: Exception) { null }

    private fun refresh() {
        expressionView.text = if (expression.isEmpty()) "" else expression
        val value = evaluate()
        resultView.text = when {
            expression.isEmpty() -> "0"
            value != null -> format(value)
            else -> ""
        }
    }

    private fun format(value: Double): String {
        if (abs(value) >= 1e12 || (value != 0.0 && abs(value) < 1e-8)) return String.format("%.5g", value)
        return formatter.format(value)
    }

    private fun rounded(color: Int, radius: Int) = GradientDrawable().apply {
        setColor(color); cornerRadius = dp(radius).toFloat()
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
