package local.lyngberg.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import local.lyngberg.models.Cat;

@Repository
public interface CatRepository extends JpaRepository<Cat, Long> {
}