package com.example.socialsparks

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Declaring variables
        val timeInput = findViewById<EditText>(R.id.timeInput)
        val resetBtn = findViewById<Button>(R.id.resetButton)
        val suggestBtn = findViewById<Button>(R.id.suggestButton)
        val displaySuggest = findViewById<TextView>(R.id.displaySuggest)

        // Add an eventListener, code gets executed when the suggestButton is clicked suggest button
        suggestBtn.setOnClickListener {
            val timeOfDay = timeInput.text.trim().toString().lowercase()//it clears any white space and converts it to string and lowercase

            //Handling any Error that that may occur
            if (timeOfDay.isEmpty()) {
                displaySuggest.text = "INVALID INPUT ENTERED"
                return@setOnClickListener//Stop the code execution
            }
            //check for invalid inputs
            if (timeOfDay!="morning" && timeOfDay!="afternoon" && timeOfDay!="mid-morning" && timeOfDay!="afternoon snack time" && timeOfDay!="dinner" && timeOfDay!="night" ){
                displaySuggest.text = "INVALID INPUT ENTERED"
                return@setOnClickListener//Stop the code execution
            }
            timeInput.error =null
            //Adding the if statement to handle the message displayed on the textview!
            if (timeOfDay == "morning") {
                displaySuggest.text = "Send a Good Morning text to a loved one to brighten their day."
            } else if (timeOfDay == "afternoon") {
                displaySuggest.text = "Send a let's go get lunch."
            } else if (timeOfDay == "mid-morning") {
                displaySuggest.text = "ask them how is your day so far."
            } else if (timeOfDay == "afternoon snack time") {
                displaySuggest.text = "Eat some chocolate coated pretzels."
            }else if (timeOfDay == "dinner"){
                displaySuggest.text = "Call your loved one and ask them about their days "
            }else if  (timeOfDay == "night") {
                displaySuggest.text = "send a good night message. "
            }
        }

          // Add an eventListener, code gets executed when the resetButton is clicked Reset button
          resetBtn.setOnClickListener {
              timeInput.text.clear() // clears input
              timeInput.error =null
              displaySuggest.text = "Suggest" // removes content inside the displaySuggest

              timeInput.requestFocus()
          }
        }
    }