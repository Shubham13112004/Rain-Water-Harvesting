package com.hydrorain.guard.dto;

public class CalculationResult {

    private double runoffCoefficient;
    private double annualHarvestableLitres;
    private double firstFlushLitres;
    private double dailyAverageLitres;

    public double getRunoffCoefficient() {
        return runoffCoefficient;
    }

    public void setRunoffCoefficient(double runoffCoefficient) {
        this.runoffCoefficient = runoffCoefficient;
    }

    public double getAnnualHarvestableLitres() {
        return annualHarvestableLitres;
    }

    public void setAnnualHarvestableLitres(double annualHarvestableLitres) {
        this.annualHarvestableLitres = annualHarvestableLitres;
    }

    public double getFirstFlushLitres() {
        return firstFlushLitres;
    }

    public void setFirstFlushLitres(double firstFlushLitres) {
        this.firstFlushLitres = firstFlushLitres;
    }

    public double getDailyAverageLitres() {
        return dailyAverageLitres;
    }

    public void setDailyAverageLitres(double dailyAverageLitres) {
        this.dailyAverageLitres = dailyAverageLitres;
    }
}