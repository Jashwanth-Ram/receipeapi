package com.example.demo.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Receipe;
import com.example.demo.Repository.ReceipeRepository;
import com.example.demo.Util.ReceipeSpec;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class ReceipeService {

    @Autowired
    ReceipeRepository receipeRepository;

    public void loadData() throws IOException
    {
        
    InputStream inputStream = new ClassPathResource("US_recipes_null.json").getInputStream();
    ObjectMapper objectMapper = new ObjectMapper();

    TypeReference<Map<String,Receipe>> typeReference = new TypeReference<>(){};


    Map<String,Receipe> rec= objectMapper.readValue(inputStream, typeReference);

    Collection<Receipe> receipes =rec.values();


    receipes.forEach(receipe->{

    if(receipe.getRating()!=null&&receipe.getRating().equals("NaN")) receipe.setRating(null);
    if(receipe.getCook_time()!=null&&receipe.getCook_time().equals("NaN")) receipe.setCook_time(null);
    if(receipe.getPrep_time()!=null&&receipe.getPrep_time().equals("NaN")) receipe.setPrep_time(null);
    if(receipe.getTotal_time()!=null&&receipe.getTotal_time().equals("NaN")) receipe.setTotal_time(null);

    if(receipe.getTotal_time()==null)
    {
        int time= 0;
        if(receipe.getCook_time()!=null) time+=receipe.getCook_time();
        if(receipe.getPrep_time()!=null) time+=receipe.getPrep_time();
        receipe.setTotal_time(time);
    }

      if(receipe.getNutrients()!=null && receipe.getNutrients().getCalories()!=null){
                Double calories = Double.valueOf(receipe.getNutrients().getCalories().split(" ")[0]);
                receipe.setCalories(calories);
            }

   
     });
          receipeRepository.saveAll(receipes);

    }

    public Map<String,Object> getAllReceipes(int page,int limit)
    {
        Pageable pageable =PageRequest.of(page,limit,Sort.by("rating").descending());
        Page<Receipe> receipe = receipeRepository.findAll(pageable);

        Map<String,Object> response = new HashMap<>();


        response.put("page",page);
        response.put("limit",limit);
        response.put("total",receipe.getTotalPages());
        response.put("data",receipe.getContent());

        return response;


    }

     public Map<String,Object> search(String calories,String title,
     String cuisine,String total_time,String rating)
     {
           Specification specification  = 
        ReceipeSpec.titleContains(title)
        .and(ReceipeSpec.hasCalories(calories))
        .and(ReceipeSpec.cuisineContains(cuisine))
        .and(ReceipeSpec.hasTotalTime(total_time))
        .and(ReceipeSpec.hasRating(rating));

        List<Receipe> receipes = receipeRepository.findAll(specification);
        Map<String,Object> res= new HashMap<>();
        res.put("data",receipes);
        return res;

       


     }
 


    
}
