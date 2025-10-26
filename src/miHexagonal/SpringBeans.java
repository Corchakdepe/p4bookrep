package miHexagonal;

import miHexagonal.core.driver_ports.BookServices;
import miHexagonal.core.driver_ports.BookServiceImp;
import miHexagonal.core.driven_ports.BookRepository;
import miHexagonal.core.driver_ports.BookServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringBeans {

    @Bean
    public BookServices bookService(final BookRepository bookRepository) {
        return new BookServiceImp(bookRepository);
    }
}