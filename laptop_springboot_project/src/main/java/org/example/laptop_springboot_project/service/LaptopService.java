
package org.example.laptop_springboot_project.service;

import org.example.laptop_springboot_project.model.Laptop;
import org.example.laptop_springboot_project.repo.LaptopRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LaptopService {

    @Autowired
    private LaptopRepo repo;

    // Save laptop~
    public void save(Laptop lap) {
        repo.save(lap);
    }

    // Get all laptops
    public List<Laptop> findAll() {
        return repo.findAll();
    }

    // Get laptop by ID
    public Laptop getById(int id) {
        return repo.getById(id);
    }
}
