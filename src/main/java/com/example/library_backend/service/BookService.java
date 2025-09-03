    package com.example.library_backend.service;

    import com.example.library_backend.Entity.Book;
    import com.example.library_backend.dto.BookDto;
    import com.example.library_backend.repository.BookRepository;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.stereotype.Service;

    import java.util.ArrayList;
    import java.util.List;

    @Service
    public class BookService {

        @Autowired
        private BookRepository bookRepository;

        public List<BookDto> getAll(){
            List<Book> books = bookRepository.findAll();
            List<BookDto> bookDtos = new ArrayList<>();
            for (Book book : books) {
                BookDto bookDto = new BookDto();
                bookDto.setId(book.getId());
                bookDto.setTitle(book.getTitle());
                bookDto.setAuthor(book.getAuthor());
                bookDto.setIspn(book.getIspn());
                bookDto.setPublisheddate(book.getPublisheddate());
                bookDto.setAvailablecopies(book.getAvailablecopies());
                bookDtos.add(bookDto);
            }
            return bookDtos;
        }

        public List<BookDto> getBooksByAuthor(String author){
            List<Book> books = bookRepository.getBooksByAuthor(author);
            List<BookDto> bookDtos = new ArrayList<>();
            for (Book book : books) {
                BookDto bookDto = new BookDto();
                bookDto.setId(book.getId());
                bookDto.setTitle(book.getTitle());
                bookDto.setAuthor(book.getAuthor());
                bookDto.setIspn(book.getIspn());
                bookDto.setPublisheddate(book.getPublisheddate());
                bookDto.setAvailablecopies(book.getAvailablecopies());
                bookDtos.add(bookDto);
            }
            return bookDtos;
        }

        public List<BookDto> getBooksByTitle(String title){
            List<Book> books = bookRepository.getBooksByTitle(title);
            List<BookDto> bookDtos = new ArrayList<>();
            for (Book book : books) {
                BookDto bookDto = new BookDto();
                bookDto.setId(book.getId());
                bookDto.setTitle(book.getTitle());
                bookDto.setAuthor(book.getAuthor());
                bookDto.setIspn(book.getIspn());
                bookDto.setPublisheddate(book.getPublisheddate());
                bookDto.setAvailablecopies(book.getAvailablecopies());
                bookDtos.add(bookDto);
            }
            return bookDtos;
        }

        public BookDto createBook(BookDto bookDto){
            Book book = new Book();
            book.setTitle(bookDto.getTitle());
            book.setAuthor(bookDto.getAuthor());
            book.setIspn(bookDto.getIspn());
            book.setPublisheddate(bookDto.getPublisheddate());
            book.setAvailablecopies(bookDto.getAvailablecopies());
            Book savedBook = bookRepository.save(book);

            BookDto savedDto = new BookDto();
            savedDto.setId(savedBook.getId());
            savedDto.setTitle(savedBook.getTitle());
            savedDto.setAuthor(savedBook.getAuthor());
            savedDto.setIspn(savedBook.getIspn());
            savedDto.setPublisheddate(savedBook.getPublisheddate());
            savedDto.setAvailablecopies(savedBook.getAvailablecopies());
            return savedDto;
        }

        public BookDto updateBook(BookDto bookDto){
            Book book = bookRepository.findById(bookDto.getId())
                    .orElseThrow(() -> new RuntimeException("Book not found with id " + bookDto.getId()));

            book.setId(bookDto.getId());
            book.setTitle(bookDto.getTitle());
            book.setAuthor(bookDto.getAuthor());
            book.setIspn(bookDto.getIspn());
            book.setPublisheddate(bookDto.getPublisheddate());
            book.setAvailablecopies(bookDto.getAvailablecopies());

            Book savedBook = bookRepository.save(book);

            BookDto savedDto = new BookDto();
            savedDto.setId(savedBook.getId());
            savedDto.setTitle(savedBook.getTitle());
            savedDto.setAuthor(savedBook.getAuthor());
            savedDto.setIspn(savedBook.getIspn());
            savedDto.setPublisheddate(savedBook.getPublisheddate());
            savedDto.setAvailablecopies(savedBook.getAvailablecopies());
            return savedDto;
        }

        public void deleteBook(int id){
            Book book = bookRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Book not found with id " + id));
            bookRepository.delete(book);
        }
    }
