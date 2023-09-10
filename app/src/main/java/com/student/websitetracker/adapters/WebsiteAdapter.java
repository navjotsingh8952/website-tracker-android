package com.student.websitetracker.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;
import com.student.websitetracker.R;
import com.student.websitetracker.models.WebsiteTrackerModel;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

public class WebsiteAdapter extends BaseAdapter {
    List<WebsiteTrackerModel> websiteTrackerModels;

    public WebsiteAdapter(List<WebsiteTrackerModel> websiteTrackerModels) {
        this.websiteTrackerModels = websiteTrackerModels;
    }

    @Override
    public int getCount() {
        return websiteTrackerModels.size();
    }

    @Override
    public Object getItem(int i) {
        return websiteTrackerModels.get(i);
    }

    @Override
    public long getItemId(int i) {
        return 25L * i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        LayoutInflater layoutInflater = LayoutInflater.from(viewGroup.getContext());
        view = layoutInflater.inflate(R.layout.adapter_website_tracker_item, viewGroup, false);


        TextView tvWebsiteName = view.findViewById(R.id.tv_website_name);
        ImageView ivIcon = view.findViewById(R.id.iv_icon);
        TextView tvDate = view.findViewById(R.id.tv_date);
        WebsiteTrackerModel websiteTrackerModel = websiteTrackerModels.get(i);

        tvWebsiteName.setText(websiteTrackerModel.getWebsiteUrl());
        Picasso.get()
                .load(websiteTrackerModel.getIconUrl())

                .into(ivIcon);
        tvDate.setText(convertToTimezone(websiteTrackerModel.getTimestamp(), "ACST"));
        return view;
    }

    public static String convertToTimezone(String isoDate, String timeZone) {
        SimpleDateFormat isoDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        isoDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));

        Date date;
        try {
            date = isoDateFormat.parse(isoDate);
        } catch (ParseException e) {
            e.printStackTrace();
            return "Invalid ISO date";
        }

        SimpleDateFormat asiaKolkataDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        asiaKolkataDateFormat.setTimeZone(TimeZone.getDefault());

        return asiaKolkataDateFormat.format(date);
    }
}
