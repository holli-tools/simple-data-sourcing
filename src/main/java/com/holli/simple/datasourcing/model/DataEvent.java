package com.holli.simple.datasourcing.model;

import lombok.*;

import java.time.*;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
public class DataEvent<T> {

    private String uniqueId;
    private Boolean deleted = false;
    private LocalDateTime timestamp;
    private String description = "";
    private T data;

    private DataEvent() {
    }

    public static <T> DataEvent<T> create() {
        return new DataEvent<>();
    }

    public DataEvent<T> setDataset(String uniqueId, String description, T data) {
        return setDataset(uniqueId, description, deleted, data);
    }

    public DataEvent<T> setDataset(String uniqueId, Boolean deleted, T data) {
        return setDataset(uniqueId, description, deleted, data);
    }

    public DataEvent<T> setDataset(String uniqueId, String description, Boolean deleted, T data) {
        this.uniqueId = uniqueId;
        this.description = description;
        this.deleted = deleted;
        this.data = data;
        this.timestamp = LocalDateTime.now();
        return this;
    }
}