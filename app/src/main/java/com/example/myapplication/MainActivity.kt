package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        Log.d("Harsh MainActivity", "onCreate called")
        supportFragmentManager.beginTransaction().add(
            R.id.fragment_container_view, BlankFragment.newInstance("", "")
        ).addToBackStack(null)
            .commit()


        supportFragmentManager.beginTransaction().add(
            R.id.fragment_container_view, BlankFragment2.newInstance("", "")
        ).addToBackStack(null)
            .commit()

        supportFragmentManager.beginTransaction().add(
            R.id.fragment_container_view, BlankFragment3.newInstance("", "")
        ).addToBackStack(null)
            .commit()

        val btnShowDialog = findViewById<Button>(R.id.btn_show_dialog)
        btnShowDialog.setOnClickListener {
            val intent = Intent(this, TransparentDialogActivity::class.java)
            startActivity(intent)
        }

//        val intent = Intent(this, MainActivity2::class.java)
//        intent.putExtra("key", "value")
//        startActivity(intent)
    }

    override fun onStart() {
        super.onStart()
        Log.d("Harsh MainActivity", "onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d("Harsh MainActivity", "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d("Harsh MainActivity", "onPause called")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("Harsh MainActivity", "onRestart called")
    }

    override fun onStop() {
        super.onStop()
        Log.d("Harsh MainActivity", "onStop called")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d("Harsh MainActivity", "onSaveInstanceState called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("Harsh MainActivity", "onDestroy called")
    }

}