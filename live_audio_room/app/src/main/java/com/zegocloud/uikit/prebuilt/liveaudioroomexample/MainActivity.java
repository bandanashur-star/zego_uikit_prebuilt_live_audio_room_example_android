package com.zegocloud.uikit.prebuilt.liveaudioroomexample;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        long appID = 737737347L;
        String appSign = "14e4ff64790015e93dffb5585894b4f986d012d451f01d68f51966a82319ebb8";

        EditText etUserName = findViewById(R.id.et_user_name);
        EditText etRoomID = findViewById(R.id.et_room_id);
        Button btnCreateRoom = findViewById(R.id.btn_create_room);
        Button btnJoinRoom = findViewById(R.id.btn_join_room);

        btnCreateRoom.setOnClickListener(v -> startMidParty(etUserName, etRoomID, appID, appSign, true));
        btnJoinRoom.setOnClickListener(v -> startMidParty(etUserName, etRoomID, appID, appSign, false));
    }

    private void startMidParty(EditText etUserName, EditText etRoomID, long appID, String appSign, boolean isHost) {
        String userID = generateUserID();
        String userName = etUserName.getText().toString().trim();
        String roomID = etRoomID.getText().toString().trim();

        if (userName.isEmpty()) {
            userName = "Gamer_" + userID;
        }
        if (roomID.isEmpty()) {
            Toast.makeText(this, "Please enter a Room ID!", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(MainActivity.this, LiveAudioRoomActivity.class);
        intent.putExtra("host", isHost);
        intent.putExtra("roomID", roomID);
        intent.putExtra("appID", appID);
        intent.putExtra("appSign", appSign);
        intent.putExtra("userID", userID);
        intent.putExtra("userName", userName);
        startActivity(intent);
    }

    private String generateUserID() {
        StringBuilder builder = new StringBuilder();
        Random random = new Random();
        while (builder.length() < 5) {
            int nextInt = random.nextInt(10);
            if (builder.length() == 0 && nextInt == 0) {
                continue;
            }
            builder.append(nextInt);
        }
        return builder.toString();
    }
}
