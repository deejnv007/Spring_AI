package com.spring.gemini.entity;

import java.util.Date;

public class Tutorial {
    private String title;
    private String content;
    private String publishedYear;

    public Tutorial(String title, String content, String publishedYear) {
        this.title = title;
        this.content = content;
        this.publishedYear = publishedYear;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(String publishedYear) {
        this.publishedYear = publishedYear;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
