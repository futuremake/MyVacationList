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

import com.niiquaye.myvacationlist.R;
import com.niiquaye.myvacationlist.database.Repository;
import com.niiquaye.myvacationlist.entities.Excursion;
import com.niiquaye.myvacationlist.entities.Vacation;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ExcursionDetails extends AppCompatActivity {

    String title;
    String startDate;
    String description;
    int excursionID;
    int vacationID;

    EditText excursionTitle;
    TextView excursionStartDate;
    EditText excursionDescription;

    Repository repository;

    DatePickerDialog.OnDateSetListener calDate;
    final Calendar myCalendarStart = Calendar.getInstance();
    Excursion currentExcursion;
    Calendar myCalendarVacationStart = Calendar.getInstance();
    Calendar myCalendarVacationEnd = Calendar.getInstance();
    String vacationStartDate;
    String vacationEndDate;

    String myFormat = "MM-dd-yyyy"; // The date format
    SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_excursion_details);

        repository = new Repository(getApplication());

        excursionTitle = findViewById(R.id.excursionTitle);
        excursionStartDate = findViewById(R.id.excursionStartDate);
        excursionDescription = findViewById(R.id.excursionDescription);

        excursionID = getIntent().getIntExtra("excursionID", -1);
        vacationID = getIntent().getIntExtra("vacationID", -1);
        title = getIntent().getStringExtra("title");
        startDate = getIntent().getStringExtra("startDate");
        description = getIntent().getStringExtra("description");
        getVacationDates(vacationID);
        excursionTitle.setText(title);
        excursionStartDate.setText(startDate);
        excursionDescription.setText(description);

        excursionStartDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Date date;
                // Get value from other screen, but I am going to hard code it right now
                String info = excursionStartDate.getText().toString();
                if (info.equals("")) { info = "03-01-2026"; }
                try {
                    myCalendarStart.setTime(sdf.parse(info));
                }
                catch (ParseException e) {
                    e.printStackTrace();
                }
                new DatePickerDialog(ExcursionDetails.this, calDate,
                        myCalendarStart.get(Calendar.YEAR), myCalendarStart.get(Calendar.MONTH),
                        myCalendarStart.get(Calendar.DAY_OF_MONTH)).show();
            }
        });

        calDate = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                myCalendarStart.set(Calendar.YEAR, year);
                myCalendarStart.set(Calendar.MONTH, month);
                myCalendarStart.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                updateLabelStart();
            }
        };
    }

    private void updateLabelStart() {
        excursionStartDate.setText(sdf.format(myCalendarStart.getTime()));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_excursion_details, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.saveExcur) {

            Excursion excursion;

            String info = excursionStartDate.getText().toString();

//            if (vacationStartDate == null) vacationStartDate = "03-01-2026";
//
//            if (vacationEndDate == null) vacationEndDate = "03-31-2026";
//            if (info == null) info = "03-16-2026";

            try {
                myCalendarVacationStart.setTime(sdf.parse(vacationStartDate));
                myCalendarVacationEnd.setTime(sdf.parse(vacationEndDate));
                myCalendarStart.setTime(sdf.parse(info));
            } catch (ParseException e) {
                Toast.makeText(ExcursionDetails.this, "Sorry, the app is tired now. " +
                        "Please wait while it takes a break.", Toast.LENGTH_LONG).show();
                throw new RuntimeException(e);
            }

            if (myCalendarStart.before(myCalendarVacationStart) ||
                    myCalendarStart.after(myCalendarVacationEnd)) {
                Toast.makeText(ExcursionDetails.this, "You're not even on vacation " +
                        "at this time! Choose a better date!", Toast.LENGTH_LONG).show();
                return true;
            }

            if (excursionID == -1){
                if (repository.getmAllExcursions().size() == 0) { excursionID = 1; }
                else excursionID = repository.getmAllExcursions()
                        .get(repository.getmAllExcursions().size() - 1).getExcursionID() + 1;
                excursion = new Excursion(excursionID, excursionTitle.getText().toString(),
                        excursionStartDate.getText().toString(),
                        excursionDescription.getText().toString(), vacationID);
                repository.insert(excursion);
                this.finish();
            }
            else {
                excursion = new Excursion(excursionID, excursionTitle.getText().toString(),
                        excursionStartDate.getText().toString(),
                        excursionDescription.getText().toString(), vacationID);
                repository.update(excursion);
                this.finish();
            }
            return true;
        }

        if (item.getItemId() == R.id.deleteExcur) {
            currentExcursion = null;
            for (Excursion excur : repository.getmAllExcursions()){
                if (excur.getExcursionID() == excursionID) {
                    currentExcursion = excur;
                    break;}
            }

            if (currentExcursion != null) {
                repository.delete(currentExcursion);
                Toast.makeText(ExcursionDetails.this,
                        currentExcursion.getExcursionTitle() + " Deleted!", Toast.LENGTH_LONG)
                        .show();
                this.finish();
            }
            else {
                Toast.makeText(ExcursionDetails.this,
                        "Sorry, can't delete an excursion that doesn't exist.",
                        Toast.LENGTH_LONG).show();
            }

            return true;
        }

        if (item.getItemId() == android.R.id.home) {
            this.finish();
            return true;
        }

        if (item.getItemId() == R.id.notifyExcur){

            if (excursionID == -1) {
                Toast.makeText(this, "We can't notify an excursion that doesn't" +
                        " exist!", Toast.LENGTH_LONG).show();
                return true;
            }

            currentExcursion = null;
            for (Excursion excur : repository.getmAllExcursions()){
                if (excur.getExcursionID() == excursionID) { currentExcursion = excur; }
                break;
            }

            String eStartDate = currentExcursion.getExcursionStartDate();
            Date myDate;
            try {
                myDate = sdf.parse(eStartDate);
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }

            long trigger = myDate.getTime();
            System.out.println("Get Excursion title test 5: " + excursionTitle.getText().toString());
            Intent intent = new Intent(ExcursionDetails.this, MyReceiver.class);
            intent.putExtra("key", excursionTitle.getText().toString() + ": Don't " +
                    "be late for your excursion date!");
            PendingIntent sender = PendingIntent.getBroadcast(ExcursionDetails.this, ++MainActivity.numAlert, intent, PendingIntent.FLAG_IMMUTABLE);
            AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
            alarmManager.set(AlarmManager.RTC_WAKEUP, trigger, sender);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    public void getVacationDates(int vacationID) {
        vacationStartDate = "";
        vacationEndDate = "";
        List<Vacation> vacations = repository.getmAllVacations();
        for (Vacation v : vacations){
            if (v.getVacationID() == vacationID) {
                vacationStartDate = v.getVacationStartDate();
                vacationEndDate = v.getVacationEndDate();
                break;
            }
        }
    }

}