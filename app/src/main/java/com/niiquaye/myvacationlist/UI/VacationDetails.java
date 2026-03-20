package com.niiquaye.myvacationlist.UI;

import android.app.AlarmManager;
import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.niiquaye.myvacationlist.R;
import com.niiquaye.myvacationlist.database.Repository;
import com.niiquaye.myvacationlist.entities.Excursion;
import com.niiquaye.myvacationlist.entities.Vacation;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class VacationDetails extends AppCompatActivity {

    String title;
    String lodging;
    String startDate;
    String endDate;
    String description;
    int vacationID;

    EditText editTitle;
    EditText editLodging;
    TextView editStartDate;
    TextView editEndDate;
    EditText editDescription;

    Repository repository;

    Vacation currentVacation;
    int numExcursions;

    DatePickerDialog.OnDateSetListener calStartDate;
    DatePickerDialog.OnDateSetListener calEndDate;
    final Calendar myCalendarStart = Calendar.getInstance();
    final Calendar myCalendarEnd = Calendar.getInstance();

    String myFormat = "MM-dd-yyyy";
    SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_details);

        repository = new Repository(getApplication());

        FloatingActionButton excurAddButton = findViewById(R.id.addExcursionButton);
        editTitle = findViewById(R.id.vacationName);
        editLodging = findViewById(R.id.vacationLodging);
        editStartDate = findViewById(R.id.vacationStartDate);
        editEndDate = findViewById(R.id.vacationEndDate);
        editDescription = findViewById(R.id.vacationDescription);

        vacationID = getIntent().getIntExtra("id", -1);
        title = getIntent().getStringExtra("title");
        lodging = getIntent().getStringExtra("lodging");
        startDate = getIntent().getStringExtra("startDate");
        endDate = getIntent().getStringExtra("endDate");
        description = getIntent().getStringExtra("description");
        currentVacation = null;

        editTitle.setText(title);
        editLodging.setText(lodging);
        editStartDate.setText(startDate);
        editEndDate.setText(endDate);
        editDescription.setText(description);



        editStartDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Date date;
                // Initialize the date value
                String info = editStartDate.getText().toString();
                if (info.equals("")) { info = "03-01-2026"; }
                try {
                    myCalendarStart.setTime(sdf.parse(info));
                } catch (ParseException e) {
                    throw new RuntimeException(e);
                }
                new DatePickerDialog(VacationDetails.this, calStartDate,
                        myCalendarStart.get(Calendar.YEAR), myCalendarStart.get(Calendar.MONTH),
                        myCalendarStart.get(Calendar.DAY_OF_MONTH)).show();
            }
        });

        calStartDate = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                myCalendarStart.set(Calendar.YEAR, year);
                myCalendarStart.set(Calendar.MONTH, month);
                myCalendarStart.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                updateStartDateLabel();
            }
        };

        editEndDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Initialize the date value
                String info = editEndDate.getText().toString();
                if (info.equals("")) { info = "03-31-2026"; }
                try {
                    myCalendarEnd.setTime(sdf.parse(info));
                } catch (ParseException e) {
                    throw new RuntimeException(e);
                }
                new DatePickerDialog(VacationDetails.this, calEndDate,
                        myCalendarEnd.get(Calendar.YEAR), myCalendarEnd.get(Calendar.MONTH),
                        myCalendarEnd.get(Calendar.DAY_OF_MONTH)).show();
            }
        });

        calEndDate = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                myCalendarEnd.set(Calendar.YEAR, year);
                myCalendarEnd.set(Calendar.MONTH, month);
                myCalendarEnd.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                updateEndDateLabel();
            }
        };


        excurAddButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VacationDetails.this, ExcursionDetails.class);
                intent.putExtra("vacationID", vacationID);
                intent.putExtra("vacationStartDate", editStartDate.getText().toString());
                intent.putExtra("vacationEndDate", editEndDate.getText().toString());
                startActivity(intent);
            }
        });

        RecyclerView recyclerView = findViewById(R.id.excursionRecyclerView);
        final ExcursionAdapter excursionAdapter = new ExcursionAdapter(this);
        recyclerView.setAdapter(excursionAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Excursion> filteredExcursions = new ArrayList<>();
        for (Excursion e : repository.getmAllExcursions()) {
            if (e.getVacationID() == vacationID) {
                filteredExcursions.add(e);
                break;
            }
        }
        excursionAdapter.setExcursions(filteredExcursions);
    }

    public void updateStartDateLabel() {
        editStartDate.setText(sdf.format(myCalendarStart.getTime()));
    }

    public void updateEndDateLabel() {
        editEndDate.setText(sdf.format(myCalendarEnd.getTime()));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_vacation_details, menu);
        return true;
    }

    @Override
    protected void onResume() {

        super.onResume();
        RecyclerView recyclerView = findViewById(R.id.excursionRecyclerView);
        final ExcursionAdapter excursionAdapter = new ExcursionAdapter(this);
        recyclerView.setAdapter(excursionAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Excursion> filteredExcursions = new ArrayList<>();
        for (Excursion e : repository.getmAllExcursions()) {
            if (e.getVacationID() == vacationID) {
                filteredExcursions.add(e);
                break;
            }
        }
        excursionAdapter.setExcursions(filteredExcursions);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.shareVacay) {
            // Vacation vacation = null;

            if (vacationID == -1) {
                Toast.makeText(this, "We can't share a vacation that doesn't exist.",
                        Toast.LENGTH_LONG).show();
                return true;
            }

            for (Vacation v : repository.getmAllVacations()) {
                if (v.getVacationID() == vacationID) { currentVacation = v; }
                break;
            }

            String excursionDetails = "\n\n Excursion Details: ";

            if (vacationID != -1) {
                Intent sentIntent = new Intent();
                sentIntent.setAction(Intent.ACTION_SEND);
                sentIntent.putExtra(Intent.EXTRA_TITLE, currentVacation.getVacationTitle() +
                        " Vacation details: ");
                sentIntent.putExtra(Intent.EXTRA_SUBJECT, currentVacation.getVacationTitle() +
                        " - Vacation Details");

                for (Excursion excur : repository.getmAllExcursions()) {
                    if (excur.getVacationID() == vacationID) {
                        excursionDetails += "\n Title: " + excur.getExcursionTitle();
                        excursionDetails += "\n Start Date: " + excur.getExcursionStartDate() + "\n";

                    }
                }

                sentIntent.putExtra(Intent.EXTRA_TEXT,
                        " \n Title: " + currentVacation.getVacationTitle() +
                                " \n Lodging: " + currentVacation.getLodging() +
                                " \n StartDate: " + currentVacation.getVacationStartDate() +
                                " \n EndDate: " + currentVacation.getVacationEndDate() +
                                " \n Description: " + currentVacation.getVacationDescription() +
                                excursionDetails);
                sentIntent.setType("text/plain");
                Intent shareIntent = Intent.createChooser(sentIntent, null);
                startActivity(shareIntent);
            }
            else {
                Toast.makeText(VacationDetails.this, "No can do, give us a vacation " +
                        "to share first.", Toast.LENGTH_LONG).show();
            }

            return true;
        }

        if (item.getItemId() == R.id.saveVacay) {

            if (myCalendarStart.after(myCalendarEnd)) {
                Toast.makeText(VacationDetails.this, "Start dates can't come after " +
                        "end dates, unless you have a time machine.", Toast.LENGTH_LONG).show();
                return true;
            }

            if (editTitle.getText().toString().equals("") || editTitle.getText() == null) {
                Toast.makeText(VacationDetails.this, "We can't save a vacation " +
                        "without a name!", Toast.LENGTH_LONG).show();
                return true;
            }

            if (editLodging.getText().toString().equals("") || editLodging.getText() == null) {
                Toast.makeText(VacationDetails.this, "We can't save a vacation " +
                        "without a place to stay!", Toast.LENGTH_LONG).show();
                return true;
            }

            Vacation vacation;
            if (vacationID == -1) {
                if (repository.getmAllVacations().size() == 0) { vacationID = 1; }
                else vacationID = repository.getmAllVacations()
                        .get(repository.getmAllVacations().size() - 1).getVacationID() + 1;
                vacation = new Vacation(vacationID, editTitle.getText().toString(),
                        editLodging.getText().toString(), editStartDate.getText().toString(),
                        editEndDate.getText().toString(), editDescription.getText().toString());
                repository.insert(vacation);
                this.finish();
            }
            else {
                if (!checkExcursionDates(vacationID)) {
                    Toast.makeText(this, "Make sure your vacation time is within " +
                            "your excursion time!", Toast.LENGTH_LONG).show();
                    return true;
                }

                vacation = new Vacation(vacationID, editTitle.getText().toString(),
                        editLodging.getText().toString(), editStartDate.getText().toString(),
                        editEndDate.getText().toString(), editDescription.getText().toString());
                repository.update(vacation);
                this.finish();
            }
            return true;
        }

        if (item.getItemId() == R.id.deleteVacay) {

            for (Vacation vacay : repository.getmAllVacations()) {
                if (vacay.getVacationID() == vacationID) { currentVacation = vacay; }
            }

            numExcursions = 0;
            for (Excursion excur : repository.getmAllExcursions()) {
                if (excur.getVacationID() == vacationID) { numExcursions++; }
            }

            if (numExcursions == 0) {
                repository.delete(currentVacation);
                Toast.makeText(VacationDetails.this, "Just removed " +
                        currentVacation.getVacationTitle() + ".", Toast.LENGTH_LONG).show();
                VacationDetails.this.finish();
            }
            else {
                Toast.makeText(VacationDetails.this, "Sorry, can't delete a " +
                        "vacation with excursions.", Toast.LENGTH_LONG).show();
            }

            return true;
        }

        if (item.getItemId() == R.id.notifyVacay) {

            if (vacationID == -1) {
                Toast.makeText(this, "We can't notify a vacation that doesn't exist.",
                        Toast.LENGTH_LONG).show();
                return true;
            }

            for (Vacation v : repository.getmAllVacations()) {
                if (v.getVacationID() == vacationID) {
                    currentVacation = v;
                    break;
                }
            }

            if (currentVacation == null) {
                return false;
            }

            String vStartDate = currentVacation.getVacationStartDate();
            String vEndDate = currentVacation.getVacationEndDate();
            Date myStartDate = null;
            Date myEndDate = null;

            try {
                myStartDate = sdf.parse(vStartDate);
                myEndDate = sdf.parse(vEndDate);
            } catch (ParseException e) {
                Toast.makeText(VacationDetails.this, "You want us to remind you? " +
                        "Give us dates to do so!", Toast.LENGTH_LONG).show();
                throw new RuntimeException(e);
            }

            try {

                // Notification for the Start Date
                long trigger = myStartDate.getTime();
                Intent intent = new Intent(VacationDetails.this, MyReceiver.class);
                intent.putExtra("key", currentVacation.getVacationTitle() + ": Let the " +
                        "Vacation begin!");
                PendingIntent sender = PendingIntent.getBroadcast(VacationDetails.this,
                        ++MainActivity.numAlert, intent, PendingIntent.FLAG_IMMUTABLE);
                AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
                alarmManager.set(AlarmManager.RTC_WAKEUP, trigger, sender);

                // Notification for the End Date
                trigger = myEndDate.getTime();
                intent = new Intent(VacationDetails.this, MyReceiver.class);
                intent.putExtra("key", currentVacation.getVacationTitle() + ": It's the " +
                        "last day of your Vacation. Make it count!");
                sender = PendingIntent.getBroadcast(VacationDetails.this,
                        ++MainActivity.numAlert, intent, PendingIntent.FLAG_IMMUTABLE);
                alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
                alarmManager.set(AlarmManager.RTC_WAKEUP, trigger, sender);

            } catch (Exception e) {
                Toast.makeText(VacationDetails.this, "Sorry, our notification " +
                        "machine has broken down. Please try again when it's fixed.",
                        Toast.LENGTH_LONG).show();
                throw new RuntimeException(e);
            }

        }

        if (item.getItemId() == android.R.id.home) {
            this.finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    public boolean checkExcursionDates(int vacationID){

        List<Excursion> excursions = new ArrayList<>();
        for (Excursion e : repository.getmAllExcursions()) {
            if (e.getVacationID() == vacationID) {
                excursions.add(e);
            }
        }

        Date vacayStart;
        Date vacayEnd;
        Date excurStart;

        try {
            vacayStart = sdf.parse(editStartDate.getText().toString());
            vacayEnd = sdf.parse(editEndDate.getText().toString());
        } catch (ParseException e) {
            Toast.makeText(this, "Sorry, an error has occurred. Please try " +
                    "again later.", Toast.LENGTH_LONG).show();
            throw new RuntimeException(e);
        }

        for (Excursion e : excursions) {
            try {
                excurStart = sdf.parse(e.getExcursionStartDate());
            } catch (ParseException ex) {
                Toast.makeText(this, "Sorry, an error has occurred. Please try " +
                        "again later.", Toast.LENGTH_LONG).show();
                throw new RuntimeException(ex);
            }
            if (excurStart.before(vacayStart) || excurStart.after(vacayEnd)) {
                return false;
            }
        }

        return true;
    }

}