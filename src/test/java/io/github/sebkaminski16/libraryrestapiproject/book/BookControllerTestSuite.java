package io.github.sebkaminski16.libraryrestapiproject.book;

import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyDto;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyStatus;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.CreateBookCopyDto;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import java.util.List;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(BookController.class)
public class BookControllerTestSuite {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookService bookService;

    @Autowired
    private ObjectMapper objectMapper;

    private BookDto generateBookDto() {
        return new BookDto(1L, "A book", "John Doe", (short)1999);
    }

    @Test
    public void testGetAllBooks() throws Exception {
        //given
        BookDto bookDto = generateBookDto();
        when(bookService.getAllBooks()).thenReturn(List.of(bookDto));
        //when&then
        mockMvc.perform(get("/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(bookDto.id()))
                .andExpect(jsonPath("$[0].title").value(bookDto.title()))
                .andExpect(jsonPath("$[0].author").value(bookDto.author()))
                .andExpect(jsonPath("$[0].releaseYear").value(String.valueOf(bookDto.releaseYear())));
    }

    @Test
    public void testAddBook() throws Exception {
        //given
        CreateBookDto createBookDto = new CreateBookDto("A book", "John Doe", (short)1999);
        BookDto bookDto = generateBookDto();
        when(bookService.addBook(createBookDto)).thenReturn(bookDto);
        //when&then
        mockMvc.perform(post("/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createBookDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(bookDto.id()))
                .andExpect(jsonPath("$.title").value(bookDto.title()))
                .andExpect(jsonPath("$.author").value(bookDto.author()))
                .andExpect(jsonPath("$.releaseYear").value(String.valueOf(bookDto.releaseYear())));
    };


    @Test
    public void testGetBook() throws Exception {
        //given
        BookDto bookDto = generateBookDto();
        when(bookService.getBook(bookDto.id())).thenReturn(bookDto);
        //when&then
        mockMvc.perform(get("/books/" + bookDto.id()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(bookDto.id()))
                .andExpect(jsonPath("$.title").value(bookDto.title()))
                .andExpect(jsonPath("$.author").value(bookDto.author()))
                .andExpect(jsonPath("$.releaseYear").value(String.valueOf(bookDto.releaseYear())));
    };

    @Test
    public void testGetBookNotFoundStatus() throws Exception {
        //given
        Long id = 1L;
        when(bookService.getBook(id)).thenThrow(EntityNotFoundException.class);
        //when&then
        mockMvc.perform(get("/books/" + id))
                .andExpect(status().isNotFound())
                .andExpect(content().string("404 NOT FOUND"));
    };

    private BookCopyDto generateBookCopyDto() {
        return new BookCopyDto(1L, 1L,  BookCopyStatus.IN_CIRCULATION);
    }

    @Test
    public void testGetBookCopies() throws Exception {
        //given
        BookCopyDto bookCopyDto = generateBookCopyDto();
        when(bookService.getBookCopies(bookCopyDto.bookId())).thenReturn(List.of(bookCopyDto));
        //when&then
        mockMvc.perform(get("/books/" + bookCopyDto.bookId() + "/bookCopies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(bookCopyDto.id()))
                .andExpect(jsonPath("$[0].bookId").value(bookCopyDto.bookId()))
                .andExpect(jsonPath("$[0].status").value(String.valueOf(bookCopyDto.status())));
    };

    @Test
    public void testAddBookCopy() throws Exception {
        //given
        Long bookId =  1L;
        CreateBookCopyDto createBookCopyDto = new CreateBookCopyDto(BookCopyStatus.IN_CIRCULATION);
        BookCopyDto bookCopyDto = generateBookCopyDto();
        when(bookService.addBookCopy(bookId, createBookCopyDto)).thenReturn(bookCopyDto);
        //when&then
        mockMvc.perform(post("/books/" + bookCopyDto.bookId() + "/bookCopies")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createBookCopyDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(bookCopyDto.id()))
                .andExpect(jsonPath("$.bookId").value(bookCopyDto.bookId()))
                .andExpect(jsonPath("$.status").value(String.valueOf(bookCopyDto.status())));
    };

    @Test
    public void testGetAvailableToRentBookCopies() throws Exception {
        //given
        BookCopyDto bookCopyDto = generateBookCopyDto();
        when(bookService.getAvailableBookCopies(bookCopyDto.bookId())).thenReturn(List.of(bookCopyDto));
        //when&then
        mockMvc.perform(get("/books/" + bookCopyDto.bookId() + "/availability"))
                .andExpect(status().isOk());
    };
}
