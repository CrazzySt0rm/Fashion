package qwe.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import qwe.models.Fashion;

import java.util.Optional;

@Repository
public interface FashionRepository extends JpaRepository<Fashion, Long> {

    Optional<Fashion> findByUrl(String url);
}
