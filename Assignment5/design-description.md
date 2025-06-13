Assignment 5 Design Description

Objective: This document will explain my proposed design for the George P. Burdell’s Job Search Application.


1. Main menu on start
    Requirement: When the app is started, the user is presented with the main menu, which allows the user to (1) enter or edit current job details, (2) enter job offers, (3) adjust the comparison settings, or (4) compare job offers (disabled if no job offers were entered yet¹).

        Realization:

            Entry point: JobComparisonApp is the single “entry‐point” class. Its start() method boots the application.

            Menu loop: Inside start(), we display a menu with options 1–4 in a simple loop:

            Pseudo-Code:
            do {
            displayMainMenu()
            choice = readUserChoice()
            switch(choice) {
                case 1: handleCurrentJob();
                    break;
                case 2: handleJobOffers();
                    break;
                case 3: handleSettings();
                    break;
                case 4: handleCompare();
                    break;
            }
            } while(not exit);

            Delegation: Each handler delegates to JobManager:

                Option 1 → JobManager.enterCurrentJob(...)


                Option 2 → JobManager.addJobOffer(...)


                Option 3 → JobManager.updateSettings(...)


                Option 4 → JobManager.compareJobs(...)

            Disable “Compare”: Before showing option 4, start() calls JobManager.getAllJobs(). If fewer than two jobs exist (one offer + optional current job), the UI shows “Compare” grayed-out.
