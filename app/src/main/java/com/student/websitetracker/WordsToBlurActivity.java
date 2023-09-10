package com.student.websitetracker;

import android.os.Bundle;
import android.view.View;
import android.widget.GridView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.student.websitetracker.adapters.WordsToBlurAdapter;
import com.student.websitetracker.models.ResponseModel;
import com.student.websitetracker.models.WordsToBlurModel;
import com.student.websitetracker.retorfitClientAndService.RetrofitClient;
import com.student.websitetracker.retorfitClientAndService.WebServices;

import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WordsToBlurActivity extends AppCompatActivity {
    GridView gvWordsToBlur;
    TextInputEditText etWord;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_words_to_blur);
        findId();
        listeners();
        getWords();
    }

    private void getWords() {
        WebServices webServices = RetrofitClient.getClient(Constants.SERVER_NAME).create(WebServices.class);

        webServices.get_words().enqueue(new Callback<List<WordsToBlurModel>>() {
            @Override
            public void onResponse(Call<List<WordsToBlurModel>> call, Response<List<WordsToBlurModel>> response) {
                List<WordsToBlurModel> wordsToBlurModels = response.body();
                if (wordsToBlurModels != null) {
                    WordsToBlurAdapter wordsToBlurAdapter = new WordsToBlurAdapter(wordsToBlurModels);
                    gvWordsToBlur.setAdapter(wordsToBlurAdapter);
                }
            }

            @Override
            public void onFailure(Call<List<WordsToBlurModel>> call, Throwable t) {

            }
        });
    }


    private void findId() {
        gvWordsToBlur = findViewById(R.id.gv_words_to_blur);
        etWord = findViewById(R.id.et_word);
    }

    private void listeners() {
        findViewById(R.id.iv_add).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String word = Objects.requireNonNull(etWord.getText()).toString();

                if (!word.equals("")) {
                    addWord(word);


                } else {
                    Toast.makeText(getApplicationContext(), "Please enter a word", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void addWord(String word) {
        WebServices webServices = RetrofitClient.getClient(Constants.SERVER_NAME).create(WebServices.class);
        webServices.add_word(word).enqueue(new Callback<ResponseModel>() {
            @Override
            public void onResponse(Call<ResponseModel> call, Response<ResponseModel> response) {
                if (response.body().getStatus().equals("success")) {
                    etWord.setText("");
                    getWords();

                } else {
                    Toast.makeText(getApplicationContext(), response.body().getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ResponseModel> call, Throwable t) {

            }
        });
    }
}