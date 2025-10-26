package miHexagonal.db.driven_adapter.jparepository;

import miHexagonal.core.driven_ports.BookRepository;
import miHexagonal.db_driven_adapter.domain.BookEntity;
import miHexagonal.core.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class JpaBookRepository implements BookRepository {

    @Autowired //enlaza repositorio y servicio
    private HAAJpaRepository haaJpaRepository;

    @Override
    public Book findById(Long id)
    {
        Optional<BookEntity> bookEntityOptional = haaJpaRepository.findById(id);
        BookEntity bookEntity = bookEntityOptional.orElseThrow(BookDoesNotExistException::new);
        return bookEntity.toBook();
    }
}
