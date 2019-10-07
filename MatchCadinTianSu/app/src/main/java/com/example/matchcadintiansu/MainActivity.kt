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
import android.app.AlertDialog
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
                setImageButtonsImages(buttonsImages)

            }
        }
        else {
            scramble()
        }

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


    /**
     * This is the event handler for the when an image button is clicked.
     * it checks if its the bad image or how many errors the user has made
     * @param view
     */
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
                setImageButtonsClickable(boardArray, false)
                createEndGameAlertDialog()
            }
            else{
                errorCount++
                view.isClickable = false
                Toast.makeText(this,"Wrong Choice!",Toast.LENGTH_SHORT).show()
            }
        }
    }

    /**
     * creates the alert dialog that lets the user re-scramble
     * the board
     */
    private fun createEndGameAlertDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle(R.string.lose_title)
        builder.setMessage(R.string.lose_game)
        //builder.setPositiveButton("OK", DialogInterface.OnClickListener(function = x))

        builder.setPositiveButton(R.string.scramble) { dialog, which ->
            restartGame()
        }
            // show the AlertDialog
            builder.show()
    }

    /**
     * this function handles the onclick event
     * of the scramble button
     */
    fun scrambleButtonHandler(view: View){
        restartGame()
    }

    /**
     * restarts the game with a 0 error count
     * and scrambles the board
     */
    private fun restartGame(){

        errorCount  = 0
        setImageButtonsClickable(boardArray, true)
        scramble()
    }


    /**
     * resets the images arrays
     * and reposition the images
     */
    private fun scramble() {
        goodImages = setGoodImageArray()
        badImages = setBadImagesArray()
        buttonsImages = putOutlierImage(boardArray, goodImages.shuffle())
        setImageButtonsImages(buttonsImages)
    }

    /**
     * sets the image buttons clickable property depeding on the input
     * @param boardArray
     * @param boolean
     */
    private fun setImageButtonsClickable(boardArray: IntArray, boolean: Boolean){
        for(buttonId in boardArray){
            findViewById<ImageButton>(buttonId).isClickable = boolean
        }
    }

    /**
     * checks if the id corresponds to the id
     * of the image button that has the bad image
     * @param id
     * @return Boolean
     */
    private fun isItBadImage(id: Int):Boolean{
        if(id == boardArray[badImageIndex])
        {
            return true
        }
        return false
    }

    /**
     * puts the outlier image in a random position in the board
     * @param boardArray
     * @param goodImages
     * @return IntArray
     */
    private fun putOutlierImage(boardArray :IntArray, goodImages: IntArray): IntArray{
        var images = goodImages
        val randNum = Random
        var randomPlaceInBoard = randNum.nextInt(IntRange(0,boardArray.size - 1))
        var randomBadImage = randNum.nextInt(IntRange(0, badImages.size - 1))

        badImageIndex = randomPlaceInBoard

        images[badImageIndex] = badImages[randomBadImage]
        return images
    }

    /**
     * default values when we create a new bad images array
     * from scratch
     * @return IntArray
     */
    fun setBadImagesArray() : IntArray{
        var badImagesArray = arrayOf(R.drawable.carrot)

        return badImagesArray.toIntArray()
    }

    /**
     * default values when we create a new good images array
     * from scratch
     * @return IntArray
     */
     fun setGoodImageArray(): IntArray{
        var goodImagesArray = arrayOf(R.drawable.apple, R.drawable.banana,
            R.drawable.orange, R.drawable.pear, R.drawable.pineapple, R.drawable.kiwi,
            R.drawable.lemon, R.drawable.strawberry, R.drawable.watermelon,
            R.drawable.grape)

         return goodImagesArray.toIntArray()
    }

    /**
     * sets the board array to have all the 6
     * ImageButtons ids
     * @return IntArray
     */
    fun setBoardArray() : IntArray{
        var boardIdArray = arrayOf(R.id.image1, R.id.image2, R.id.image3,
            R.id.image4, R.id.image5, R.id.image6)
        return boardIdArray.toIntArray()
    }

    /**
     * sets the image buttons of the app to
     * the image array with the ids that was given
     * @param images
     */
    fun setImageButtonsImages(images :IntArray){
        val randNum = Random
        for (i in 0..boardArray.size - 1){
            //each number represents an image in the image array
            findViewById<ImageButton>(boardArray[i])?.setImageResource(images[i])
        }
    }

    /**
     * and add on method to the IntArray object
     * that shuffles all of is components
     * randomly
     */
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


    fun resetCounters(){

    }

    fun launchAbout(){

    }

    fun launchScores(){

    }

    /**
     * this method will check in which orientation
     * the app is on and will reorientated objects accordingly
     * @param newConfig
     */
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



}
