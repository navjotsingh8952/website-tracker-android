package com.student.websitetracker;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.student.websitetracker.adapters.AlertAdapter;
import com.student.websitetracker.models.AlertModel;
import com.student.websitetracker.retorfitClientAndService.RetrofitClient;
import com.student.websitetracker.retorfitClientAndService.WebServices;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AlertActivity extends AppCompatActivity {
    ListView listViewAlerts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alert);
        findID();
        getWebsitesData();
    }

    private void findID() {
        listViewAlerts = findViewById(R.id.list_view_alerts);
    }


    private void getWebsitesData() {

        WebServices webServices = RetrofitClient.getClient(Constants.SERVER_NAME).create(WebServices.class);

        webServices.get_alerts(Constants.TOKEN, 500).enqueue(new Callback<List<AlertModel>>() {
            @Override
            public void onResponse(Call<List<AlertModel>> call, Response<List<AlertModel>> response) {
                List<AlertModel> alertModels = response.body();
                if (alertModels != null) {
                    AlertAdapter alertAdapter = new AlertAdapter(alertModels);
                    listViewAlerts.setAdapter(alertAdapter);
                }

            }

            @Override
            public void onFailure(Call<List<AlertModel>> call, Throwable t) {

            }
        });

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}