package com.example.kotobaquest;

import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageButton startButton;
    private SharedPreferences prefs;
    private static final String PREF_RULE_SHOWN = "rule_shown";
    private MediaPlayer bgmPlayer;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        startButton = findViewById(R.id.startButton);
        prefs = getSharedPreferences("CodebugPrefs", MODE_PRIVATE);

        startButton.setOnClickListener(v -> {
            boolean ruleShown = prefs.getBoolean(PREF_RULE_SHOWN, false);
            if (!ruleShown) {
                showRuleDialog();
                prefs.edit().putBoolean(PREF_RULE_SHOWN, true).apply();
            } else {
                startGame();
            }
        });

        bgmPlayer = MediaPlayer.create(this, R.raw.main_bgm); // bgm 为你的文件名，不含扩展名
        bgmPlayer.setLooping(true); // 循环播放
        bgmPlayer.start();

    }

    private void startGame() {
        Intent intent = new Intent(MainActivity.this, ChapterIntroActivity.class);
        intent.putExtra("chapter", 1);
        startActivity(intent);
    }

    private void showRuleDialog() {
        Dialog dialog = new Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        dialog.setContentView(R.layout.activity_dialog_rule);
        dialog.setCancelable(false);

        ImageView ruleImage = dialog.findViewById(R.id.ruleImage); // 可选：你可以动态控制图片
        Button closeButton = dialog.findViewById(R.id.closeButton);

        closeButton.setOnClickListener(v -> {
            dialog.dismiss();
            startGame();
        });

        dialog.show();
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



}
