package com.example.gamocda;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    Button startsbtn, nextbtn,restartbtn;
    LinearLayout quizzlayout,result,temp;
    TextView correct,wrong,question,count,resulttxt,timer;
    RadioGroup rdoption;
    RadioButton rb1,rb2,rb3,rb4;

    List<Question> questionList;
    int currentIndex=0;
    int correctCount=0;
    int wrongCount=0;
    boolean answered = false;

    Handler timerHandler;
    Runnable timerRunnable;
    int seconds=0;
    boolean timerrunnin=false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.layout);

        question=findViewById(R.id.question);
        startsbtn=findViewById(R.id.startbtn);
        nextbtn=findViewById(R.id.nextbtn);

        quizzlayout=findViewById(R.id.quizLayout);
        correct=findViewById(R.id.correct);
        wrong=findViewById(R.id.wrong);
        count=findViewById(R.id.count);
        rdoption=findViewById(R.id.rdoption);
        rb1=findViewById(R.id.rb1);
        rb2=findViewById(R.id.rb2);
        rb3=findViewById(R.id.rb3);
        rb4=findViewById(R.id.rb4);
        restartbtn=findViewById(R.id.restartbtn);
        resulttxt=findViewById(R.id.resulttxt);
        result=findViewById(R.id.result);
        temp=findViewById(R.id.temp);
        timer=findViewById(R.id.timer);


        quizzlayout.setVisibility(View.GONE);
        result.setVisibility(View.GONE);
        temp.setVisibility(View.GONE);

        questionList=questionBank.getQuestions();

        timerHandler=new Handler();
        timerRunnable=new Runnable() {
            @Override
            public void run() {
                if (timerrunnin) {
                    int min = seconds / 60;
                    int sec = seconds % 60;
                    timer.setText(String.format("%02d:%02d", min, sec));
                    seconds++;
                    timerHandler.postDelayed(this, 1000);
                }
            }
        };

        startsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startsbtn.setVisibility(View.GONE);
                quizzlayout.setVisibility(View.VISIBLE);
                temp.setVisibility(View.VISIBLE);
                seconds=0;
                timerrunnin=true;
                timerHandler.postDelayed(timerRunnable, 0);
                showQuestion();
            }
        });

        nextbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(!answered){
                    checkanswer();
                }
                else{
                    currentIndex++;
                    if(currentIndex<questionList.size()){
                        showQuestion();
                    }
                    else{
                        finishquizz();
                    }
                }
            }
        });



    }
    void showQuestion() {
        Question q=questionList.get(currentIndex);
        question.setText(q.getQuestion());
        rdoption.clearCheck();
        List<String>options=q.getOptions();

        for (int i=0; i<rdoption.getChildCount(); i++) {
            RadioButton rb=(RadioButton) rdoption.getChildAt(i);
            rb.setTextColor(ContextCompat.getColor(this, android.R.color.black));
        }

        rb1.setVisibility(View.GONE);
        rb2.setVisibility(View.GONE);
        rb3.setVisibility(View.GONE);
        rb4.setVisibility(View.GONE);

        if(options.size()>0){
            rb1.setText(options.get(0));
            rb1.setVisibility(View.VISIBLE);
        }

        if(options.size()>1){
            rb2.setText(options.get(1));
            rb2.setVisibility(View.VISIBLE);
        }

        if(options.size()>2){
            rb3.setText(options.get(2));
            rb3.setVisibility(View.VISIBLE);
        }
        if(options.size()>3){
            rb4.setText(options.get(3));
            rb4.setVisibility(View.VISIBLE);
        }

        count.setText((currentIndex + 1) +"/"+ questionList.size());
        answered=false;

    }

    void checkanswer(){
        int selectid=rdoption.getCheckedRadioButtonId();
        if(selectid==-1) return;

        RadioButton selectrb=findViewById(selectid);
        int selectindx=rdoption.indexOfChild(selectrb);

        Question q=questionList.get(currentIndex);
        if(selectindx == q.getCorrectAns()){
            correctCount++;
            selectrb.setTextColor(ContextCompat.getColor(this, android.R.color.holo_green_light));
        }
        else{
            wrongCount++;
            selectrb.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_light));

            RadioButton correctbt=(RadioButton)rdoption.getChildAt(q.getCorrectAns());
            correctbt.setTextColor(ContextCompat.getColor(this, android.R.color.holo_green_light));
        }

        answered=true;
        nextbtn.setText("შემდეგი");
        update();

    }

    void update(){
        count.setText((currentIndex+1)+"/"+questionList.size());
        correct.setText(String.valueOf(correctCount));
        wrong.setText(String.valueOf(wrongCount));
    }

    void finishquizz(){
        quizzlayout.setVisibility(View.GONE);
        temp.setVisibility(View.GONE);
        result.setVisibility(View.VISIBLE);
        timerrunnin=false;
        timerHandler.removeCallbacks(timerRunnable);

        if(correctCount>=15){
            resulttxt.setText("გილოცავთ თქვენ წარმატებით ჩააბარეთ გამოცდა");

        }
        else{
            resulttxt.setText("თქვენ ვერ ჩაავარეთ გამოცდა,კვლავ სცადეთ");
        }

        restartbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                timerrunnin=false;
                timerHandler.removeCallbacks(timerRunnable);


                correctCount=0;
                wrongCount=0;
                currentIndex=0;
                seconds=0;


                timer.setText("00:00");
                correct.setText("0");
                wrong.setText("0");


                result.setVisibility(View.GONE);
                quizzlayout.setVisibility(View.VISIBLE);
                temp.setVisibility(View.VISIBLE);


                showQuestion();


                timerrunnin=true;
                timerHandler.postDelayed(timerRunnable, 0);
            }
        });
    }
}