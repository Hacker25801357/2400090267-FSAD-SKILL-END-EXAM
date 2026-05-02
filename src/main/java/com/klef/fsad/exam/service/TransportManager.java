package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

@Service
public class TransportManager 
{
    @Autowired
    TransportRepository TR;

    // Add Delivery
    public String addTransport(Transport t)
    {
        TR.save(t);
        return "Inserted transport successfully";
    }

    // Delete Delivery
    public String deleteTransport(Long tid)
    {
        if(TR.findById(tid).isPresent())
        {
            TR.deleteById(tid);
            return "Transport Deleted Successfully";
        }
        else
        {
            return "Transport not found";
        }
    }
}