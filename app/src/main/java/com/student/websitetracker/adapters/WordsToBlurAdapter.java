package com.student.websitetracker.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.student.websitetracker.R;
import com.student.websitetracker.models.WordsToBlurModel;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

public class WordsToBlurAdapter extends BaseAdapter {
    List<WordsToBlurModel> wordsToBlurModels;

    public WordsToBlurAdapter(List<WordsToBlurModel> wordsToBlurModels) {
        this.wordsToBlurModels = wordsToBlurModels;
    }

    @Override
    public int getCount() {
        return wordsToBlurModels.size();
    }

    @Override
    public Object getItem(int i) {
        return wordsToBlurModels.get(i);
    }

    @Override
    public long getItemId(int i) {
        return 25L * i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        LayoutInflater layoutInflater = LayoutInflater.from(viewGroup.getContext());
        view = layoutInflater.inflate(R.layout.adapter_words_to_blur, viewGroup, false);
        TextView tvWebsiteName = view.findViewById(R.id.tv_word);

        WordsToBlurModel wordsToBlurModel = wordsToBlurModels.get(i);

        tvWebsiteName.setText(wordsToBlurModel.getWord());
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
