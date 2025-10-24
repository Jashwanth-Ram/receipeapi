package com.example.demo.Util;

import org.springframework.data.jpa.domain.Specification;

import com.example.demo.Entity.Receipe;

public class ReceipeSpec {

 public static Specification<Receipe> titleContains(String title)
 {
    return (root,query,cb)->
    (title==null||title.isEmpty())?null: 
    cb.like(cb.lower(root.get("title")),"%"+title.toLowerCase()+"%");

    }

    public static Specification<Receipe> cuisineContains(String cuisine){

        return (root,query,cb)-> 
        (cuisine==null||cuisine.isEmpty())?null:
        cb.equal(cb.lower(root.get("cuisine")), cuisine.toLowerCase());
        
    }

   public static Specification<Receipe> hasCalories(String calories){
        return numericFilter("calories", calories);
    }

    public static Specification<Receipe> hasTotalTime(String totalTime){
        return numericFilter("total_time", totalTime);
    }

    public static Specification<Receipe> hasRating(String rating){
        return numericFilter("rating", rating);
    }

    public static Specification<Receipe> numericFilter(String field, String expression)
    {
        return (root,query,cb)->
        {
        if(expression == null) return null;
        else if(expression.startsWith(">="))
        {
            return cb.greaterThanOrEqualTo(cb.toDouble(root.get(field)), Double.valueOf(expression.substring(2)));
        }
        else if(expression.startsWith("<="))
        {
            return cb.lessThanOrEqualTo(cb.toDouble(root.get(field)), Double.valueOf(expression.substring(2)));
        }
        else if(expression.startsWith("<"))
        {
            return cb.lessThan(cb.toDouble(root.get(field)), Double.valueOf(expression.substring(1)));
        }
        else if(expression.startsWith(">"))
        {
            return cb.greaterThan(cb.toDouble(root.get(field)), Double.valueOf(expression.substring(1)));
        }
         else
        {
            return cb.equal(cb.toDouble(root.get(field)), Double.valueOf(expression));
        }


        };
       
    }    
}
