package com.example.demo.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)

public class Receipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
     @Column(length = 1000)

    private String cuisine;
    @Column(length = 1000)

    private String title;
    private Double rating;
    
    private Integer prep_time;
    private Integer cook_time;
    private Integer total_time;
    @Column(length = 1000)

    private String description;

    @Embedded
    @AttributeOverrides({
     @AttributeOverride(name = "calories", column = @Column(name = "nutrient_calories"))
    })
    private Nutrient nutrients;
@Column(length = 1000)

    private String serves;
    private Double calories;

    public Receipe(){}


    public Receipe(Integer id, String cuisine, String title, Double rating, Integer prep_time, Integer cook_time,
            Integer total_time, String description, Nutrient nutrients, String serves, Double calories) {
        this.id = id;
        this.cuisine = cuisine;
        this.title = title;
        this.rating = rating;
        this.prep_time = prep_time;
        this.cook_time = cook_time;
        this.total_time = total_time;
        this.description = description;
        this.nutrients = nutrients;
        this.serves = serves;
        this.calories = calories;
    }


    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getCuisine() {
        return cuisine;
    }
    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public Double getRating() {
        return rating;
    }
    public void setRating(Double rating) {
        this.rating = rating;
    }
    public Integer getPrep_time() {
        return prep_time;
    }
    public void setPrep_time(Integer prep_time) {
        this.prep_time = prep_time;
    }
    public Integer getCook_time() {
        return cook_time;
    }
    public void setCook_time(Integer cook_time) {
        this.cook_time = cook_time;
    }
    public Integer getTotal_time() {
        return total_time;
    }
    public void setTotal_time(Integer total_time) {
        this.total_time = total_time;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public Nutrient getNutrients() {
        return nutrients;
    }
    public void setNutrients(Nutrient nutrients) {
        this.nutrients = nutrients;
    }
    public String getServes() {
        return serves;
    }
    public void setServes(String serves) {
        this.serves = serves;
    }
    public Double getCalories() {
        return calories;
    }
    public void setCalories(Double calories) {
        this.calories = calories;
    }


    




    
}
