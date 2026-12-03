package com.hydrorain.guard.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class AssessmentForm {

    @NotBlank(message = "Assessment name is required")
    private String assessmentName;

    @NotBlank(message = "City is required")
    private String city;

    @Positive(message = "Roof area must be greater than zero")
    private double roofArea;

    @NotBlank(message = "Please select a roof type")
    private String roofType;

    @Positive(message = "Annual rainfall must be greater than zero")
    private double annualRainfall;

    @NotBlank(message = "Please select a soil type")
    private String soilType;

    @PositiveOrZero(message = "Open area cannot be negative")
    private double openArea;

    @PositiveOrZero(message = "Water table depth cannot be negative")
    private double waterTableDepth;

    public String getAssessmentName() {
        return assessmentName;
    }

    public void setAssessmentName(String assessmentName) {
        this.assessmentName = assessmentName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public double getRoofArea() {
        return roofArea;
    }

    public void setRoofArea(double roofArea) {
        this.roofArea = roofArea;
    }

    public String getRoofType() {
        return roofType;
    }

    public void setRoofType(String roofType) {
        this.roofType = roofType;
    }

    public double getAnnualRainfall() {
        return annualRainfall;
    }

    public void setAnnualRainfall(double annualRainfall) {
        this.annualRainfall = annualRainfall;
    }

    public String getSoilType() {
        return soilType;
    }

    public void setSoilType(String soilType) {
        this.soilType = soilType;
    }

    public double getOpenArea() {
        return openArea;
    }

    public void setOpenArea(double openArea) {
        this.openArea = openArea;
    }

    public double getWaterTableDepth() {
        return waterTableDepth;
    }

    public void setWaterTableDepth(double waterTableDepth) {
        this.waterTableDepth = waterTableDepth;
    }
}