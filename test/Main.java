package aopprojecttest;

import aopprojecttest.controller.StartController;
import aopprojecttest.view.StartView;

public class Main {

    public static void main(String[] args) {
            // Initialize the start view
            StartView startView = new StartView();

            // Initialize the start controller with the start view
            new StartController(startView);
       
    }
}
