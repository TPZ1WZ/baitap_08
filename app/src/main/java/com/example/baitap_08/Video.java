package com.example.baitap_08;

import java.io.Serializable;

public class Video implements Serializable {
    private String title, url, desc;

    public Video() {
    }

    public Video(String title, String url, String desc) {
        this.title = title;
        this.url = url;
        this.desc = desc;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}