package com.example.matchcadintiansu

import android.content.res.Configuration
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.LinearLayout
import kotlin.random.*

class MainActivity : AppCompatActivity() {

    internal var boardArray = Array(6, {it * 1 + 1})

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        boardArray.shuffle()

    }

    fun Array<Int>.shuffle(): Array<Int> {
        val randNum = Random

        for (i in 0..this.size - 1) {
            val tempIndex = randNum.nextInt(this.size - 1)

            val temp = this[i]
            this[i] = this[tempIndex]
            this[tempIndex] = temp
        }
        return this
    }

    fun assignImg(){

    }


    fun resetBoard(){

    }

    fun resetCounters(){

    }

    fun launchAbout(){

    }

    fun launchScores(){

    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        val parentLayout = findViewById<LinearLayout>(R.id.parentLayout)
        val column_row1 = findViewById<LinearLayout>(R.id.column_row1)
        val column_row2 = findViewById<LinearLayout>(R.id.column_row2)

        if(newConfig.orientation === Configuration.ORIENTATION_LANDSCAPE)
        {

        }
    }

    private fun flipBoardLandscape(){

    }

    private fun flipBoardPortrati(){

    }


}
