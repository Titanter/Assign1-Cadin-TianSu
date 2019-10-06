package com.example.matchcadintiansu

import android.app.ActionBar
import android.content.res.Configuration
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.LinearLayout
import androidx.core.view.children
import kotlin.random.*
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    internal var boardArray = Array(6, {it * 1 + 1})

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        boardArray.shuffle()

        checkScreenRotation(resources.configuration)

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
    private fun checkScreenRotation(newConfig: Configuration) {

        val parentLayout = findViewById<LinearLayout>(R.id.parentLayout)

        if(newConfig.orientation === Configuration.ORIENTATION_LANDSCAPE)
        {
            rotateLandscape(parentLayout)
        }
        else if(newConfig.orientation === Configuration.ORIENTATION_PORTRAIT)
        {
            rotatePortrait(parentLayout)
        }
    }

    private fun rotateLandscape(parentLayout: LinearLayout){
        parentLayout.orientation = LinearLayout.VERTICAL
        //rotating the two main horizontal linear layouts
        for(subParentLayout in parentLayout.children)
        {
            when(subParentLayout){
                is LinearLayout ->{
                    subParentLayout.orientation = LinearLayout.HORIZONTAL
                    subParentLayout.layoutParams.width= LinearLayout.LayoutParams.MATCH_PARENT
                    subParentLayout.layoutParams.height = 0
                    //setting up the width and height so it doesn't disappear because of weights
                    for(childLayout in subParentLayout.children)
                    {
                        childLayout.layoutParams.height = LinearLayout.LayoutParams.MATCH_PARENT
                        childLayout.layoutParams.width = 0
                    }
                }
            }
        }
    }

    private fun rotatePortrait(parentLayout: LinearLayout){
        parentLayout.orientation = LinearLayout.HORIZONTAL
        //rotating the two main horizontal linear layouts
        for(subParentLayout in parentLayout.children)
        {
            when(subParentLayout){
                is LinearLayout ->{
                    subParentLayout.orientation = LinearLayout.VERTICAL
                    subParentLayout.layoutParams.height = LinearLayout.LayoutParams.MATCH_PARENT
                    subParentLayout.layoutParams.width= 0
                    //setting up the width and height so it doesn't disappear because of weights
                    for(childLayout in subParentLayout.children)
                    {
                        childLayout.layoutParams.width = LinearLayout.LayoutParams.MATCH_PARENT
                        childLayout.layoutParams.height = 0
                    }
                }
            }
        }
    }

    private fun flipBoardLandscape(){

    }

    private fun flipBoardPortrati(){

    }


}
