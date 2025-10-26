package miHexagonal.core.driver_ports;
import miHexagonal.core.domain.*;
import miHexagonal.core.driven_ports.BookRepository;


public class BookServiceImp implements BookServices {
    private BookRepository bookRepository;

    public BookServiceImp(BookRepository bookRepository)
    {
        this.bookRepository = bookRepository;
    }

    public Book getBook(Long id)
    {
        return bookRepository.findById(id);
    }
}