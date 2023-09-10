package com.student.websitetracker.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class WordsToBlurModel {

    @SerializedName("id")
    @Expose
    long id;
    @SerializedName("word")
    @Expose
    String word;

    public long getId() {
        return id;
    }

    public String getWord() {
        return word;
    }
}
