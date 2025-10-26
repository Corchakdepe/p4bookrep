package miHexagonal.db.driven_adapter.jparepository;


import miHexagonal.db_driven_adapter.domain.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HAAJpaRepository extends JpaRepository<BookEntity, Long> {
}
