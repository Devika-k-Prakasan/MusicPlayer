package com.example.musicplayer;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.media.MediaPlayer;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
    Button btn1,btn2,btn3;
    MediaPlayer mediaplayer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btn1=findViewById(R.id.buttonplay);
        btn2=findViewById(R.id.buttonpause);
        btn3=findViewById(R.id.buttonstop);

        mediaplayer= MediaPlayer.create(this, R.raw.sample);
        btn1.setOnClickListener(v -> {
            if (!mediaplayer.isPlaying()) {
                mediaplayer.start();
                btn1.setText("Pause");
            }
            else
            {
                mediaplayer.pause();
                btn1.setText("play");
            }

        });
                btn3.setOnClickListener(v -> {

                        mediaplayer.stop();
                });
    }
}