package com.manager.controller;

import com.manager.entity.Manager;
import com.manager.service.ServiceManager;
import jakarta.persistence.GeneratedValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ManagerController
{
    @Autowired
    private ServiceManager servicemanager;

    @PostMapping("/addmanager")
    public Manager addManager(@RequestBody Manager manager)
    {
        return servicemanager.addManager(manager);
    }

    @GetMapping("/getallmanager")
    public List<Manager> getAllManager()
    {
        return servicemanager.getAllManager();
    }

    @GetMapping("/getbyid/{id}")
    public Manager getById(@PathVariable Long id)
    {
        return servicemanager.getById(id);
    }

    @GetMapping("/getbyname/{name}")
    public Manager getByName(@PathVariable String name)
    {
        return servicemanager.getByName(name);
    }

    @DeleteMapping("/deletebyid/{id}")
    public void deletemanager(@PathVariable Long id)
    {
        servicemanager.deleteById(id);
    }

}
