package com.student.websitetracker.adapters;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import android.widget.Toast;

import com.student.websitetracker.R;
import com.student.websitetracker.Utilities;
import com.student.websitetracker.models.AlertModel;

import java.util.List;

public class AlertAdapter extends BaseAdapter {
    List<AlertModel> alertModels;

    public AlertAdapter(List<AlertModel> alertModels) {
        this.alertModels = alertModels;
    }

    @Override
    public int getCount() {
        return alertModels.size();
    }

    @Override
    public Object getItem(int i) {
        return alertModels.get(i);
    }

    @Override
    public long getItemId(int i) {
        return 25L * i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        LayoutInflater layoutInflater = LayoutInflater.from(viewGroup.getContext());
        view = layoutInflater.inflate(R.layout.adapter_alert_item, viewGroup, false);


        TextView tvWebsiteName = view.findViewById(R.id.tv_website_name);
        TextView tvWord = view.findViewById(R.id.tv_word);
        TextView tvDate = view.findViewById(R.id.tv_date);
        AlertModel alertModel = alertModels.get(i);

        tvWebsiteName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(layoutInflater.getContext(), alertModel.getHref(), Toast.LENGTH_SHORT).show();
            }
        });
        tvWebsiteName.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                ClipboardManager clipboardManager = (ClipboardManager) layoutInflater.getContext().getSystemService(Context.CLIPBOARD_SERVICE);

                // Create a ClipData object to store the text to copy
                ClipData clipData = ClipData.newPlainText("text label", alertModel.getHref());

                // Set the ClipData to the clipboard
                clipboardManager.setPrimaryClip(clipData);

                // Optionally, show a toast message to indicate that the text has been copied
                Toast.makeText(layoutInflater.getContext(), "Text copied to clipboard", Toast.LENGTH_SHORT).show();


                return false;
            }
        });
        tvWord.setText(alertModel.getWord());
        tvWebsiteName.setText(alertModel.getHost());
        tvDate.setText(Utilities.convertToTimezone(alertModel.getTimestamp()));
        return view;
    }
}
