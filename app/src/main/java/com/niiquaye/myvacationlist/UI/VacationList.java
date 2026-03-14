package com.niiquaye.myvacationlist.UI;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.niiquaye.myvacationlist.R;
import com.niiquaye.myvacationlist.database.Repository;
import com.niiquaye.myvacationlist.entities.Excursion;
import com.niiquaye.myvacationlist.entities.Vacation;

import java.util.List;

public class VacationList extends AppCompatActivity {

    private Repository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_list);

        FloatingActionButton vacayAddButton = findViewById(R.id.add_vacation_button);
        vacayAddButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VacationList.this, VacationDetails.class);
                startActivity(intent);
            }
        });

        RecyclerView recyclerView = findViewById(R.id.vacation_list_recycler_view);
        repository = new Repository(getApplication());
        List<Vacation> allVacations = repository.getmAllVacations();
        final VacationAdapter vacationAdapter = new VacationAdapter(this);
        recyclerView.setAdapter(vacationAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        vacationAdapter.setVacations(allVacations);

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_vacation_list, menu);
        return true;
    }

    @Override
    protected void onResume() {

        super.onResume();
        List<Vacation> allVacations = repository.getmAllVacations();
        RecyclerView recyclerView = findViewById(R.id.vacation_list_recycler_view);
        final VacationAdapter vacationAdapter = new VacationAdapter(this);
        recyclerView.setAdapter(vacationAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        vacationAdapter.setVacations(allVacations);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.myexample){
            repository = new Repository(getApplication());
//            Toast.makeText(VacationList.this, "Put in Example Vacations",
//                    Toast.LENGTH_SHORT).show();
            Vacation vacation = new Vacation(0, "California Beaches",
                    "Hilton Hotels", "04-15-2026",
                    "04-30-2026", "Let's have a fun beach day!");
            Excursion excursion = new Excursion(0, "V-E Day",
                    "04-20-2026", "Celebrate the defeat of " +
                    "the Nazi's with a good O-Fashioned American barbeque on the beach!",
                    1);
            repository.insert(vacation);
            repository.insert(excursion);

            vacation = new Vacation(0, "DisneyLand",
                    "DisneyLand Resort", "05-15-2026",
                    "05-30-2026", "Escape to an (Artificial) " +
                    "magical land, that's fun for the whole family!");
            excursion = new Excursion(0, "Disney's 100th year parade",
                    "04-20-2026", "Boys and girls of all ages, " +
                    "Celebrate 100 years of Disney with a special parade!", 2);
            repository.insert(vacation);
            repository.insert(excursion);

            vacation = new Vacation(0, "Colorado Mountains",
                    "Holiday Inn", "06-15-2026",
                    "06-30-2026", "Get to know the great outdoors " +
                    "by exploring the mountains like in 'The Legend of Zelda: " +
                    "Breath of the Wild'! (No endorsement intended.)");
            excursion = new Excursion(0, "The Annual Colorado " +
                    "Snowboarding Tournament", "06-20-2026",
                    "You think you're the best surfer on the slopes? Prove it " +
                            "by grabbing your board and coming to the tournament!", 3);
            repository.insert(vacation);
            repository.insert(excursion);

            return true;
        }

        if (item.getItemId() == android.R.id.home){
            this.finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

}