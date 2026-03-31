package com.example.assignment1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //UI components
        val timeInput = findViewById<EditText>(R.id.timeInput)
        val tvSuggestion = findViewById<TextView>(R.id.tvSuggestion)
        val btnEnter = findViewById<Button>(R.id.btnEnter)
        val btnReset = findViewById<Button>(R.id.btnReset)

        //OnClickListener
        btnEnter.setOnClickListener {
            val input = timeInput.text.toString().trim().lowercase()

            val message = when (input) {
                "morning" -> "send a 'Good morning' text to a family member."
                "mid-morning" -> "Reach out to a collegue with a quick 'Thank you'."
                "afternoon" -> "share a funny meme or interesting link with a friend."
                "afternoon snack time" -> "send a quick 'thinking of you' message."
                "dinner" -> "call a friend or relative for a 5-minute catch up."
                "after dinner", "night" -> "leave a thoughtful comment on a friends post."
                else -> "Please type in your time of day"
            }
            tvSuggestion.text = message
        }
        //reset button functions
        btnReset.setOnClickListener {
            timeInput.text.clear()
            tvSuggestion.text = ""
        }
    }
}