package com.sample.data;

public class Interest {
    private final String interestId;
    private final String label;
    private final String description;

    public Interest(String interestId, String label, String description) {
        this.interestId = interestId;
        this.label = label;
        this.description = description;
    }

    public String getInterestId() {
        return interestId;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }

    public String getDisplayName() {
        return label + " (" + interestId + ")";
    }
}
