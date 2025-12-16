package com.manager.service;

import com.manager.entity.Manager;
import com.manager.exceptions.ManagerNotFoundException;
import com.manager.repository.ManagerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceManager
{
    @Autowired
    private ManagerRepository mangerrepo;

    public Manager addManager(Manager manager)
    {
        return mangerrepo.save(manager);
    }

    public List<Manager> getAllManager()
    {
        return mangerrepo.findAll();
    }

    public Manager getById(Long id)
    {
        /*Optional<Manager> findById = mangerrepo.findById(id);
        if(findById.isPresent())
        {
            return findById.get();
        }
        return null; */

        return mangerrepo.findById(id).orElseThrow(()->new ManagerNotFoundException("Id not found : "+id));
    }

    public Manager getByName(String name)
    {
         return mangerrepo.findByName(name).orElseThrow(()->new ManagerNotFoundException("Name not found : "+name));
    }

    public void deleteById(Long id)
    {
        mangerrepo.deleteById(id);
    }



}
