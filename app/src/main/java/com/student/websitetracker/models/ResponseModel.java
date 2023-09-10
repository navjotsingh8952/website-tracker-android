package com.student.websitetracker.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ResponseModel {

    @SerializedName("status")
    @Expose
    String status;
    @SerializedName("message")
    @Expose
    String message;

    @SerializedName("id")
    @Expose
    long id;

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public long getId() {
        return id;
    }
}
