package com.example.kotobaquest;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class ChapterIntroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chapter_intro);

        ImageView chapterImage = findViewById(R.id.chapterImage);

        int chapter = getIntent().getIntExtra("chapter", 1);

        // 根据章节显示不同图片
        if (chapter == 1) {
            chapterImage.setImageResource(R.drawable.chapter1);
        }

        // 添加淡出动画
        AlphaAnimation fadeOut = new AlphaAnimation(1f, 0f);
        fadeOut.setStartOffset(1500); // 1.5秒后开始淡出
        fadeOut.setDuration(500);     // 淡出持续0.5秒
        chapterImage.startAnimation(fadeOut);

        // 1.5秒后跳转
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(ChapterIntroActivity.this, DialogueActivity.class);
            intent.putExtra("chapter", chapter);
            startActivity(intent);
            finish(); // 销毁自己
        }, 1500);
    }
}
