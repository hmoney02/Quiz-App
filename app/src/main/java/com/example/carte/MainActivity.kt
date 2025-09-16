package com.example.unobliviate

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var questionEditText: EditText
    private lateinit var correctAnswerEditText: EditText
    private lateinit var wrongAnswer1EditText: EditText
    private lateinit var wrongAnswer2EditText: EditText
    private lateinit var saveButton: Button
    private lateinit var clearButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Jwenn referans eleman yo nan layout la
        questionEditText = findViewById(R.id.questionEditText)
        correctAnswerEditText = findViewById(R.id.correctAnswerEditText)
        wrongAnswer1EditText = findViewById(R.id.wrongAnswer1EditText)
        wrongAnswer2EditText = findViewById(R.id.wrongAnswer2EditText)
        saveButton = findViewById(R.id.saveButton)
        clearButton = findViewById(R.id.clearButton)

        // Mete 'onClickListener' sou bouton yo
        saveButton.setOnClickListener {
            saveQuestion()
        }

        clearButton.setOnClickListener {
            clearFields()
        }
    }

    private fun saveQuestion() {
        // Jwenn valè ki nan bwat tèks yo
        val question = questionEditText.text.toString()
        val correctAnswer = correctAnswerEditText.text.toString()
        val wrongAnswer1 = wrongAnswer1EditText.text.toString()
        val wrongAnswer2 = wrongAnswer2EditText.text.toString()

        // Verifye si tout jaden yo ranpli
        if (question.isBlank() || correctAnswer.isBlank() || wrongAnswer1.isBlank() || wrongAnswer2.isBlank()) {
            Toast.makeText(this, "Tanpri ranpli tout jaden yo.", Toast.LENGTH_SHORT).show()
            return
        }

        // Kòd pou sove kesyon an, pa egzanp nan yon baz done
        // Kounye a, nou jis afiche yon mesaj pou konfime
        Toast.makeText(this, "Kesyon an sove avèk siksè!", Toast.LENGTH_SHORT).show()
    }

    private fun clearFields() {
        // Efase tout enfòmasyon ki nan bwat tèks yo
        questionEditText.text.clear()
        correctAnswerEditText.text.clear()
        wrongAnswer1EditText.text.clear()
        wrongAnswer2EditText.text.clear()

        Toast.makeText(this, "Jaden yo netwaye!", Toast.LENGTH_SHORT).show()
    }
}