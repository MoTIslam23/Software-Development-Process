Design Description

Below, each numbered requirement is explained, followed by how it is implemented in my UML model and an explanation of the runtime behavior. This document will explain my proposed design for the George P. Burdell’s Job Search Application.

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

    Summary: The JobComparisonApp class encapsulates the main menu logic, delegating each choice to the JobManager for domain operations. The design ensures the “Compare” option is only available when there are enough jobs, keeping the UI intuitive and context-aware.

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

    Summary: By modeling CurrentJob as a subclass of Job and grouping location fields into a Location value object, the design cleanly captures all required attributes. The save/cancel flow leverages JobManager to maintain consistent state and minimize side effects.

3. Enter job offers

    Requirement (3a): Be shown a user interface to enter all the details of the offer (same fields as current job).

        Domain class: JobOffer extends Job. It inherits all nine fields, ensuring identical data capture.

        UI flow: The same form component as current job is reused, but it constructs a JobOffer.

    Requirement (3b): Be able to either save the job offer details or cancel.

        Save: Call JobManager.addJobOffer(newOffer) to append it to the manager’s offers list.

        Cancel: Discard the JobOffer and return to the menu.

    Requirement (3c): After saving, let the user choose to enter another offer, return to the main menu, or compare the newly saved offer with the current job (if present).

        Post-save menu: UI prompts:

            Add another offer → loop back into the offer-entry flow (handleJobOffers())

            Return to main menu → break out to start().

            Compare now → call manager.compareJobs(savedOffer, manager.getCurrentJob()) if currentJob exists, otherwise prompt to pick two offers.

    Summary: Reusing the JobOffer subclass and the input form streamlines data capture. The post-save branching logic gives users flexible next steps, all orchestrated by JobComparisonApp and JobManager.

4. Adjust the comparison settings

    Requirement: Allow the user to assign integer weights (0–9, default 1) to: salary, bonus, relocation allowance, wellness fund, dental insurance. Must save or cancel.

        Domain class: ComparisonSettings holds five int attributes, each initialized to 1.

        API: JobManager.updateSettings(settings: ComparisonSettings) replaces the manager’s settings object.

        Helper method: settings.getTotalWeight() returns the sum of all five weights for normalization.

        UI flow: Five sliders or numeric inputs. On “Save,” build a new ComparisonSettings and call updateSettings(). On “Cancel,” abandon changes.

    Summary: ComparisonSettings centralizes user-configured weights, and its helper method ensures proper normalization. The clear save/cancel pattern maintains state integrity while offering flexibility.

5. Compare job offers

    Requirement (5a):Show a list of job offers (and current job if present) ranked best to worst, displaying Title and Company.

        Data retrieval: Manager’s getAllJobs() returns a combined list: [currentJob?] + offers.

        Scoring: For each job, ComparisonEngine.computeScore(job, settings) returns a numeric score.

        Result wrapper: ComparisonEngine.compare(list, settings) returns a ComparisonResult containing a Map<Job,double> and getSortedJobs().

        Display: UI iterates ComparisonResult.getSortedJobs() and shows job.title and job.company.

    Requirement (5b):Select two jobs to compare and trigger the comparison.

        UI allows multi-select of two list entries. On confirm, call JobManager.compareJobs(jobA, jobB).

    Requirement (5c):Display a side-by-side table with columns: Title, Company, Location, Yearly salary adjusted for cost of living, Yearly bonus adjusted, RA, WS, DI.

        Columns mapping:

            Title & Company: job.title, job.company

            Location: job.location.city + ", " + job.location.state

            AYS & AYB: job.getAdjustedSalary(), job.getAdjustedBonus() (each divides base amount by costOfLivIndex).

            RA: job.relocationAllowance + 0.05 * AYS.

            WS: job.wellnessFund + 0.10 * AYB.

            DI: job.dentalInsurance.

            Table rendering: The UI loops two jobs and populates rows with the above values.

    Requirement (5d):Offer to compare again or return to the main menu.

        At the end of the comparison screen, prompt “1) Compare two different jobs 2) Main menu”. The choice loops appropriately.

    Summary: The ComparisonEngine and ComparisonResult classes encapsulate all ranking logic. The UI’s three-step flow—ranking list, selecting two jobs, rendering comparison—aligns directly with requirements and keeps domain code decoupled from presentation.

6. Ranking formula

    Requirement: Score = weighted average of AYS + AYB + RA + WS + DI, where RA = allowance + 5% AYS, WS = stipend + 10% AYB, DI = dental amount.

        Encapsulated in ComparisonEngine.computeScore(job, settings):

            AYS = job.getAdjustedSalary()

            AYB = job.getAdjustedBonus()

            RA  = job.relocationAllowance + 0.05 * ays

            WS  = job.wellnessFund    + 0.10 * ayb

            DI  = job.dentalInsurance()

            Read weights (wSalary, etc.) from settings and Compute:

                (wSalary * AYS + wBonus * AYB + wRelocation * RA + wWellness * WS + wDental * DI) / (settings.getTotalWeight())

            Return the resulting double.

    Summary: The ranking algorithm is fully encapsulated in ComparisonEngine, promoting testability and single-responsibility. Using helper methods (getAdjustedSalary, getAdjustedBonus, getTotalWeight) keeps calculations readable and modular.

7. Intuitive & responsive UI

    Requirement: The user interface must be intuitive and responsive.

        GUI layer omitted: Our class diagram focuses on domain and control. In practice, an MVC or similar framework would bind UI controls to JobManager and run heavy computations on worker threads to keep screens responsive.

    Summary: While GUI classes aren’t shown, the clear API boundaries (JobManager, ComparisonEngine) make it straightforward to integrate with a responsive UI framework, keeping presentation and logic decoupled.

8. Single-system constraint

    Requirement: Assume a single system running the app (no communication or saving between devices is necessary).

        All application state is in-memory fields of JobManager (currentJob, offers, settings).

        No persistence, networking, or distributed components are shown. If file I/O were later required, a DAO or repository layer could be introduced without changing the domain model.

    Summary: By retaining all state in memory and omitting persistence, the design meets the single-system requirement. If saving were needed later, it would be a non‐invasive extension via a separate repository layer.

Notes & Rationale Behind Design Choices

    Subclasses for clarity: CurrentJob vs. JobOffer makes intent explicit and can simplify UI labels (“Edit Current Job” vs. “Add Offer”).

    Separation of concerns: ComparisonEngine and ComparisonResult isolate scoring logic from state management (JobManager).

    Value object: Location groups related fields and can be reused or extended (e.g., adding timezone or region later).

    Flexibility: Weights in ComparisonSettings default to 1 but can be changed in bulk or individually. The normalization method (getTotalWeight()) handles zero or mixed weights correctly.

    Scalability: Although designed for a single session, adding persistence (e.g., JSON file or database) would only require changes in a new repository/DAO layer, leaving the domain classes untouched.