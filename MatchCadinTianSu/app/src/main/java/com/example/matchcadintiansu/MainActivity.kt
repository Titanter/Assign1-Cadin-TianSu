package com.example.matchcadintiansu

import android.content.res.Configuration
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.core.view.children
import kotlin.random.*
import android.widget.Toast
import android.app.AlertDialog
import android.content.Context
import android.content.SharedPreferences


class MainActivity : AppCompatActivity() {

    internal lateinit var boardArray: IntArray
    internal lateinit var goodImages : IntArray
    internal lateinit var badImages: IntArray
    internal lateinit var badImagesOutline : IntArray
    internal lateinit var buttonsImages: IntArray


    private var selectedBadImage: Int = 0
    private var badImageIndex: Int = 0

    private var gamesPlayed: Int = 0
    private var matchCount: Int = 0
    private var gameErrorCount: Int = 0
    private var errorCount: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        readSharedPreferences()

        boardArray = getBoardArrayValues()

        scramble()

        checkScreenRotation(resources.configuration)

    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle?){
        with(savedInstanceState!!){
            selectedBadImage = getInt(R.string.selectedBadImage.toString())
            badImageIndex = getInt(R.string.badImageIndex.toString())
            matchCount = getInt(R.string.matchCount.toString())
            gamesPlayed = getInt(R.string.gamesPlayed.toString())
            errorCount = getInt(R.string.errorCount.toString())
            gameErrorCount = getInt(R.string.gameErrorCount.toString())
            buttonsImages = getIntArray(R.string.buttonsImages.toString())!!
            setImageButtonsImages(buttonsImages)

        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState?.run{
            putInt(R.string.matchCount.toString(), matchCount)
            putInt(R.string.gamesPlayed.toString(), gamesPlayed)
            putInt(R.string.gameErrorCount.toString(),gameErrorCount)
            putInt(R.string.errorCount.toString(), errorCount)
            putInt(R.string.badImageIndex.toString(), badImageIndex)
            putInt(R.string.selectedBadImage.toString(), selectedBadImage)
            putIntArray(R.string.buttonsImages.toString(), buttonsImages)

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
            matchCount++
            writeToSharedPreferencesInt(R.string.matchCount, matchCount)
            setImageButtonsClickable(boardArray, false)
            //giving the outlier the outline picture
            when(view){
                is ImageButton -> view.setImageResource(badImagesOutline[selectedBadImage])
            }
            createEndGameAlertDialog(R.string.congratulations,R.string.win_choice)
        }
        else
        {
            if(gameErrorCount >= 1)
            {
                gameErrorCount++
                errorCount++
                writeToSharedPreferencesInt(R.string.errorCount, errorCount)
                setImageButtonsClickable(boardArray, false)
                createEndGameAlertDialog(R.string.lose_title, R.string.lose_game)
            }
            else{
                gameErrorCount++
                errorCount++
                writeToSharedPreferencesInt(R.string.errorCount, errorCount)
                view.isClickable = false
                Toast.makeText(this,R.string.lose_choice,Toast.LENGTH_SHORT).show()
            }
        }
    }

    /**
     * creates the alert dialog that lets the user re-scramble
     * the board
     */
    private fun createEndGameAlertDialog(title: Int, message: Int) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle(title)
        builder.setMessage(message)
        //builder.setPositiveButton("OK", DialogInterface.OnClickListener(function = x))

        builder.setPositiveButton(R.string.scramble) { dialog, which ->
            restartGame()
        }
            // show the AlertDialog
            builder.show()
    }


    fun writeToSharedPreferencesInt(id: Int, value :Int){
        val sharedPref = getPreferences(Context.MODE_PRIVATE) ?: return
        with(sharedPref.edit()){
            putInt(id.toString(), value)
            commit()
        }
    }

    fun readSharedPreferences(){
        val sharedPref = getPreferences(Context.MODE_PRIVATE) ?: return
        matchCount = sharedPref.getInt(R.string.matchCount.toString(), 0)
        gamesPlayed = sharedPref.getInt(R.string.gamesPlayed.toString(), 0)
        errorCount = sharedPref.getInt(R.string.errorCount.toString(), 0)
        gameErrorCount = sharedPref.getInt(R.string.gameErrorCount.toString(), 0)

    }


    /**
     * this function handles the onclick event
     * of the scramble button
     * @param view
     */


    /**
     * resets the images arrays
     * and reposition the images
     */
    private fun scramble() {
        gamesPlayed++
        writeToSharedPreferencesInt(R.string.gamesPlayed, gamesPlayed)
        goodImages = getGoodImageArrayValues()
        badImages = getBadImagesArrayValues()
        badImagesOutline = getBadImagesOutlineArrayValues()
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
     * puts the outlier image in a random position in the board.
     * Also sets the badImageIndex property in order to locate later on
     * where the bad image is
     * @param boardArray
     * @param goodImages
     * @return IntArray
     */
    private fun putOutlierImage(boardArray :IntArray, goodImages: IntArray): IntArray{
        var images = goodImages
        val randNum = Random
        var randomPlaceInBoard = randNum.nextInt(IntRange(0,boardArray.size - 1))
        var randomBadImage = randNum.nextInt(IntRange(0, badImages.size - 1))

        selectedBadImage = randomBadImage
        badImageIndex = randomPlaceInBoard

        images[badImageIndex] = badImages[randomBadImage]
        return images
    }

    /**
     * default values when we create a new bad images array
     * from scratch
     * @return IntArray
     */
    fun getBadImagesArrayValues() : IntArray{
        var badImagesArray = arrayOf(R.drawable.carrot, R.drawable.potato)

        return badImagesArray.toIntArray()
    }

    fun getBadImagesOutlineArrayValues():IntArray{
        var badImagesOutline = arrayOf(R.drawable.carrotoutline, R.drawable.potatooutline)

        return badImagesOutline.toIntArray()
    }

    /**
     * default values when we create a new good images array
     * from scratch
     * @return IntArray
     */
     fun getGoodImageArrayValues(): IntArray{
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
    fun getBoardArrayValues() : IntArray{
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

    fun resetButtonHandler(view: View){
        restartGame()
    }

    /**
     * restarts the game with a 0 error count
     * and scrambles the board
     */
    private fun restartGame(){

        gameErrorCount  = 0
        setImageButtonsClickable(boardArray, true)
        scramble()
    }

    fun resetCountersHandler(view: View){
        gameErrorCount = 0
        errorCount = 0
        matchCount = 0
        gamesPlayed = 0
        setImageButtonsClickable(boardArray,true)
        writeToSharedPreferencesInt(R.string.errorCount, errorCount)
        writeToSharedPreferencesInt(R.string.matchCount, matchCount)
        writeToSharedPreferencesInt(R.string.gamesPlayed, gamesPlayed)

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
