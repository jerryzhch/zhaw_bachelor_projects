package com.example.demoinitial.domain.enums;

public enum ProjectType {
    QualityProjectType("QualityProjectType"), DesignProjectType("DesignProjectType");

    public final String value;

    ProjectType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
