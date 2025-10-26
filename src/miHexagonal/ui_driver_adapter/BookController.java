package miHexagonal.ui_driver_adapter;
import miHexagonal.core.domain.*;
import miHexagonal.core.driver_ports.BookServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {
    @Autowired
    private BookServices bookService;

    @GetMapping("/books")
    public ResponseEntity getBook(@RequestParam Long id)
    {
        try
        {
            return ResponseEntity.ok(bookService.getBook(id));
        } catch (BookDoesNotExistException e)
        {
            return ResponseEntity.ok("We don't have this book!");
        } catch (Exception e)
        {
            return ResponseEntity.badRequest().build();
        }
    }
}