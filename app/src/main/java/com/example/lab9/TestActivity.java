package com.example.lab9;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TestActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test);

        View.OnClickListener answerClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                TextView clickedAnswer = (TextView) view;

                resetAnswerColors();

                if (view.getId() == R.id.answer3) {
                    clickedAnswer.setBackgroundColor(0xFF70C041);
                    clickedAnswer.setTextColor(0xFFFFFFFF);

                    view.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            startActivity(new Intent(TestActivity.this, ResultActivity.class));
                            finish();
                        }
                    }, 1000);
                } else {
                    clickedAnswer.setBackgroundColor(0xFFFF1010);
                    clickedAnswer.setTextColor(0xFFFFFFFF);
                    Toast.makeText(TestActivity.this, "Неправильно!", Toast.LENGTH_LONG).show();
                }
            }
        };

        findViewById(R.id.answer1).setOnClickListener(answerClickListener);
        findViewById(R.id.answer2).setOnClickListener(answerClickListener);
        findViewById(R.id.answer3).setOnClickListener(answerClickListener);
        findViewById(R.id.answer4).setOnClickListener(answerClickListener);
    }

    private void resetAnswerColors() {
        int[] answerIds = {R.id.answer1, R.id.answer2, R.id.answer3, R.id.answer4};
        for (int id : answerIds) {
            TextView answer = findViewById(id);
            answer.setBackgroundColor(0xFFE3E3E3);
            answer.setTextColor(0xFF000000);
        }
    }
}