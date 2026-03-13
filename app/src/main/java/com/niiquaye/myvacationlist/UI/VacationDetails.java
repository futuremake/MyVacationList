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

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.niiquaye.myvacationlist.R;

public class VacationDetails extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_details);

        FloatingActionButton excurAddButton = findViewById(R.id.addExcursionButton);
        excurAddButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VacationDetails.this, VacationList.class);
                startActivity(intent);
            }
        });

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_vacation_details, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.shareVacay) {
            Toast.makeText(VacationDetails.this, "Put in Example Vacations.",
                    Toast.LENGTH_SHORT).show();
            return true;
        }

        if (item.getItemId() == R.id.saveVacay) {
            Toast.makeText(VacationDetails.this, "Saving will be enabled in the " +
                            "future.",
                    Toast.LENGTH_SHORT).show();
            return true;
        }

        if (item.getItemId() == R.id.deleteVacay) {
            Toast.makeText(VacationDetails.this, "Deleting will be enabled in the " +
                            "future.",
                    Toast.LENGTH_SHORT).show();
            return true;
        }

        if (item.getItemId() == android.R.id.home) {
            this.finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

}