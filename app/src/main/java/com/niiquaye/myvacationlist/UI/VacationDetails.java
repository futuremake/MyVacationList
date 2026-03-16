package com.niiquaye.myvacationlist.UI;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.niiquaye.myvacationlist.R;
import com.niiquaye.myvacationlist.database.Repository;
import com.niiquaye.myvacationlist.entities.Excursion;
import com.niiquaye.myvacationlist.entities.Vacation;

import java.util.ArrayList;
import java.util.List;

public class VacationDetails extends AppCompatActivity {

    String title;
    String lodging;
    String startDate;
    String endDate;
    String description;
    int vacationID;

    EditText editTitle;
    EditText editLodging;
    EditText editStartDate;
    EditText editEndDate;
    EditText editDescription;

    Repository repository;

    Vacation currentVacation;
    int numExcursions;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_details);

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

        editTitle.setText(title);
        editLodging.setText(lodging);
        editStartDate.setText(startDate);
        editEndDate.setText(endDate);
        editDescription.setText(description);


        excurAddButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VacationDetails.this, ExcursionDetails.class);
                intent.putExtra("vacationID", vacationID);
                startActivity(intent);
            }
        });

        RecyclerView recyclerView = findViewById(R.id.excursionRecyclerView);
        repository = new Repository(getApplication());
//        List<Excursion> allExcursions = repository.getmAllExcursions();
        final ExcursionAdapter excursionAdapter = new ExcursionAdapter(this);
        recyclerView.setAdapter(excursionAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Excursion> filteredExcursions = new ArrayList<>();
        for (Excursion e : repository.getmAllExcursions()) {
            if (e.getVacationID() == vacationID) filteredExcursions.add(e);
        }
        excursionAdapter.setExcursions(filteredExcursions);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_vacation_details, menu);
        return true;
    }

    @Override
    protected void onResume() {

        super.onResume();
//        List<Excursion> allExcursions = repository.getmAllExcursions();
        RecyclerView recyclerView = findViewById(R.id.excursionRecyclerView);
        final ExcursionAdapter excursionAdapter = new ExcursionAdapter(this);
        recyclerView.setAdapter(excursionAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Excursion> filteredExcursions = new ArrayList<>();
        for (Excursion e : repository.getmAllExcursions()) {
            if (e.getVacationID() == vacationID) filteredExcursions.add(e);
        }
        excursionAdapter.setExcursions(filteredExcursions);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.shareVacay) {
            Toast.makeText(VacationDetails.this, "Put in Example Vacations.",
                    Toast.LENGTH_SHORT).show();
            return true;
        }

        if (item.getItemId() == R.id.saveVacay) {
//            Toast.makeText(VacationDetails.this, "Saving will be enabled in the " +
//                            "future.",
//                    Toast.LENGTH_SHORT).show();

            Vacation vacation;
            if (vacationID == -1) {
                if (repository.getmAllVacations().size() == 0) vacationID = 1;
                else vacationID = repository.getmAllVacations()
                        .get(repository.getmAllVacations().size() - 1).getVacationID() + 1;
                vacation = new Vacation(vacationID, editTitle.getText().toString(),
                        editLodging.getText().toString(), editStartDate.getText().toString(),
                        editEndDate.getText().toString(), editDescription.getText().toString());
                repository.insert(vacation);
                this.finish();
            }
            else {
                vacation = new Vacation(vacationID, editTitle.getText().toString(),
                        editLodging.getText().toString(), editStartDate.getText().toString(),
                        editEndDate.getText().toString(), editDescription.getText().toString());
                repository.update(vacation);
                this.finish();
            }
            return true;
        }

        if (item.getItemId() == R.id.deleteVacay) {
//            Toast.makeText(VacationDetails.this, "Deleting will be enabled in the " +
//                            "future.",
//                    Toast.LENGTH_SHORT).show();

            for (Vacation vacay : repository.getmAllVacations()) {
                if (vacay.getVacationID() == vacationID) currentVacation = vacay;
            }

            numExcursions = 0;
            for (Excursion excur : repository.getmAllExcursions()) {
                if (excur.getVacationID() == vacationID) numExcursions++;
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

        if (item.getItemId() == android.R.id.home) {
            this.finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

}