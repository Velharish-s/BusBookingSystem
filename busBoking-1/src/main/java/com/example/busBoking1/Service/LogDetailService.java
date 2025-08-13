package com.example.busBoking1.Service;

import com.example.busBoking1.Repo.LogDetailRepo;
import com.example.busBoking1.Source.LogDetail;
import com.example.busBoking1.Source.Passenger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LogDetailService {
    @Autowired
    LogDetailRepo repo;
    public LogDetail getById(int id) {
        return repo.getReferenceById(id);
    }
    public void putUser(LogDetail user){
        repo.save(user);
    }
}
