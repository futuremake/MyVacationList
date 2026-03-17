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
import android.widget.ArrayAdapter;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.niiquaye.myvacationlist.R;
import com.niiquaye.myvacationlist.database.Repository;
import com.niiquaye.myvacationlist.entities.Excursion;
import com.niiquaye.myvacationlist.entities.Vacation;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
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

    EditText editNote;

    Repository repository;

    DatePickerDialog.OnDateSetListener calDate;
    final Calendar myCalendarStart = Calendar.getInstance();
    Excursion currentExcursion;
    Calendar myCalendarVacationStart = Calendar.getInstance();
    Calendar myCalendarVacationEnd = Calendar.getInstance();
    String vacationStartDate;
    String vacationEndDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_excursion_details);

        excursionTitle = findViewById(R.id.excursionTitle);
        excursionStartDate = findViewById(R.id.excursionStartDate);
        excursionDescription = findViewById(R.id.excursionDescription);
        editNote = findViewById(R.id.excursionNote);

        excursionID = getIntent().getIntExtra("excursionID", -1);
        vacationID = getIntent().getIntExtra("vacationID", -1);
        title = getIntent().getStringExtra("title");
        startDate = getIntent().getStringExtra("startDate");
        description = getIntent().getStringExtra("description");
        vacationStartDate = getIntent().getStringExtra("vacationStartDate");
        vacationEndDate = getIntent().getStringExtra("vacationEndDate");

        excursionTitle.setText(title);
        excursionStartDate.setText(startDate);
        excursionDescription.setText(description);

        repository = new Repository(getApplication());

        String myFormat = "mm-dd-yyyy"; // The date format
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);

        excursionStartDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Date date;
                // Get value from other screen, but I am going to hard code it right now
                String info = excursionStartDate.getText().toString();
                if (info.equals("")) info = "03-01-2026";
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

        Spinner vacaySpinner = findViewById(R.id.vacationSpinner);
        ArrayList<Vacation> vacationArrayList = new ArrayList<>();

        vacationArrayList.addAll(repository.getmAllVacations());

        ArrayAdapter<Vacation> vacationArrayAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, vacationArrayList);
        vacaySpinner.setAdapter(vacationArrayAdapter);

    }

    private void updateLabelStart() {
        String myFormat = "mm-dd-yyyy"; // The date format
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);

        excursionStartDate.setText(sdf.format(myCalendarStart.getTime()));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_excursion_details, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.shareExcur) {
            Intent sentIntent = new Intent();
            sentIntent.setAction(Intent.ACTION_SEND);
            sentIntent.putExtra(Intent.EXTRA_TEXT, editNote.getText().toString() +
                    "EXTRA_TEXT");
            sentIntent.putExtra(Intent.EXTRA_TITLE, editNote.getText().toString() +
                    "EXTRA_TITLE");
            sentIntent.setType("text/plain");
            Intent shareIntent = Intent.createChooser(sentIntent, null);
            startActivity(shareIntent);
        }

        if (item.getItemId() == R.id.saveExcur) {

            Excursion excursion;

            String myFormat = "mm-dd-yyyy";
            SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);
            String info = excursionStartDate.getText().toString();

            try {
                myCalendarVacationStart.setTime(sdf.parse(vacationStartDate));
                myCalendarVacationEnd.setTime(sdf.parse(vacationEndDate));
                myCalendarStart.setTime(sdf.parse(info));
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }

            if (myCalendarStart.before(myCalendarVacationStart) ||
                    myCalendarStart.after(myCalendarVacationEnd)) {
                Toast.makeText(ExcursionDetails.this, "You're not even on vacation " +
                        "at this time! Choose a better date!", Toast.LENGTH_LONG).show();
                return true;
            }


            if (excursionID == -1){
                if (repository.getmAllExcursions().size() == 0) excursionID = 1;
                else excursionID = repository.getmAllExcursions()
                        .get(repository.getmAllExcursions().size() - 1).getExcursionID() + 1;
                excursion = new Excursion(excursionID, excursionTitle.getText().toString(),
                        excursionStartDate.getText().toString(),
                        excursionDescription.getText().toString(), vacationID);
                repository.insert(excursion);
//                Intent intent = new Intent(ExcursionDetails.this,
//                        VacationDetails.class);
//                intent.putExtra("vacayID", vacationID);
//                startActivity(intent);
                this.finish();
            }
            else {
                excursion = new Excursion(excursionID, excursionTitle.getText().toString(),
                        excursionStartDate.getText().toString(),
                        excursionDescription.getText().toString(), vacationID);
                repository.update(excursion);
//                Intent intent = new Intent(ExcursionDetails.this,
//                        VacationDetails.class);
//                intent.putExtra("vacayID", vacationID);
//                startActivity(intent);
                this.finish();
            }
            return true;
        }

        if (item.getItemId() == R.id.deleteExcur) {
            currentExcursion = null;
            for (Excursion excur : repository.getmAllExcursions()){
                if (excur.getExcursionID() == excursionID) currentExcursion = excur;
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
            String dateFromScreen = excursionStartDate.getText().toString();
            String myFormat = "mm-dd-yyyy"; // The format for the excursion date
            SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);
            Date myDate = null;
            try {
                myDate = sdf.parse(dateFromScreen);
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }

            long trigger = myDate.getTime();
            Intent intent = new Intent(ExcursionDetails.this, MyReceiver.class);
            intent.putExtra("key", "Show me the message!");
            PendingIntent sender = PendingIntent.getBroadcast(ExcursionDetails.this, ++MainActivity.numAlert, intent, PendingIntent.FLAG_IMMUTABLE);
            AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
            alarmManager.set(AlarmManager.RTC_WAKEUP, trigger, sender);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

}