package com.example.demo.Controller;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.ReceipeService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class ReceipeController {

    @Autowired
    ReceipeService receipeService;

    @GetMapping("api/loadData")
    public void loadData()
    {
        try {
            receipeService.loadData();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
            System.out.println("Error saving!!!!");
        }
    }

    @GetMapping("api/receipes")
    public Map<String,Object> getAllReceipes(@RequestParam(defaultValue = "1") int page,@RequestParam(defaultValue = "10") int limit)
    {
        return receipeService.getAllReceipes(page, limit);
    }

    @GetMapping("api/search")
    public Map<String, Object> searchRecipes(@RequestParam(required = false) String title, @RequestParam(required = false) String calories, @RequestParam(required = false) String rating, @RequestParam(required = false) String total_time, @RequestParam(required = false) String cuisine) {
    {
        return receipeService.search(calories, title, cuisine, total_time, rating);
    }

}






    
    
}
