package com.example.lab3;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
Button ClickIm,Add;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.ADD), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


       // Note myTextNote = new TextNote ("Shopping List", "2026-07-20", "Buy milk, eggs, and bread.");
        Note myChecklist = new CheckListNote("Project thananchai", "2026-07-20", "1. Code OOP  2. Design UI");

       // myTextNote.getSummary();
        myChecklist.getSummary();

        //identify button in layout
         Button ClickIm = findViewById(R.id.button);
         Button Add = findViewById(R.id.button3);

         ClickIm.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {
                 //handler
                 System.out.println("MADI!!!");
                 Intent ClickIm = new Intent(getApplicationContext(), ClickImActivity2.class);
                 startActivity(ClickIm);
             }
         });
Add.setOnClickListener(new View.OnClickListener() {

    @Override
    public void onClick(View v) {
        Intent Add = new Intent(getApplicationContext(), NoteActivity2.class);
        startActivity(Add);
    }
});
// Note
       // Nots noteA = new Nots();
      //noteA.setTitle("Homework");
     // noteA.setContent("6812247042");
      //noteA.setCreatedDate("06/07/2569");
     // noteA.getSummary();

        // User
      //User user1 = new User();
      //user1.setUsername("thananchai.p68@psru.ac.th");
     // user1.setPassword("123456");
      //user1.setUserId(68042);

      //user1.displayInfo();;


    }
}