package com.example.myapplication

import android.app.Activity
import android.os.Bundle
import android.view.WindowManager

class TransparentDialogActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Make the activity finish when touched outside
        setFinishOnTouchOutside(true)
        // Optional: setContentView if you want to show something
        // setContentView(R.layout.dialog_layout)
    }
    override fun onResume() {
        super.onResume()
        // You can log here if needed
    }
}
