package com.example.matchcadintiansu

import android.app.ActionBar
import android.content.res.Configuration
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.AbsListView
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.core.view.children
import kotlin.random.*
import android.widget.Toast
import com.example.matchcadintiansu.R
import androidx.core.content.ContextCompat


class MainActivity : AppCompatActivity() {

    internal lateinit var boardArray: IntArray
    internal lateinit var goodImages : IntArray
    internal lateinit var badImages: IntArray
    internal lateinit var buttonsImages: IntArray

    private var badImageIndex: Int = 0

    private var errorCount: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        boardArray = setBoardArray()

        if(savedInstanceState != null){
            with(savedInstanceState){

                badImageIndex = getInt("badImageIndex")
                errorCount = getInt("errorCount")
                buttonsImages = getIntArray("imagesArray")!!

            }
        }
        else {
            goodImages = setGoodImageArray()
            badImages = setBadImagesArray()
            buttonsImages = putOutlierImage(boardArray,goodImages.shuffle())
        }

        setImageButtonsImages(buttonsImages)

        checkScreenRotation(resources.configuration)

    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState?.run{
            putInt("errorCount", errorCount)
            putInt("badImageIndex", badImageIndex)
            putIntArray("imagesArray", buttonsImages)

        }
        super.onSaveInstanceState(outState)
    }


    fun imageClicked(view: View) {
        if(isItBadImage(view.id))
        {
            Toast.makeText(this,"GOOD Choice!",Toast.LENGTH_SHORT).show()
        }
        else
        {
            if(errorCount >= 1)
            {
                Toast.makeText(this, "YOU LOST!", Toast.LENGTH_SHORT).show()
            }
            else{
                errorCount++
                view.isClickable = false
                Toast.makeText(this,"Wrong Choice!",Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun isItBadImage(id: Int):Boolean{
        if(id == boardArray[badImageIndex])
        {
            return true
        }
        return false
    }

    fun putOutlierImage(boardArray :IntArray, goodImages: IntArray): IntArray{
        var images = goodImages
        val randNum = Random
        var randomPlaceInBoard = randNum.nextInt(IntRange(0,boardArray.size - 1))
        var randomBadImage = randNum.nextInt(IntRange(0, badImages.size - 1))

        badImageIndex = randomPlaceInBoard

        images[badImageIndex] = badImages[randomBadImage]
        return images
    }

    fun setBadImagesArray() : IntArray{
        var badImagesArray = arrayOf(R.drawable.carrot)

        return badImagesArray.toIntArray()
    }

     fun setGoodImageArray(): IntArray{
        var goodImagesArray = arrayOf(R.drawable.apple, R.drawable.banana,
            R.drawable.orange, R.drawable.pear, R.drawable.pineapple, R.drawable.kiwi,
            R.drawable.lemon, R.drawable.strawberry, R.drawable.watermelon,
            R.drawable.grape)

         return goodImagesArray.toIntArray()
    }

    fun setBoardArray() : IntArray{
        var boardIdArray = arrayOf(R.id.image1, R.id.image2, R.id.image3,
            R.id.image4, R.id.image5, R.id.image6)
        return boardIdArray.toIntArray()
    }

    fun setImageButtonsImages(goodImages :IntArray){
        val randNum = Random
        for (i in 0..boardArray.size - 1){
            //each number represents an image in the image array
            findViewById<ImageButton>(boardArray[i])?.setImageResource(goodImages[i])
        }
    }

    fun IntArray.shuffle(): IntArray {
        val randNum = Random

        for (i in 0..(this.size - 1)) {
            val tempIndex = randNum.nextInt(this.size -1)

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

    /**
     * This class changes the orientation, width and height
     * when the display is rotated to landscape mode.
     * it only needs the parent layout and changes children
     * accordingly
     * @param parentLayout
     */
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

    /**
     * This class changes the orientation, width and height
     * when the display is rotated to portrait mode.
     * it only needs the parent layout and changes children
     * accordingly
     * @param parentLayout
     */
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
