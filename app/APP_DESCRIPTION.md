# My Vacation List App Description / How-To Guide

## By Ernest Niiquaye

## Western Governors University (WGU)

## Started on March 20th, 2026

Hello user! Thank you for downloading the "MyVacationList" app! If you 
want to know why this app exists, or if you need help
learning how to use it, you have come to the right place!

### Purpose
The purpose of this app is to help people plan out their
vacations on the go, and store them for later. Everyone needs a break from their
busy schedules in America today, but those same schedules
keep people from sitting down and planning them. From
the developer's personal experience, spending too much 
time day after day on work can drastically reduce performance.
There are also plenty of places in America and beyond that
most Americans never see, but don't have time to plan to
see it. This app is meant to make things easier for people
to plan, share, and remind themselves of vacations that
they need, whether they want to admit it or not.

### Directions
This app works like many other mobile applications, it is
touch-screen compatible, with buttons to press and a
keyboard to use. To be specific, though, It has four
screens: A Home page, a Vacation List page, a Vacation Details
page, and an Excursion Detail page.

1. The Home page is pretty simple enough. It's the first thing
   that comes up whenever you use the app, and it tells the app's
   name (in a funny way). It also has a short description of
   what it does, and it has a button on the bottom to actually
   go to the list.

2. The Vacation List page lists the names of vacations saved
   on the app's in-device database. It also includes a 
   floating action button on the lower right side to add more
   vacations.

3. The Vacation Details page shows the details of the selected 
   vacation, and a list of its included excursions. It comes
   when clicking on a vacation or adding new vacations. It has 
   features in the menu bar for saving, deleting, sharing, and 
   notifying vacations.
   
   If a Vacation is clicked, the page is populated with its saved
   details, and a list of its excursions. The Vacation's title
   is shown in an editable text box, along with the vacation's lodging 
   and description. The start and end dates however, are chosen
   with a "date-picker" widget, where the user chooses the date on a
   calendar for the vacation. To share the vacation details with others,
   or to create alerts to remind users about their vacations, it
   must be saved first. Note that vacations cannot be saved
   without all fields being filled out, or with start dates coming
   after end dates. Deleting is disabled for vacations with excursions
   in the excursion list. A vacation can not be saved if its start and
   end dates are outside of its excursions' start dates. Funny error 
   messages will come up instead.

   If the floating action add vacation button is clicked however,
   the Vacation Details page will come up with empty details. Users 
   must add the details themselves - they can't ask AI to do it for
   them. That includes the title, lodging, start date, end date, and
   description. A Vacation can not be saved if it doesn't have all of
   the fields filled out, or if the start date comes after the end date.
   sharing, notifying, and deleting is disabled for unsaved vacations.
   funny messages come up instead.

4. The Excursion details page shows the details of the selected
   excursion in the vacation details page. It can be opened by clicking
   on an existing excursion, or the floating action add excursion
   button. It has features in the menu bar for saving, deleting, and
   notifying excursions.
   
   If an Excursion is clicked, the page is populated with it's saved
   details. The Excursion Title is shown in an editable text box, along
   with its description. The start date however, is chosen with a 
   "date-picker" widget, pre-set to the middle of March, the month this app
   was made. New excursions can not be notified, or deleted. New excursions
   can not be saved if the start date is outside its vacation date, or if
   all fields are not filled out. Funny messages come up instead.

### Deployment Information
The signed Android Package Kit (APK) works for a device's Software 
Development Kit (SDK) of 24 and above. In other words, the software
must have an Android version of at least 8.0. However, notification features
may not work for devices with SDKs less than 26. This app also works
for Android versions up to 16.0 (APK level 36). About 99.2 percent
of devices can support the app.

### Link to GitLab
If you want to take a look at the code for this app, and make 
suggestions for future releases, here is the link:
https://gitlab.com/wgu-gitlab-environment/student-repos/eniiqua/d308-mobile-application-development-android/-/tree/working_branch?ref_type=heads

Happy vacation planning! A good work ethic is good, but remember
to take care of yourself too!
