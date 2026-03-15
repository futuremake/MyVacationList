package com.niiquaye.myvacationlist.UI;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.niiquaye.myvacationlist.R;
import com.niiquaye.myvacationlist.database.Repository;
import com.niiquaye.myvacationlist.entities.Excursion;

public class ExcursionDetails extends AppCompatActivity {

    String title;
    String startDate;
    String description;
    int excursionID;
    int vacationID;

    EditText excursionTitle;
    EditText excursionStartDate;
    EditText excursionDescription;

    Repository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_excursion_details);

        excursionTitle = findViewById(R.id.excursionTitle);
        excursionStartDate = findViewById(R.id.excursionStartDate);
        excursionDescription = findViewById(R.id.excursionDescription);

        excursionID = getIntent().getIntExtra("excursionID", -1);
        vacationID = getIntent().getIntExtra("vacationID", -1);
        title = getIntent().getStringExtra("title");
        startDate = getIntent().getStringExtra("startDate");
        description = getIntent().getStringExtra("description");

        excursionTitle.setText(title);
        excursionStartDate.setText(startDate);
        excursionDescription.setText(description);

        repository = new Repository(getApplication());

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_excursion_details, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.shareExcur) {
            // TODO: Enable sharing of excursions
        }

        if (item.getItemId() == R.id.saveExcur) {

            Excursion excursion;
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
            // TODO: Enable deleting of excursions
        }

        if (item.getItemId() == android.R.id.home) {
            this.finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

}