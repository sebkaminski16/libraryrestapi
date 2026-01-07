package io.github.sebkaminski16.libraryrestapiproject.bookcopy;

import io.github.sebkaminski16.libraryrestapiproject.book.BookDto;
import io.github.sebkaminski16.libraryrestapiproject.rent.RentDto;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import java.time.LocalDate;
import java.util.List;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookCopyController.class)
public class BookCopyControllerTestSuite {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookCopyService bookCopyService;

    @Autowired
    private ObjectMapper objectMapper;

    private BookCopyDto generateBookCopyDto() {
        return new BookCopyDto(1L, 1L,  BookCopyStatus.IN_CIRCULATION);
    }

    @Test
    public void testGetAllBookCopies() throws Exception {
        //given
        BookCopyDto bookCopyDto = generateBookCopyDto();
        when(bookCopyService.getBookCopies()).thenReturn(List.of(bookCopyDto));
        //when&then
        mockMvc.perform(get("/bookCopies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(bookCopyDto.id()))
                .andExpect(jsonPath("$[0].bookId").value(bookCopyDto.bookId()))
                .andExpect(jsonPath("$[0].status").value(String.valueOf(bookCopyDto.status())));
    }

    @Test
    public void testGetBookCopy() throws Exception {
        //given
        BookCopyDto bookCopyDto = generateBookCopyDto();
        when(bookCopyService.getBookCopy(bookCopyDto.id())).thenReturn(bookCopyDto);
        //when&then
        mockMvc.perform(get("/bookCopies/" + bookCopyDto.id()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(bookCopyDto.id()))
                .andExpect(jsonPath("$.bookId").value(bookCopyDto.bookId()))
                .andExpect(jsonPath("$.status").value(String.valueOf(bookCopyDto.status())));
    };

    @Test
    public void testGetBookCopyNotFoundStatus() throws Exception {
        //given
        Long id = 1L;
        when(bookCopyService.getBookCopy(id)).thenThrow(EntityNotFoundException.class);
        //when&then
        mockMvc.perform(get("/bookCopies/" + id))
                .andExpect(status().isNotFound())
                .andExpect(content().string("404 NOT FOUND"));
    };

    @Test
    public void testUpdateBookCopy() throws Exception {
        //given
        UpdateBookCopyDto updateBookCopyDto = new UpdateBookCopyDto(BookCopyStatus.IN_CIRCULATION);
        BookCopyDto bookCopyDto = generateBookCopyDto();
        when(bookCopyService.updateBookCopy(bookCopyDto.id(), updateBookCopyDto)).thenReturn(bookCopyDto);
        //when&then
        mockMvc.perform(patch("/bookCopies/" + bookCopyDto.id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateBookCopyDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(bookCopyDto.id()))
                .andExpect(jsonPath("$.bookId").value(bookCopyDto.bookId()))
                .andExpect(jsonPath("$.status").value(String.valueOf(bookCopyDto.status())));
    };

    @Test
    public void testGetBook() throws Exception {
        //given
        Long id = 1L;
        BookDto bookDto = new BookDto(1L, "A book", "John Doe", (short)1999);
        when(bookCopyService.getBook(id)).thenReturn(bookDto);
        //when&then
        mockMvc.perform(get("/bookCopies/" + id + "/book"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(bookDto.id()))
                .andExpect(jsonPath("$.title").value(bookDto.title()))
                .andExpect(jsonPath("$.author").value(bookDto.author()))
                .andExpect(jsonPath("$.releaseYear").value(String.valueOf(bookDto.releaseYear())));
    };

    @Test
    public void testGetRents() throws Exception {
        //given
        Long id = 1L;
        RentDto rentDto = new RentDto(1L, 1L, 1L, LocalDate.now(), null);
        when(bookCopyService.getRents(id)).thenReturn(List.of(rentDto));
        //when&then
        mockMvc.perform(get("/bookCopies/" + id + "/rents"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(rentDto.id()))
                .andExpect(jsonPath("$[0].bookCopyId").value(rentDto.bookCopyId()))
                .andExpect(jsonPath("$[0].readerId").value(rentDto.readerId()))
                .andExpect(jsonPath("$[0].rentedOn").value(String.valueOf(rentDto.rentedOn())))
                .andExpect(jsonPath("$[0].returnedOn").value(rentDto.returnedOn()));
    };
}
