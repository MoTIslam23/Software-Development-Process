Design Description

Below, each numbered requirement is quoted in full, followed by how it is realized in our UML model and an explanation of the runtime behavior. This document will explain my proposed design for the George P. Burdell’s Job Search Application.

1. Main menu on start

    Requirement:When the app is started, the user is presented with the main menu, which allows the user to (1) enter or edit current job details, (2) enter job offers, (3) adjust the comparison settings, or (4) compare job offers (disabled if no job offers were entered yet).

    Realization:

        Entry point: JobComparisonApp is the root class. Its start() method begins the application lifecycle.

        Menu loop pusedo code: Inside start(), a simple loop presents four numbered options:

            1) Enter/Edit Current Job
            2) Enter Job Offers
            3) Adjust Comparison Settings
            4) Compare Job Offers

        Option handling: Switch on the user’s choice:

            switch(choice) {
            case 1: manager.enterCurrentJob(...); break;
            case 2: manager.addJobOffer(...); break;
            case 3: manager.updateSettings(...); break;
            case 4: manager.compareJobs(...); break;
            }

        Disable “Compare”: Before displaying option 4, start() calls manager.getAllJobs().size(). If fewer than two entries exist (one offer plus optional current job), the UI grays out or hides option 4.