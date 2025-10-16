package com.example.lab2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class StartGame extends AppCompatActivity {


    public static String player1;
    public static String player2;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.start_game_layout);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void startGame(View view)
    {
        Intent intent = new Intent(this, game.class);
        EditText editTextComponent = findViewById(R.id.player1);

        player1 = editTextComponent.getText().toString();

        editTextComponent = findViewById(R.id.player2);

        player2 = editTextComponent.getText().toString();

        if(player1.isEmpty() || player2.isEmpty())
            Toast.makeText(this, "Player name must be non-empty", Toast.LENGTH_SHORT).show();
        else if(player1.equals(player2))
            Toast.makeText(this, "The names of the players must be different", Toast.LENGTH_SHORT).show();
        else
            startActivity(intent);
    }
}