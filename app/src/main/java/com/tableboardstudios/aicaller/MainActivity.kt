package com.tableboardstudios.aicaller

import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prefs = getSharedPreferences("ai_caller", MODE_PRIVATE)
        status = findViewById(R.id.status)

        val callFo = findViewById<MaterialButton>(R.id.call_fo)
        val textFo = findViewById<MaterialButton>(R.id.text_fo)
        val message = findViewById<EditText>(R.id.message)
        val setNumber = findViewById<MaterialButton>(R.id.set_number)
        val openWajo = findViewById<Button>(R.id.open_wajo)

        callFo.setOnClickListener { dial() }
        textFo.setOnClickListener { text() }
        setNumber.setOnClickListener { askForNumber() }
        openWajo.setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://wajo.ai")))
        }

        refreshStatus()
    }

    private fun foNumber(): String = prefs.getString("fo_number", "") ?: ""

    private fun refreshStatus() {
        val saved = foNumber()
        status.text = if (saved.isBlank()) {
            getString(R.string.status_no_number)
        } else {
            getString(R.string.status_number, saved)
        }
    }

    private fun dial() {
        val number = foNumber()
        if (number.isBlank()) {
            Toast.makeText(this, R.string.set_number_first, Toast.LENGTH_SHORT).show()
            askForNumber()
            return
        }
        startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number")))
    }

    private fun text() {
        val number = foNumber()
        if (number.isBlank()) {
            Toast.makeText(this, R.string.set_number_first, Toast.LENGTH_SHORT).show()
            askForNumber()
            return
        }
        val body = findViewById<EditText>(R.id.message).text.toString()
        val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:$number")).apply {
            putExtra("sms_body", body)
        }
        startActivity(intent)
    }

    private fun askForNumber() {
        val input = EditText(this).apply {
            inputType = InputType.TYPE_CLASS_PHONE
            hint = getString(R.string.number_hint)
            setText(foNumber())
        }
        AlertDialog.Builder(this)
            .setTitle(R.string.number_dialog_title)
            .setMessage(R.string.number_dialog_message)
            .setView(input)
            .setPositiveButton(R.string.save) { _, _ ->
                prefs.edit().putString("fo_number", input.text.toString().trim()).apply()
                refreshStatus()
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }
}
