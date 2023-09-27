package com.student.websitetracker.retorfitClientAndService;


import com.student.websitetracker.models.AlertModel;
import com.student.websitetracker.models.ResponseModel;
import com.student.websitetracker.models.WebsiteTrackerModel;
import com.student.websitetracker.models.WordsToBlurModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface WebServices {


    @GET("/get_values.php")
    Call<List<WebsiteTrackerModel>> get_websites(@Query("token") String token, @Query("limit") int limit);

    @GET("/get_alert.php")
    Call<List<AlertModel>> get_alerts(@Query("token") String token, @Query("limit") int limit);

    @GET("/get_words_to_blur.php")
    Call<List<WordsToBlurModel>> get_words();

    @GET("/add_word.php")
    Call<ResponseModel> add_word(@Query("word") String word);


}