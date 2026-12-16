
package com.memoryx.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(16, 21, 31)
    private val panel = Color.rgb(29, 41, 56)
    private val blue = Color.rgb(36, 121, 208)
    private val white = Color.WHITE
    private val muted = Color.rgb(145, 164, 188)

    private lateinit var result: TextView
    private lateinit var input: EditText
    private lateinit var type: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 20)
            setBackgroundColor(bg)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        fun text(value: String, size: Float, color: Int): TextView {
            return TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
            }
        }

        fun heading(value: String) {
            content.addView(
                text(value, 13f, muted).apply {
                    setPadding(0, 22, 0, 10)
                    typeface = Typeface.DEFAULT_BOLD
                }
            )
        }

        fun button(value: String, action: () -> Unit) {
            content.addView(Button(this).apply {
                text = value
                setTextColor(white)
                setBackgroundColor(blue)
                setOnClickListener { action() }
            })
        }

        content.addView(text("◈  MemoryX", 27f, white).apply {
            typeface = Typeface.DEFAULT_BOLD
        })

        content.addView(text(
            "ANDROID ARM64 MEMORY ANALYZER",
            11f, muted
        ))

        heading("SYSTEM STATUS")

        content.addView(text(
            "●  Application ready",
            15f, Color.rgb(80, 210, 140)
        ))

        heading("TEST APPLICATION")

        content.addView(text(
            "Memory analysis is limited to the built-in demo.",
            13f, muted
        ))

        heading("MEMORY SCANNER")

        input = EditText(this).apply {
            hint = "Enter search value"
            setHintTextColor(muted)
            setTextColor(white)
            setSingleLine(true)
            setPadding(16, 12, 16, 12)
            setBackgroundColor(panel)
        }

        content.addView(input)

        type = Spinner(this).apply {
            adapter = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_spinner_dropdown_item,
                listOf("Integer", "Float", "Double")
            )
        }

        content.addView(type)

        button("START DEMO SCAN") {
            val value = input.text.toString()

            if (value.isBlank()) {
                result.text = "Enter a value first."
            } else {
                result.text =
                    "DEMO RESULT\n\n" +
                    "Value: $value\n" +
                    "Type: ${type.selectedItem}\n\n" +
                    "This is a simulated result, not a real memory scan."
            }
        }

        heading("SCAN RESULTS")

        result = text(
            "No results yet.\nRun a demo scan to continue.",
            14f, white
        )

        result.setPadding(16, 20, 16, 20)
        result.setBackgroundColor(panel)

        content.addView(result)

        heading("TOOLS")

        button("HEX VIEWER") {
            result.text = "Hex Viewer\nDemo mode."
        }

        button("POINTER ANALYZER") {
            result.text = "Pointer Analyzer\nDemo mode."
        }

        button("SCAN HISTORY") {
            result.text = "No scan history yet."
        }

        content.addView(text(
            "\nMemoryX v1.0 | ARM64\nEducational test environment",
            11f, muted
        ))

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }
}
