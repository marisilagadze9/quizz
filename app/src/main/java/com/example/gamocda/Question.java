package com.example.gamocda;

import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
public class Question extends AppCompatActivity {
    String question;
    List<String> options;
    int correctAns;

    public Question(String question, List<String>options, int correctAns){
        this.question=question;
        this.options=options;
        this.correctAns=correctAns;
    }

    public String getQuestion(){
        return question;
    }

    public List<String>getOptions(){
        return options;
    }

    public int getCorrectAns(){
        return correctAns;
    }



}
