
package org.example.laptop_springboot_project;

import org.example.laptop_springboot_project.model.Laptop;
import org.example.laptop_springboot_project.service.LaptopService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class LaptopSpringbootProjectApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(LaptopSpringbootProjectApplication.class, args);

        LaptopService service = context.getBean(LaptopService.class);

        // Insert laptop
        Laptop lap = new Laptop();

//        lap.setId(45);
//        lap.setName("hp");
//        lap.setPrice(60000);
//        lap.setRam(8);
//
//        service.save(lap);

        // Display all laptops
        List<Laptop> list = service.findAll();

        System.out.println("Printing all laptop details:");
        System.out.println(list);

        // Get laptop by ID
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the id:");
        int id = sc.nextInt();

        Laptop getById = service.getById(id);

        System.out.println("Printing data based on id:");
        System.out.println(getById);

        sc.close();
    }
}
