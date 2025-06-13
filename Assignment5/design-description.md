Design Description

Below, each numbered requirement is quoted in full, followed by how it is realized in our UML model and an explanation of the runtime behavior. This document will explain my proposed design for the George P. Burdell’s Job Search Application.

1. Main menu on start

    Requirement: When the app is started, the user is presented with the main menu, which allows the user to (1) enter or edit current job details, (2) enter job offers, (3) adjust the comparison settings, or (4) compare job offers (disabled if no job offers were entered yet).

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

2. Enter or edit current job details

    Requirement (2a): Be shown a user interface to enter (first time) or edit all the details of their current job, which consists of: Title, Company, Location (city + state), Cost of living index, Yearly salary, Yearly bonus, Relocation Allowance, Wellness Fund, Dental Insurance.

        Domain class: Job contains fields for each of the nine data points:

            title: String, company: String

            location: Location (value object with city, state, costOfLivingIndex)

            salary: double, bonus: double, relocationAllowance: double, wellnessFund: double, dentalInsurance: double

        Specialization: CurrentJob extends Job. This inheritance makes it clear that CurrentJob and JobOffer share the same schema but serve different roles.

        UI flow: The form binds directly to a CurrentJob instance: each input maps to a setter on Job or Location.

    Requirement (2b): Be able to either save the job details or cancel and exit without saving, returning in both cases to the main menu.

        Save action: On “Save,” call JobManager.enterCurrentJob(currentJob). The manager stores it in its currentJob field.

        Cancel action: On “Cancel,” discard the CurrentJob instance. The JobManager remains unchanged, and start() returns control to the main loop.

3. Enter job offers

    Requirement (3a):Be shown a user interface to enter all the details of the offer (same fields as current job).

        Domain class: JobOffer extends Job. It inherits all nine fields, ensuring identical data capture.

        UI flow: The same form component as current job is reused, but it constructs a JobOffer.

    Requirement (3b):Be able to either save the job offer details or cancel.

        Save: Call JobManager.addJobOffer(newOffer) to append it to the manager’s offers list.

        Cancel: Discard the JobOffer and return to the menu.

    Requirement (3c):After saving, let the user choose to enter another offer, return to the main menu, or compare the newly saved offer with the current job (if present).

        Post-save menu: UI prompts:

        Add another offer → loop back into the offer-entry flow (handleJobOffers()).

        Return to main menu → break out to start().

        Compare now → call manager.compareJobs(savedOffer, manager.getCurrentJob()) if currentJob exists, otherwise prompt to pick two offers.