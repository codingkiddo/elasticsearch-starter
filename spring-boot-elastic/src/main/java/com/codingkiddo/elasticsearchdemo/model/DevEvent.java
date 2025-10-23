package com.codingkiddo.elasticsearchdemo.model;

import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.DateFormat;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

@Document(indexName = "dev-events")
public class DevEvent {

    @Id
    private String id;

    @Field(type = FieldType.Keyword)
    private String userId;

    @Field(type = FieldType.Keyword)
    private String category;

    @Field(type = FieldType.Text)
    private String text;

    @Field(
    		  type = FieldType.Date,
    		  format = DateFormat.date_optional_time,
    		  pattern = "uuuu-MM-dd'T'HH:mm:ss[.SSS]X"
    		)
    		private Instant ts;

    @Field(type = FieldType.Scaled_Float, scalingFactor = 100)
    private Double amount;

    public DevEvent() {}

    public DevEvent(String id, String userId, String category, String text, Instant ts, Double amount) {
        this.id = id;
        this.userId = userId;
        this.category = category;
        this.text = text;
        this.ts = ts;
        this.amount = amount;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public Instant getTs() { return ts; }
    public void setTs(Instant ts) { this.ts = ts; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    @Override
    public String toString() {
        return "DevEvent{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", category='" + category + '\'' +
                ", text='" + text + '\'' +
                ", ts=" + ts +
                ", amount=" + amount +
                '}';
    }
}
