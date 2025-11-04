package com.example.kotobaquest;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

public class DialogueActivity extends AppCompatActivity {

    TextView characterName;
    TextView dialogueText;
    ImageView characterImage;
    ImageButton nextButton;
    ImageButton quizButton;
    private MediaPlayer bgmPlayer;


    Map<String, String[]> vocabMap = new HashMap<>();

    String[] dialogues = {
            // 原有剧情
            "Aya: Um… hi! You’re from... this school too?",
            "Player: Oh—yes! First day, I guess?",
            "Aya: Yeah! Same here. I noticed the uniform… and your hair—it’s cool!",
            "Player: Thanks… I'm kinda nervous. You're so fluent in English!",
            "Aya: Haha Thank you! I can teach you some Japanese words as well if you want.",
            "Aya: I thought I’m the only one early. So, you also came here from… near here?",
            "Player: You mean… I live close?",
            "Aya: Yes! Like… your house is around this… uh…",
            "Player: ...You mean this place?",
            "Aya: Mmm… this… eki?",
            "Player: Eki?",
            "Aya: (smiles)",
            "Player: So… eki means… station?",
            "Aya: (laughs, nods) Yes! You’re smart!",

            // 新剧情（整合五个词汇）
            "Aya: So… this is your first day in Japan?",
            "Player: Yup. I landed last week. Still trying to figure out the trains.",
            "Aya: (laughs) Trains can be scary even for us. But hey—same uniform!",
            "Player: That’s how I spotted you. It was... reassuring.",
            "Aya: I’m glad! (looks down) Uh-oh... your kutsu are soaked.",
            "Player: Kutsu?",
            "Aya: (points at Player's feet) Your shoes.",
            "Player: Oh! Yeah… I forgot the ground stays wet here after rain.",
            "Aya: Actually… (opens her umbrella) you might need this. I have another one at school.",
            "Player: This is... a kasa?",
            "Aya: (nods, smiling)",
            "Player: Thanks. I owe you.",
            "Aya: Just don’t get your whole kaban drenched too.",
            "Player: Kaban… (adjusts shoulder strap) you mean my bag?",
            "Aya: See? You’re a natural.",
            "Player: (laughs) I just follow your clues.",
            "Aya: So... you took the train from where?",
            "Player: I walked to the eki near my dorm.",
            "Aya: Nice! Same line then. We’ll ride together often.",
            "Player: Sounds good. I was worried I’d get lost alone.",
            "Aya: Don’t worry. I’ll make sure you find the kyoushitsu too.",
            "Player: Kyoushitsu... is that our classroom?",
            "Aya: Exactly! Come on, let’s go claim seats before the scary senpai do."
    };

    int dialogueIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dialogue);

        characterName = findViewById(R.id.characterName);
        dialogueText = findViewById(R.id.dialogueText);
        characterImage = findViewById(R.id.characterImage);
        nextButton = findViewById(R.id.nextButton);
        quizButton = findViewById(R.id.quizButton);

        vocabMap.put("eki", new String[]{"駅", "えき", "station"});
        vocabMap.put("kutsu", new String[]{"靴", "くつ", "shoes"});
        vocabMap.put("kasa", new String[]{"傘", "かさ", "umbrella"});
        vocabMap.put("kaban", new String[]{"鞄", "かばん", "bag"});
        vocabMap.put("kyoushitsu", new String[]{"教室", "きょうしつ", "classroom"});

        showDialogue(dialogues[dialogueIndex]);

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialogueIndex++;
                if (dialogueIndex < dialogues.length) {
                    showDialogue(dialogues[dialogueIndex]);
                } else {
                    nextButton.setVisibility(View.GONE);
                    quizButton.setVisibility(View.VISIBLE);
                }
            }
        });

        quizButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DialogueActivity.this, QuizActivity.class);
                startActivity(intent);
            }
        });

        ImageButton homeButton = findViewById(R.id.homeButton);
        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DialogueActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish(); // ✅ 可选：防止用户返回对话页
            }
        });

        bgmPlayer = MediaPlayer.create(this, R.raw.dialogue_bgm); // bgm 为你的文件名，不含扩展名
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



    private void showDialogue(String sentence) {
        if (sentence.startsWith("Aya:")) {
            characterName.setText("Aya");
            sentence = sentence.replaceFirst("Aya:", "").trim();

            if (sentence.contains("laughs") || sentence.contains("smiling")) {
                characterImage.setImageResource(R.drawable.aya_smile);
            } else if (sentence.contains("Uh-oh") || sentence.contains("points")) {
                characterImage.setImageResource(R.drawable.aya_thinking_hand);
            } else {
                characterImage.setImageResource(R.drawable.aya);
            }

        } else if (sentence.startsWith("Player:")) {
            characterName.setText("You");
            sentence = sentence.replaceFirst("Player:", "").trim();
            characterImage.setImageResource(R.drawable.aya_smile); // 临时主角替代头像
        }

        SpannableString spannableString = new SpannableString(sentence);

        for (String word : vocabMap.keySet()) {
            if (sentence.contains(word)) {
                int start = sentence.indexOf(word);
                int end = start + word.length();
                final String[] vocab = vocabMap.get(word);

                spannableString.setSpan(new ClickableSpan() {
                    @Override
                    public void onClick(View widget) {
                        showVocabularyPopup(word, vocab[0], vocab[1], vocab[2]);
                    }
                }, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            }
        }

        dialogueText.setText(spannableString);
        dialogueText.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void showVocabularyPopup(String word, String kana, String romaji, String meaning) {
        String message = "Word: " + word +
                "\nKana: " + kana +
                "\nRomaji: " + romaji +
                "\nMeaning: " + meaning;

        new AlertDialog.Builder(this)
                .setTitle("Word Info")
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}
