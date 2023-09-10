package com.student.websitetracker;

import android.os.Bundle;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.student.websitetracker.adapters.WebsiteAdapter;
import com.student.websitetracker.models.WebsiteTrackerModel;
import com.student.websitetracker.retorfitClientAndService.RetrofitClient;
import com.student.websitetracker.retorfitClientAndService.WebServices;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WebsiteTrackerActivity extends AppCompatActivity {
    ListView listViewWebsites;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_website_tracker);
        find_ID();
        listeners();
        getWebsitesData();
    }

    private void listeners() {

    }

    private void find_ID() {
        listViewWebsites = findViewById(R.id.list_view_websites);
    }


    private void getWebsitesData() {

        WebServices webServices = RetrofitClient.getClient(Constants.SERVER_NAME).create(WebServices.class);

        webServices.get_websites(Constants.TOKEN, 500).enqueue(new Callback<List<WebsiteTrackerModel>>() {
            @Override
            public void onResponse(Call<List<WebsiteTrackerModel>> call, Response<List<WebsiteTrackerModel>> response) {
                List<WebsiteTrackerModel> websiteTrackerModels = response.body();
                if (websiteTrackerModels != null) {
                    WebsiteAdapter websiteAdapter = new WebsiteAdapter(websiteTrackerModels);
                    listViewWebsites.setAdapter(websiteAdapter);
                }

            }

            @Override
            public void onFailure(Call<List<WebsiteTrackerModel>> call, Throwable t) {

            }
        });

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
