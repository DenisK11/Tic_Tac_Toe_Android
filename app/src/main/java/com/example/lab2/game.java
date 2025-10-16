package com.example.lab2;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class game extends AppCompatActivity
{

    int[] boardState = new int[9];
    static boolean gameState = false;
    static boolean invalidBoard = false;
    static char drawCounter = 0;

    Button[] btnArray;

    @Override
    public boolean onOptionsItemSelected(MenuItem item)
    {
        int itemId = item.getItemId();
        if(itemId != R.id.change_background_color_action)
        {
                return super.onOptionsItemSelected(item);
        }
        // Show the color picker
        return true;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu)
    {
    MenuInflater inflater = getMenuInflater();
    inflater.inflate(R.menu.game_toolbar, menu);
    return true;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.game_layout);

        Button b1 = (Button) findViewById(R.id.button1);
        Button b2 = (Button) findViewById(R.id.button2);
        Button b3 = (Button) findViewById(R.id.button3);
        Button b4 = (Button) findViewById(R.id.button4);
        Button b5 = (Button) findViewById(R.id.button5);
        Button b6 = (Button) findViewById(R.id.button6);
        Button b7 = (Button) findViewById(R.id.button7);
        Button b8 = (Button) findViewById(R.id.button8);
        Button b9 = (Button) findViewById(R.id.button9);

        btnArray = new Button[] { b1, b2, b3, b4, b5, b6, b7, b8, b9 };

        updateGameState();

        Toolbar toolbar = findViewById(R.id.game_toolbar);
        setSupportActionBar(toolbar);

    }

    public void showColorPickerDialogDemo(MenuItem item)
    {
        showColorPickerDialogDemo();
    }
    private void showColorPickerDialogDemo()
    {

        int initialColor = Color.WHITE;

        ColorPickerDialog colorPickerDialog = new ColorPickerDialog(this, initialColor, new ColorPickerDialog.OnColorSelectedListener() {

            @Override
            public void onColorSelected(int color)
            {
                View view = findViewById(R.id.background);
                view.setBackgroundColor(Color.rgb(Color.red(color), Color.green(color), Color.blue(color)));
                showToast(color);
            }

        });
        colorPickerDialog.show();

    }

    private void showToast(int color)
    {
        String rgbString = "R: " + Color.red(color) + " B: " + Color.blue(color) + " G: " + Color.green(color);
        Toast.makeText(this, rgbString, Toast.LENGTH_SHORT).show();
    }

    public void updateGameState()
    {
        TextView player_move = findViewById(R.id.player_move);

        if(!gameState)
            player_move.setText(StartGame.player1);
        else
            player_move.setText(StartGame.player2);
    }

    public void resetGame(View view)
    {
        resetGame();
    }
    public void resetGame()
    {
        TextView end_screen = findViewById(R.id.fin_screen);

        for(int i = 0; i < 9; i++)
        {
            btnArray[i].setText("");
            boardState[i] = 0;
        }

        end_screen.setText("Player to move: ");

        gameState = false;

        drawCounter = 0;

        invalidBoard = false;

        updateGameState();

    }

    public void invalidateBoard()
    {
        for(int i = 0; i < 9; i++)
        {
            if(boardState[i] == 0)
                btnArray[i].setText(" ");
        }

        invalidBoard = true;
    }

    public void changePlayers(View view)
    {
        Intent intent = new Intent(this, StartGame.class);

        startActivity(intent);
    }
    public void scoreBoard(View view)
    {

    }

    public void play(View view)
    {
        for(int i = 0; i < 9; i++)
            if((view.getId() == btnArray[i].getId()) && btnArray[i].getText().toString().isEmpty() && !gameState)
            {
                btnArray[i].setText("X");
                gameState = true;
                boardState[i] = 1;
            }
            else if((view.getId() == btnArray[i].getId()) && btnArray[i].getText().toString().isEmpty() && gameState)
            {
                btnArray[i].setText("O");
                gameState = false;
                boardState[i] = 2;
            }
            else if((view.getId() == btnArray[i].getId()) && !btnArray[i].getText().toString().isEmpty() && !invalidBoard)
                Toast.makeText(this, "You cannot overwrite a square, choose another!", Toast.LENGTH_SHORT).show();
            else if(invalidBoard)
                Toast.makeText(this, "The game is over, reset it for another one.", Toast.LENGTH_SHORT).show();
            else if(drawCounter == 9)
                Toast.makeText(this, "The game is a draw, reset it for another one.", Toast.LENGTH_SHORT).show();

        checkRules();
        updateGameState();
    }

    public void checkRules()
    {
        char i = 0;

        drawCounter++;

        TextView end_screen = findViewById(R.id.fin_screen);

        for(i = 0; i < 3; i++)
        {
            if(boardState[i * 3] == 1 && boardState[i * 3 + 1] == 1 && boardState[i * 3 + 2] == 1)
            {
                gameState = false;
                end_screen.setText("The Winner is: ");
                invalidateBoard();
            }
            else if(boardState[i * 3] == 2 && boardState[i * 3 + 1] == 2 && boardState[i * 3 + 2] == 2)
            {
                gameState = true;
                end_screen.setText("The Winner is: ");
                invalidateBoard();
            }
            else if(boardState[i] == 1 && boardState[i + 3] == 1 && boardState[i + 6] == 1)
            {
                gameState = false;
                end_screen.setText("The Winner is: ");
                invalidateBoard();
            }
            else if(boardState[i] == 2 && boardState[i + 3] == 2 && boardState[i + 6] == 2)
            {
                gameState = true;
                end_screen.setText("The Winner is: ");
                invalidateBoard();
            }
            else if(boardState[0] == 1 && boardState[4] == 1 && boardState[8] == 1)
            {
                gameState = false;
                end_screen.setText("The Winner is: ");
                invalidateBoard();
            }
            else if(boardState[0] == 2 && boardState[4] == 2 && boardState[8] == 2)
            {
                gameState = true;
                end_screen.setText("The Winner is: ");
                invalidateBoard();
            }
            else if(boardState[2] == 1 && boardState[4] == 1 && boardState[6] == 1)
            {
                gameState = false;
                end_screen.setText("The Winner is: ");
                invalidateBoard();
            }
            else if(boardState[2] == 2 && boardState[4] == 2 && boardState[6] == 2)
            {
                gameState = true;
                end_screen.setText("The Winner is: ");
                invalidateBoard();
            }
            else if(drawCounter == 9)
            {
                end_screen.setText("It's a draw!");
            }
        }
    }

}

