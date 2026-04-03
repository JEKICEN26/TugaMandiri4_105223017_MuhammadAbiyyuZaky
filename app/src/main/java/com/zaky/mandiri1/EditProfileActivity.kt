package com.zaky.mandiri1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class EditProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        val etEditName = findViewById<EditText>(R.id.etEditName)
        val btnSave = findViewById<Button>(R.id.btnSave)

        val currentName = intent.getStringExtra("CURRENT_NAME")
        etEditName.setText(currentName)

        btnSave.setOnClickListener {
            val updatedName = etEditName.text.toString()
            val resultIntent = Intent()
            resultIntent.putExtra("UPDATED_NAME", updatedName)
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}