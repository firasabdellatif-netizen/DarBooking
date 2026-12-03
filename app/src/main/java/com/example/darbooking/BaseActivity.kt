package com.example.darbooking

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

open class BaseActivity : AppCompatActivity() {

    private val nom: String
        get() = this::class.java.simpleName

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("LIFECYCLE", "$nom : onCreate")
    }

    override fun onStart() {
        super.onStart()
        Log.d("LIFECYCLE", "$nom : onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFECYCLE", "$nom : onResume")
    }

    override fun onPause() {
        Log.d("LIFECYCLE", "$nom : onPause")
        super.onPause()
    }

    override fun onStop() {
        Log.d("LIFECYCLE", "$nom : onStop")
        super.onStop()
    }

    override fun onDestroy() {
        Log.d("LIFECYCLE", "$nom : onDestroy")
        super.onDestroy()
    }
}