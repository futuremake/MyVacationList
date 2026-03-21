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
   
### Commit 6:
1. March 17th, 2026, Tuesday, at 11:00pm
   The "Spinner" widget was removed from the "ExcursionDetails"
   Activity, for being unnecessary to the overall app goals.

   The Database version was upgraded from "2" to "3" to start
   the updated app fresh with a new database.

   The Functionality to add sample vacations to the app in 
   "VacationList" Activity was commented out. It was only 
   meant for testing, and was not meant to come with the app.
   To use it in future testing though, the excursion start
   dates were made to be within the vacation start and
   end dates.

   The "MyVacationList" app code was cleansed of unused and
   unnecessary parts/imports.

   The bug in "ExcursionDetails" Activity keeping excursion
   start dates from being updated was fixed, by ensuring
   that the "vacation start and end dates" being used to check
   the excursion start date were not null.

   The bug in "VacationDetails" Activity and "ExcursionDetails"
   Activity keeping the vacation and excursion date months from
   changing was fixed, by changing the date format "mm-dd-yyyy"
   to "MM-dd-yyyy".

   The "Notify Excursions?" function was removed from the app's
   "ExcursionDetails" Activity, for being an unnecessary 
   function to the app's overall goals.

2. March 19th, 2026, Thursday, at 3:00pm:
   
   There was a problem with the "ExcursionDetails" activity,
   discovered while checking the app with the professor. Excursion
   start dates could be outside the vacation start and end dates,
   as long as they were within the month of March. That was because
   the Vacation start and end dates were hardcoded to include the
   beginning of March and the end of March respectively. That
   problem was resolved, by using a new method to fetch the
   vacation start and end dates, and moving the "Repository"
   initialization to near the top of the "onCreate()" method.
   
### Commit 7:
   There was repeated code in the "ExcursionDetails" and the
   "VacationDetails" Activities to process and format the 
   vacation start dates, vacation end dates, and the excursion 
   start dates. That code was declared and initialized in the 
   global variables at the top of the classes.

   The "ExcursionAdapter", "ExcursionDetails", and "VacationDetails"
   Activities had if-statements without closing brackets. The
   brackets were added to the if-statements.

   There was a problem in "VacationDetails" Activity. When updating vacations,
   The vacation start and end dates could be changed to any date, ignoring
   existing excursion dates. That problem was solved by adding
   a new method to check the excursion times, to see if they were
   within the new vacation time, and to reject the change if they
   weren't. 

   In the "VacationDetails" Activity, when sharing vacations,
   The "subject" field was added to the intent that sends 
   data to the sharing apps. Now, when choosing "Gmail",
   the "subject" and "body" fields should automatically
   fill up in the app. It is possible to share vacation
   information with at least the "message" and "gmail"
   apps on a device. Copy and Paste only work to transfer
   the "text" field of the intent data, and nothing else.

   In "menu_vacation_details" and "menu_excursion_details",
   the menu items were converted from icons to drop-down
   menus. This follows the app blueprint, which used dropdown 
   menus for the "VacationDetails" and "ExcursionDetails" 
   Activities. Plus, it is simpler to use than the vague icons.

   In "VacationDetails" Activity, in the "Save Vacations" feature,
   if a vacation has nothing for its title, or its lodging, it
   is not saved. That validation keeps empty vacations from
   using up system resources. Especially since they would be
   difficult to delete.

   In "VacationDetails" Activity, the features for notifying
   vacations, and sharing vacation details have validation
   included. The validation keeps the features from working
   if the vacation hasn't been added yet.

   In "ExcursionDetails" Activity, the feature for notifying
   excursions had validation included. The validation keeps
   the feature from working if the Excursion hasn't been
   added yet.

### Commit 8:
1. March 20th, 2026, Friday, at 2:00pm:
   A new "README" file called "APP_DESCRIPTION.md" was created
   in the "app" folder to describe the app's name and purpose.
   It includes directions on how to use the app, and test that
   it meets standard requirements. It also tells the versions
   of android that can support the signed APK. A link to the
   GitLab Repository was included for review and testing.

### Commit 9:
   An APK file called "app-debug.apk" was created for debugging 
   and testing purposes. An APK file called "app-release.apk" was
   created for release and evaluation by the bosses, if the 
   "app-debug.apk" file passed all tests.
