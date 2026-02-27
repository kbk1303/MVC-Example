package local.lyngberg.repositories;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import local.lyngberg.models.Cat;

@Component
public class DataInitializer implements CommandLineRunner {
    
    private final CatRepository catRepository;
    
    public DataInitializer(CatRepository catRepository) {
        this.catRepository = catRepository;
    }
    
    @Override
    public void run(String... args) throws Exception {
        // Initial katte data
        catRepository.save(new Cat("Misser", "Perser", 3, "En fluffy og kælen kat"));
        catRepository.save(new Cat("Whiskers", "Siameser", 2, "En elegant og intelligent kat"));
        catRepository.save(new Cat("Shadow", "Sort Domestic", 4, "En mystisk og nysgerrig kat"));
        catRepository.save(new Cat("Snowball", "Ragdoll", 1, "En hvid og blød killing"));
    }
}