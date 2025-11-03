package com.openapi.nasa.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Entity
@Table(name = "apod")
@Builder
public class NasaApod {

        @Column(name = "id")
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Id
        int id;

        @Column(name = "copyRight")
        @Size(min=1,message = "is required")
        String copyRight;

        @Size(min=1,message = "is required")
        @NotNull(message = "is required")
        @Column(name = "Date")
        String date;

        @Lob
        @NotNull(message = "is required")
        @Size(min = 1)
        @Column(name = "Explanation")
        String explanation;

        @Size(min = 1,message = "is  required")
        @Column(name = "hdurl")
        String hdurl;

        @NotNull(message = "is required")
        @Size(min = 1,message = "is required")
        @Column(name = "Title")
        String title;

        @NotNull(message = "is required")
        @Size(min = 1,message = "is required")
        @Column(name = "url")
        String url;

    public NasaApod() {
    }

    public NasaApod(int id,String copyRight, String date, String explanation, String hdurl, String title, String url) {
        this.copyRight = copyRight;
        this.date = date;
        this.explanation = explanation;
        this.hdurl = hdurl;
        this.title = title;
        this.url = url;
    }

    public int getId() {
        return id;
    }

    public String getCopyRight() {
        return copyRight;
    }

    public String getDate() {
        return date;
    }

    public String getExplanation() {
        return explanation;
    }

    public String getHdurl() {
        return hdurl;
    }

    public String getTitle() {
        return title;
    }

    public String getUrl() {
        return url;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public void setCopyRight(String copyRight) {
        this.copyRight = copyRight;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setHdurl(String hdurl) {
        this.hdurl = hdurl;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public String toString() {
        return "NasaApod{" +
                "id=" + id +
                ", copyRight='" + copyRight + '\'' +
                ", date='" + date + '\'' +
                ", explanation='" + explanation + '\'' +
                ", hdurl='" + hdurl + '\'' +
                ", title='" + title + '\'' +
                ", url='" + url + '\'' +
                '}';
    }

}
