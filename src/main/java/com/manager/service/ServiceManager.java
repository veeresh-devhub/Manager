package com.manager.service;

import com.manager.entity.Manager;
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
        Optional<Manager> findById = mangerrepo.findById(id);
        if(findById.isPresent())
        {
            return findById.get();
        }
        return null;
    }

    public void deleteById(Long id)
    {
        mangerrepo.deleteById(id);
    }

}
