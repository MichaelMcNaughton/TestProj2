package com.example.myapplication;

import android.os.Bundle;

import androidx.activity.ComponentActivity;

public class MainActivity extends ComponentActivity{

    //Tracks whether the Activity is currently in the resumed state.
    private boolean appActive = false;

    //Tracks which screen is currently being displayed.
    private String currentScreen = "Splash";

    ///Tracks whether the Activity is currently visible.
    private boolean appVisible = false;

    public boolean isAppVisible(){
        return appVisible;
    }

    public boolean isAppActive(){
        return appActive;
    }

    //Called when the Activity is first created.
    //Initializes the Activity and displays the splash screen.
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);

        showSplash();
    }

    //Called when the Activity becomes visible to the user.
    //Can be used to prepare resources needed by the app.
    @Override
    protected void onStart(){
        super.onStart();
    }

    //Called when the Activity enters the foreground
    //and the user can interact with the app.
    //Can be used to resume animations, sounds,etc.
    @Override
    protected void onResume(){
        super.onResume();

        appActive = true;
    }

    //Called when the Activity loses foreground focus.
    //Can be used to pause animations, sounds, etc.
    @Override
    protected void onPause(){
        super.onPause();

        appActive = false;
    }


    //Called when the Activity is no longer visible to the user.
    //Can be used to stop unnecessary background processes.
    @Override
    protected void onStop(){
        super.onStop();
    }


    //Called when the user returns to the Activity after it was stopped.
    //Prepares the Activity to become visible again.
    @Override
    protected void onRestart(){
        super.onRestart();
    }


    //Called before the Activity is destroyed, when possible.
    //Can be used to release resources and clean up memory.
    @Override
    protected void onDestroy(){
        super.onDestroy();
    }


    public void showSplash(){//Display the SplashScreen

        currentScreen = "Splash";

        AnimatedSplashKt.displaySplash(this);
    }

    public void onSplashFinished(){

        showGreeting();
    }

    public void showGreeting(){//Display the Greeting screen

        currentScreen = "Greeting";

        GreetScreenKt.displayGreeting(this);
    }

    public void showButtonMasher(){//Display the ButtonMasher screen

        currentScreen = "ButtonMasher";

        ButtonMasherKt.displayButtonMasher(this);
    }

    public void openMasher(){

        showButtonMasher();
    }

}