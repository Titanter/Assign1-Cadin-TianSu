package com.example.matchcadintiansu

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class MainActivity : AppCompatActivity() {

    private lateinit var etNumber1: EditText
    private lateinit var etNumber2: EditText
    private lateinit var result: TextView
    internal var num1: Double? = 0.toDouble()
    internal var num2: Double? = 0.toDouble()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun resetBoard(){

    }

    fun resetCounters(){

    }

    fun launchAbout(){

    }

    fun launchScores(){

    }


}
