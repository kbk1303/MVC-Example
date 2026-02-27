package local.lyngberg.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import local.lyngberg.models.Cat;
import local.lyngberg.repositories.CatRepository;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class CatController {
    
    @Autowired
    private CatRepository catRepository;
    
    @GetMapping("/cats")
    public List<Cat> getAllCats() {
        return catRepository.findAll();
    }
    
    @GetMapping("/cats/{id}")
    public Cat getCatById(@PathVariable Long id) {
        return catRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cat not found"));
    }
}