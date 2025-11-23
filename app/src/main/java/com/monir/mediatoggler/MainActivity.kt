package com.monir.mediatoggler
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val textView = TextView(this)
        textView.text = "Make sure One Tap Toggle is also installed on" +
                " your Wear OS smartwatch. For the best experience," +
                " assign one of your smartwatch buttons to launch the app" +
                " — giving you a fast, one-tap play/pause control\n"

        textView.textSize = 18f
        textView.gravity = android.view.Gravity.CENTER_VERTICAL or android.view.Gravity.START
        textView.setPadding(55, 50, 50, 50)

        setContentView(textView)
    }
}