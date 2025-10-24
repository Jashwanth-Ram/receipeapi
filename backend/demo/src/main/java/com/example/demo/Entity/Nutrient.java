package com.example.demo.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
@JsonIgnoreProperties(ignoreUnknown = true)

public class Nutrient 
{
    @Column(length = 1000)
    private String calories;
    @Column(length = 1000)
    private String carbohydrateContent;
    @Column(length = 1000)

    private String cholesterolContent;
    @Column(length = 1000)

    private String fiberContent;
    @Column(length = 1000)

    private String proteinContent;
    @Column(length = 1000)

    private String saturatedFatContent;
    @Column(length = 1000)

    private String sodiumContent;
    @Column(length = 1000)

    private String sugarContent;
    @Column(length = 1000)

    private String fatContent;
    @Column(length = 1000)

    private String unsaturatedFatContent;

    


    public Nutrient(String calories, String carbohydrateContent, String cholesterolContent, String fiberContent,
            String proteinContent, String saturatedFatContent, String sodiumContent, String sugarContent,
            String fatContent, String unsaturatedFatContent) {
        this.calories = calories;
        this.carbohydrateContent = carbohydrateContent;
        this.cholesterolContent = cholesterolContent;
        this.fiberContent = fiberContent;
        this.proteinContent = proteinContent;
        this.saturatedFatContent = saturatedFatContent;
        this.sodiumContent = sodiumContent;
        this.sugarContent = sugarContent;
        this.fatContent = fatContent;
        this.unsaturatedFatContent = unsaturatedFatContent;
    }

    public Nutrient(){}


    public String getCalories() {
        return calories;
    }
    public void setCalories(String calories) {
        this.calories = calories;
    }
    public String getCarbohydrateContent() {
        return carbohydrateContent;
    }
    public void setCarbohydrateContent(String carbohydrateContent) {
        this.carbohydrateContent = carbohydrateContent;
    }
    public String getCholesterolContent() {
        return cholesterolContent;
    }
    public void setCholesterolContent(String cholesterolContent) {
        this.cholesterolContent = cholesterolContent;
    }
    public String getFiberContent() {
        return fiberContent;
    }
    public void setFiberContent(String fiberContent) {
        this.fiberContent = fiberContent;
    }
    public String getProteinContent() {
        return proteinContent;
    }
    public void setProteinContent(String proteinContent) {
        this.proteinContent = proteinContent;
    }
    public String getSaturatedFatContent() {
        return saturatedFatContent;
    }
    public void setSaturatedFatContent(String saturatedFatContent) {
        this.saturatedFatContent = saturatedFatContent;
    }
    public String getSodiumContent() {
        return sodiumContent;
    }
    public void setSodiumContent(String sodiumContent) {
        this.sodiumContent = sodiumContent;
    }
    public String getSugarContent() {
        return sugarContent;
    }
    public void setSugarContent(String sugarContent) {
        this.sugarContent = sugarContent;
    }
    public String getFatContent() {
        return fatContent;
    }
    public void setFatContent(String fatContent) {
        this.fatContent = fatContent;
    }
    public String getUnsaturatedFatContent() {
        return unsaturatedFatContent;
    }
    public void setUnsaturatedFatContent(String unsaturatedFatContent) {
        this.unsaturatedFatContent = unsaturatedFatContent;
    }

    


}
