package com.project.demo.dto;

import java.util.List;

public class TrafficResponse {

    private List<String> labels;
    private List<Integer> values;

    public TrafficResponse(
        List<String> labels,
        List<Integer> values
    ) {
        this.labels = labels;
        this.values = values;
    }

    public List<String> getLabels() {
        return labels;
    }

    public List<Integer> getValues() {
        return values;
    }
}
