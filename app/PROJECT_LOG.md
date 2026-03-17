# WGU D308 - Mobile Application Development (Android)
## My Vacation List Project Log
## By Ernest Niiquaye
## Started on March 11th, 2026 Wednesday.

### Commit 1:

1. March 12th, 2026 Thursday at 1pm:
   
   I have begun creating the project. I have created the UI
   for the homepage, vacation list, and vacation detail page.
   The Excursion Detail page could still use some work, but 
   once that is done, setting up the database is next. This
   project is going a lot faster by reviewing the videos
   in the course's "Additional Resources", rather than going
   strictly by the course resources.

2. March 13th, 2026 Friday at 3pm:

   I have recently created the Room Database for the app.
   The Database includes the Entities "Vacation.java" and 
   "Excursion.java". It also includes the DAO interface files "ExcursionDAO"
   and "VacationDAO". It also includes the Database files 
   "Repository" and "VacationDatabaseBuilder". The
   "VacationList" was updated with an option to add example
   vacations and excursions in the menu bar. Testing proved
   that the database is active and functional in the 
   "App Inspection" bar. 

### Commit 2:

   A bug with the "VacationDetails" activity caused the
   floating action button to go to "VacationList"
   instead of "ExcursionDetails". That problem was
   resolved.

   The layouts "excursion_list_item" and "vacation_list_item"
   were both created to show the excursion and vacation items
   for their respective lists. The adapter "VacationAdapter" 
   was also made to show vacations in the "VacationList" 
   Activity. Tests show that it works, even in a basic form.

1. March 14th, 2026 Saturday at 4:30pm:

   The "VacationDatabaseBuilder" class was updated to "Version 2"
   to start fresh with a new set of data. Two new adapters:
   "ExcursionAdapter" and "VacationAdapter" were made to enable
   adding and updating vacations. The Activities "VacationList"
   and "VacationDetails" were made to reflect the updates in the
   database to adding and updating vacations. On the 
   "VacationDetails" activity, the details for each selected
   vacation were shown, and its associated excursions too.
   the id for the recycler view in "activity_vacation_details"
   was changed to a more meaningful name: "excursionRecyclerView".

### Commit 3:

1. March 15th, 2026 Sunday at 6:00pm:
   The Phone simulation Pixel 2 is keeps freezing, which made
   testing difficult, but not impossible. The app can now
   show lists of excursions associated with each vacation, and 
   the details for each excursion. However, but it cannot add 
   new excursions, or update existing ones. More work needs 
   to be done.
   
   the app/simulator Pixel 2 seems to be having trouble connecting to
   the database, which could explain its problems with updating,
   adding, and showing excursions. The simulator "Nexus 7" will
   be used for testing also.
   
   The problem was found, the "vacationID" and "excursionID" 
   information was not going through the activities well,
   because they were misnamed in the intents. That problem
   was solved, and adding/updating excursions works well again.

   New vacations could not add or update excursions. By fixing
   a bug in the adding/updating logic, the problem was solved.
   The "app theme" and "app night theme" were both added to
   git.

### Commit 4:

1. March 16th, 2026 Monday at 3:00pm:
   
   A "DatePicker" has been used to help select dates for Excursions
   in a correct format in "ExcursionDetails."

   Deleting Vacations has been enabled on the app, by updating
   the "VacationDetails" Activity. Validation was added to 
   ensure that vacations with excursions cannot be deleted.
   
   Creating Excursion Notes to share was also added to the app
   by updating the "ExcursionDetails" Activity. Recommended methods
   for sending Excursion Notes include email, gmail, and messages.

   Creating Excursion Notifications was also added to the app
   by updating "ExcursionDetails" Activity. The notification feature
   was added to the "Excursion Details Menu bar". A broadcast receiver
   class called "MyReceiver" was created to enable Excursion
   Notifications. An int variable "numAlert" was added to 
   "Main Activity" to help the app keep track of the number of
   Notifications that were triggered.
   
   A "Spinner" object was add to the "ExcursionDetails" activity to enable
   users to chose which Vacation the Excursion is associated 
   with. The "Vacation" entity was changed to enable vacation
   names to be seen on the spinner instead of hash codes.
   
### Commit 5:

   In the "VacationDetails" activity, the "StartDate" and
   "EndDate" fields were turned into "TextViews" that could
   be changed with "DatePicker" widgets.

   In the "VacationDetails" activity, validation was added
   to ensure the Vacation start date does not come after the
   vacation end date.

   In the "VacationDetails" Activity, the "Share Vacation"
   functionality was added to the menu bar "menu_vacation_details"
   to enable sharing vacation details through "Messages",
   "Gmail", "Bluetooth", and "Drive".

   In the "ExcursionDetails" Activity, the "Delete Excursion"
   functionality was added to the menu bar "menu_excursion_details"
   to enable deleting excursions.

   In the "ExcursionDetails" Activity, the "Save Excursion"
   functionality was updated to include validation that the 
   Excursion start date is within its vacation time.
   
   
   