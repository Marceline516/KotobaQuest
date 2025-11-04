package com.example.kotobaquest;

import android.app.Activity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    private String[][] quizQuestions = {
            {"What does 'えき (駅)' mean?", "A. Classroom", "B. Station", "C. Umbrella", "B"},
            {"What does 'くつ (靴)' mean?", "A. Shoes", "B. Bag", "C. Train", "A"},
            {"What does 'かさ (傘)' mean?", "A. Hat", "B. Station", "C. Umbrella", "C"},
            {"What does 'かばん (鞄)' mean?", "A. Bag", "B. Shoes", "C. Classroom", "A"},
            {"What does 'きょうしつ (教室)' mean?", "A. School", "B. Classroom", "C. Desk", "B"}
    };

    private int currentQuestionIndex = 0;

    private TextView questionText;
    private TextView feedbackText;
    private TextView congratsText;
    private Button optionA, optionB, optionC;
    private ImageButton nextButton;
    private MediaPlayer bgmPlayer;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        questionText = findViewById(R.id.questionText);
        feedbackText = findViewById(R.id.feedbackText);
        congratsText = findViewById(R.id.congratsText);
        optionA = findViewById(R.id.optionA);
        optionB = findViewById(R.id.optionB);
        optionC = findViewById(R.id.optionC);
        nextButton = findViewById(R.id.nextButton);

        setOptionListeners();
        loadQuestion(currentQuestionIndex);

        nextButton.setOnClickListener(v -> {
            currentQuestionIndex++;
            if (currentQuestionIndex < quizQuestions.length) {
                loadQuestion(currentQuestionIndex);
                nextButton.setVisibility(View.GONE);
            } else {
                nextButton.setVisibility(View.GONE);
                optionA.setVisibility(View.GONE);
                optionB.setVisibility(View.GONE);
                optionC.setVisibility(View.GONE);
                questionText.setVisibility(View.GONE);
                feedbackText.setVisibility(View.GONE);
                congratsText.setVisibility(View.VISIBLE);
            }
        });

        ImageButton homeButton = findViewById(R.id.homeButton);
        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(QuizActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish(); // ✅ 可选：防止用户返回对话页
            }
        });

        bgmPlayer = MediaPlayer.create(this, R.raw.quiz_bgm); // bgm 为你的文件名，不含扩展名
        bgmPlayer.setLooping(true); // 循环播放
        bgmPlayer.start();

    }

    @Override
    protected void onPause() {
        super.onPause();
        if (bgmPlayer != null) {
            bgmPlayer.stop();      // ⬅️ 必须 stop 掉
            bgmPlayer.release();   // ⬅️ 并释放资源
            bgmPlayer = null;
        }
    }


    @Override
    protected void onResume() {
        super.onResume();
        if (bgmPlayer != null) {
            bgmPlayer.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (bgmPlayer != null) {
            bgmPlayer.release();
            bgmPlayer = null;
        }
    }




    private void loadQuestion(int index) {
        String[] question = quizQuestions[index];
        questionText.setText(question[0]);
        optionA.setText(question[1]);
        optionB.setText(question[2]);
        optionC.setText(question[3]);
        feedbackText.setText("");
        resetOptions();
    }

    private void resetOptions() {
        optionA.setEnabled(true);
        optionB.setEnabled(true);
        optionC.setEnabled(true);
    }

    private void setOptionListeners() {
        View.OnClickListener listener = v -> {
            Button selectedButton = (Button) v;
            String answer = quizQuestions[currentQuestionIndex][4];
            String selected = selectedButton.getText().toString().substring(0, 1); // "A", "B", or "C"

            if (selected.equals(answer)) {
                feedbackText.setText("Correct!");
            } else {
                feedbackText.setText("Incorrect. Correct answer: " + answer);
            }

            optionA.setEnabled(false);
            optionB.setEnabled(false);
            optionC.setEnabled(false);

            if (currentQuestionIndex < quizQuestions.length - 1) {
                nextButton.setVisibility(View.VISIBLE);
            } else {
                nextButton.setVisibility(View.GONE);
                congratsText.setVisibility(View.VISIBLE);
            }
        };

        optionA.setOnClickListener(listener);
        optionB.setOnClickListener(listener);
        optionC.setOnClickListener(listener);
    }
}
