package com.student.websitetracker.models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class WebsiteTrackerModel {
    @SerializedName("website_url")
    @Expose
    String websiteUrl;
    @SerializedName("icon_url")
    @Expose
    String iconUrl;

    @SerializedName("timestamp")
    @Expose
    String timestamp;

    public String getTimestamp() {
        return timestamp;
    }

    public String getWebsiteUrl() {
        return websiteUrl;
    }


    public String getIconUrl() {
        return iconUrl;
    }
}
