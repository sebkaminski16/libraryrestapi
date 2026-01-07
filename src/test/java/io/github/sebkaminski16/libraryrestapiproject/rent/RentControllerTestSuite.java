package io.github.sebkaminski16.libraryrestapiproject.rent;

import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyDto;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyStatus;
import io.github.sebkaminski16.libraryrestapiproject.reader.ReaderDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import java.time.LocalDate;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.Mockito.*;

@WebMvcTest(RentController.class)
public class RentControllerTestSuite {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RentService rentService;

    @Autowired
    private ObjectMapper objectMapper;

    private RentDto generateRentDto() {
        return new RentDto(1L, 1L, 1L, LocalDate.now(), null);
    };

    @Test
    public void getAllRents() throws Exception {
        //given
        RentDto rentDto = generateRentDto();
        when(rentService.getAllRents()).thenReturn(List.of(rentDto));
        //when&then
        mockMvc.perform(get("/rents"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(rentDto.id()))
                .andExpect(jsonPath("$[0].readerId").value(rentDto.readerId()))
                .andExpect(jsonPath("$[0].bookCopyId").value(rentDto.bookCopyId()))
                .andExpect(jsonPath("$[0].rentedOn").value(String.valueOf(rentDto.rentedOn())));
    };

    @Test
    public void addRent() throws Exception {
        //given
        RentDto rentDto = generateRentDto();
        CreateRentDto createRentDto = new CreateRentDto(1L, 1L);
        when(rentService.addRent(createRentDto)).thenReturn(rentDto);
        //when&then
        mockMvc.perform(post("/rents")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createRentDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(rentDto.id()))
                .andExpect(jsonPath("$.readerId").value(rentDto.readerId()))
                .andExpect(jsonPath("$.bookCopyId").value(rentDto.bookCopyId()))
                .andExpect(jsonPath("$.rentedOn").value(String.valueOf(rentDto.rentedOn())));
    };

    @Test
    public void getRent() throws Exception {
        //given
        RentDto rentDto = generateRentDto();
        when(rentService.getRent(rentDto.id())).thenReturn(rentDto);
        //when&then
        mockMvc.perform(get("/rents/" + rentDto.id()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(rentDto.id()))
                .andExpect(jsonPath("$.readerId").value(rentDto.readerId()))
                .andExpect(jsonPath("$.bookCopyId").value(rentDto.bookCopyId()))
                .andExpect(jsonPath("$.rentedOn").value(String.valueOf(rentDto.rentedOn())));
    };

    @Test
    public void updateRent() throws Exception {
        //given
        RentDto rentDto = generateRentDto();
        UpdateRentDto updateRentDto = new UpdateRentDto(LocalDate.of(2099, 1, 1), null);
        when(rentService.updateRent(rentDto.id(), updateRentDto)).thenReturn(rentDto);
        //when&then
        mockMvc.perform(patch("/rents/" + rentDto.id())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updateRentDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(rentDto.id()))
                .andExpect(jsonPath("$.readerId").value(rentDto.readerId()))
                .andExpect(jsonPath("$.bookCopyId").value(rentDto.bookCopyId()))
                .andExpect(jsonPath("$.rentedOn").value(String.valueOf(rentDto.rentedOn())));
    };

    @Test
    public void getBookCopy() throws Exception {
        //given
        Long id = 1L;
        BookCopyDto bookCopyDto = new BookCopyDto(1L, 1L, BookCopyStatus.IN_CIRCULATION);
        when(rentService.getBookCopy(id)).thenReturn(bookCopyDto);
        //when&then
        mockMvc.perform(get("/rents/" + id + "/bookCopy"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(bookCopyDto.id()))
                .andExpect(jsonPath("$.bookId").value(bookCopyDto.bookId()))
                .andExpect(jsonPath("$.status").value(String.valueOf(bookCopyDto.status())));
    };

    @Test
    public void getReader() throws Exception {
        Long id = 1L;
        ReaderDto readerDto = new ReaderDto(1L, "John", "Doe", LocalDate.now());
        when(rentService.getReader(id)).thenReturn(readerDto);
        //when&then
        mockMvc.perform(get("/rents/" + id + "/reader"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(readerDto.id()))
                .andExpect(jsonPath("$.name").value(readerDto.name()))
                .andExpect(jsonPath("$.surname").value(readerDto.surname()))
                .andExpect(jsonPath("$.joinedOn").value(String.valueOf(readerDto.joinedOn())));
    };
}
