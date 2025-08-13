package com.example.busBoking1.Controller;

import com.example.busBoking1.Service.LogDetailService;
import com.example.busBoking1.Source.LogDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
 @RestController
@RequestMapping("/login")
 @CrossOrigin
public class LogDetailController {
    @Autowired
    LogDetailService serve;
    @GetMapping("/{id}")
    public LogDetail getById(@PathVariable int id){
        return  serve.getById(id);
    }
    @PutMapping("/adduser")
    public void putUser(@RequestBody LogDetail user){
        serve.putUser(user);
    }
}
