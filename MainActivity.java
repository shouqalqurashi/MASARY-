package com.masary.smartparking;

import android.os.Bundle;
import android.graphics.Color;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity {

    private TextView slotStatus, violationAlert;
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        slotStatus = findViewById(R.id.text_slot_status);
        violationAlert = findViewById(R.id.text_violation_alert);

        // Reference to the Firebase node updated by your NodeMCU
        mDatabase = FirebaseDatabase.getInstance().getReference().child("MASARY_System");

        mDatabase.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    // 0 = Available, 1 = Occupied
                    String status = dataSnapshot.child("Parking_Slot_1").getValue().toString();
                    String violation = dataSnapshot.child("Violation_Detected").getValue().toString();

                    if (status.equals("0")) {
                        slotStatus.setText("Slot 1: Available");
                        slotStatus.setTextColor(Color.GREEN);
                    } else {
                        slotStatus.setText("Slot 1: Occupied");
                        slotStatus.setTextColor(Color.RED);
                    }

                    if (violation.equals("true")) {
                        violationAlert.setText("ALERT: Unauthorized Access!");
                        violationAlert.setTextColor(Color.RED);
                    } else {
                        violationAlert.setText("System Normal");
                        violationAlert.setTextColor(Color.GRAY);
                    }
                }
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                slotStatus.setText("Database Connection Error");
            }
        });
    }
}
