package miHexagonal.core.driver_ports;

import miHexagonal.core.domain.Book;

public interface BookServices {
    Book getBook(Long id);
}