# Social-SparkExplanation of my Social Sparks app 

https://youtu.be/BBeZukf0Y7k
• Package name: this is the name of the app, 
com.example.social sparks. It helps Android organize your 
files. 
![948dae96-f8c3-46d4-9c40-2d7673068de3](https://github.com/user-attachments/assets/4aca902f-691c-4651-b2a5-0f7647d73d03)



• Import Statements: everything that begins with “import” tells 
kotlin what tools you want to use e.g. (Buttons, Editing Text 
and Text View) all for either clicking where the user types and 
where the output is placed. 
• Class MainActivity: AppCompatActivity() is the main screen of 
the app which gives your app basic Android features. 
• OnCreate() funtion: override fun onCreate (Saved 
InstanceState: Bundle?) { 
This only runs when the app starts it's where you set everything 
• Setting the Layout: SetContentView (R.layout.activivty_main), 
it connects your Kotlin code to you XML design (UI). 
• Declaring variables (linking UI to code): 
Everything starting with “Val” is used to declare variables time 
Input is where the user types in morning, afternoon etc. 
a. resetBtn is the reset button  
b. SuggestBtn is the button to get suggestions  
c. DisplaySuggest shows the results  
And findViewById connects your code to things or items in your 
layout  
• Button click listener: suggestBtn.setOnClick { 
When the suggest button is clicked, the code must run. 
• Getting user input: val timeOfDay 
=timeInput.text.trim().toString(). lowercase() 
1. It gets what the user has typed. 
2. trim () removes the spaces  
3. toString () converts to text  
4. lowercase () everything is in small letters  
e.g. “Night” becomes “night” 
if (timeOfDay ! = ”morning” 
&& ...return@setOnClickListener } 
It checks if the user typed in something that the code does 
not allow (!= means “not equal to”) 
&& means “AND” 
If the input is not any of the given suggestions morning, 
afternoon etc. It will show “INVALID INPUT ENTERED” 
and return@setOnClickListener stops code immediately. 
and to remove any old error message timeInput.error = null 
is there to help.  
If/else if (this is your main decision logic)  
And lastely your reset button will run the code and clear 
what ever suggestion was placed as the output as well as 
the input for later use.  
SUMMARY 
This app basically takes input from the user and when the button is 
clicked it reads the input given then its cleans by removing spaces 
and making everything lowercase and the last step is to give a 
suggestion to the user on what to do or say to keep communication 
and social life balanced.
