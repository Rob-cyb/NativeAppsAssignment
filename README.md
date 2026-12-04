App Overview 

 

Developer - Robyn Dominy - 2405308 

App Title – Flower Search 

Core Functionality -  

There is a single screen with a picture and a button that satisfies the must of basic UI 

Clicking the button on screen moves to the next picture shown which is a must for basic interactivity 

When the screen is rotated the screen reconfigures and displays on the horizontal screen to show the must of state management 

On the second screen, in the background I have a lazy column which shows the should component of lists in UI 

A viewModel calls the pictures of the flowers so that it saves between states 

I have 3 screens that the user can move between that shows the should of multi screen navigation 

An API is loaded in from the internet to satisfy the should requirement of Internet Data 

For error handling if there is no wifi for the api list to be loaded a hard coded list shows up instead 

 

UI/UX Design & The View Layer  

 • Orientation Wireframes:  

The app has three separate screens the random flower page, the API page and the final page. 
All three are able to be viewed in landscape and portrait with the screens reorientating with the same layout in both orientations. 

• Compose UI Structure:  

The first page has a button that when pressed, moves between six different pictures of flowers with a button that moves to the next page. 
The second page is a column that loads in data from an API with navigation buttons to move to the next page or back to the first page. 
The final page has radio buttons with different flowers and in the background is a lazy column that loads pictures from the internet with a button that navigates back to the first page. 

 

 

• State Hoisting:  

The stateless composables are FlowerClick, NextPage, BackButton, BackToHomeButton and PlantCardBox. 
State is hoisted within the ViewModels, FlowerApp, ChooseFlower and FlowerGrid. 

• Responsive Design:  

For the first page, I had all of the buttons within the same box but when testing I found that when I rotated the screen from portrait to landscape, the next picture button disappeared. 
I then put the button in a different box and found that I was able to have the button stay in both orientations. 
Both of the other pages were lazy columns which meant that I had no problem with orientation. 

 

MVVM Architecture & State Management  

• The ViewModel:  

I use just the two viewModels called FlowerViewModel and PlantViewModel. 
FlowerViewModel contains a list of pictures that the application uses to click through one at a time, when clicking through the pictures it saves the last known flower and if the screen rotates it keeps the same picture instead of going to the start picture. 
PlantViewModel contains an API that loads a list of plants. 

• Unidirectional Data Flow (UDF):  

For the Unidirectional Data Flow (UDF), the important task is clicking through the different pictures. 
First, the view takes this action and calls onFlowerClick() in the FlowerViewModel. 
The viewmodel works by checking the current index and displaying the corresponding flower, when the button is pressed it adds one to the current index to move to the next flower. 

• The Model (Data Layer):  

The app uses remote data that is pulled from the internet as an API and displayed on the screen, if the internet is unavailable it loads up a hard coded list of three flowers to prevent a blank screen. 

• Schemas:  

The app uses a PerenualApiService to retrieve a JSON payload that has the string fields "Common_name" and "Scientific_name" which are loaded directly into the app to display the plant names. 

 

 

Navigation & Resilience 

The app has three screens to navigate between with navigation buttons at the bottom of each screen. 
There is no data being passed within the screens as I didn't deem it necessary with the kind of app that I was making. 
For error handling, when there is no internet, on the second page three pre-loaded items will load instead of the full API. 

 

Privacy and Security Review  

• Data Privacy & Permissions:  

The app is very basic and requires almost zero system permissions from the user, the only permission that the app needs is access to the internet so that it can load the data of plants from the API but also so that on the third screen, the lazy column can be populated with pictures that is loaded from the internet. 

• Storage & Transmission Security:  

Since there is no data held in the app, there is no way for any sensitive details or personally identifiable information to be stored on the device or app. 
As a result, private user data is never exposed. 

• Compliance Assessment & Remediation:  

The app aligns with several standard android guidelines such as HTTPS transport and others. 
However, there are a few security gaps that were exposed in testing like having the API key pasted in the code which would be fixed by adding it to a .gitinore along with any other secret files. 

 

Tool Review  

 

I built the app in android studio using kotlin and jetpack compose. 
Since I had never used android studio or kotlin before, I relied very heavily on the online course, Android developers for the basics of the app since it was provided by the module coordinator as the easiest source of information as it was made with people who have zero experience much like myself, in mind. 
I found the course easy to follow and it made it so that I was able to get the must requirements of my app done with very little struggle. 
The pace was simple and making example apps helped build my confidence for my assignment. 
As well as the online course, I used online websites such as stackoverflow and geeksforgeeks for additional help with the slightly more complicated parts of my app that i struggled to find code for in android developers.  

I also used code that was provided in class and altered it to fit into my app as it would help me fit the requirements of the assignment but also helped me fix issues I had problems understanding. 

As for AI use, whilst I did do majority of my code myself, there were sometimes where I had 99% of my code but it wasn't giving the expected output or there were persistent errors that would not go away and I could not fix it. 
For part of my API code, I could not figure out the errors I was getting despite consulting several sources so I turned to gemini to help me with that debugging after trying for an hour. 
I wanted to be honest with my work and use no AI but with time moving on and the fact I had access to such tools, I chose to use it. 
