package io.github.sebkaminski16.libraryrestapiproject.reader;

import io.github.sebkaminski16.libraryrestapiproject.rent.RentDto;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.Mockito.*;
import java.time.LocalDate;
import java.util.List;

@WebMvcTest(ReaderController.class)
public class ReaderControllerTestSuite {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ReaderService readerService;

    @Autowired
    private ObjectMapper objectMapper;

    private ReaderDto generateReaderDto() {
        return new ReaderDto(1L, "John", "Doe", LocalDate.now());
    }

    @Test
    public void testGetAllReaders() throws Exception {
        //given
        ReaderDto readerDto = generateReaderDto();
        when(readerService.getAllReaders()).thenReturn(List.of(readerDto));
        //when&then
        mockMvc.perform(get("/readers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(readerDto.id()))
                .andExpect(jsonPath("$[0].name").value(readerDto.name()))
                .andExpect(jsonPath("$[0].surname").value(readerDto.surname()))
                .andExpect(jsonPath("$[0].joinedOn").value(readerDto.joinedOn().toString()));
    }

    @Test
    public void testAddReader() throws Exception {
        //given
        CreateReaderDto createReaderDto = new CreateReaderDto("John", "Doe");
        ReaderDto readerDto = generateReaderDto();
        when(readerService.addReader(createReaderDto)).thenReturn(readerDto);
        //when&then
        mockMvc.perform(post("/readers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createReaderDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(readerDto.id()))
                .andExpect(jsonPath("$.name").value(readerDto.name()))
                .andExpect(jsonPath("$.surname").value(readerDto.surname()))
                .andExpect(jsonPath("$.joinedOn").value(readerDto.joinedOn().toString()));
    };

    @Test
    public void testGetReader() throws Exception {
        //given
        ReaderDto readerDto = generateReaderDto();
        when(readerService.getReader(readerDto.id())).thenReturn(readerDto);
        //when&then
        mockMvc.perform(get("/readers/" + readerDto.id()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(readerDto.id()))
                .andExpect(jsonPath("$.name").value(readerDto.name()))
                .andExpect(jsonPath("$.surname").value(readerDto.surname()))
                .andExpect(jsonPath("$.joinedOn").value(readerDto.joinedOn().toString()));
    };

    @Test
    public void testGetReaderNotFoundStatus() throws Exception {
        //given
        Long id = 1L;
        when(readerService.getReader(id)).thenThrow(EntityNotFoundException.class);
        //when&then
        mockMvc.perform(get("/readers/" + id))
                .andExpect(status().isNotFound())
                .andExpect(content().string("404 NOT FOUND"));
    };

    @Test
    public void testGetReaderRents() throws Exception {
        //given
        RentDto rentDto = new RentDto(1L, 1L, 1L, LocalDate.now(), null);
        when(readerService.getReaderRents(rentDto.readerId())).thenReturn(List.of(rentDto));
        //when&then
        mockMvc.perform(get("/readers/" + rentDto.readerId() + "/rents"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(rentDto.id()))
                .andExpect(jsonPath("$[0].bookCopyId").value(rentDto.bookCopyId()))
                .andExpect(jsonPath("$[0].readerId").value(rentDto.readerId()))
                .andExpect(jsonPath("$[0].rentedOn").value(rentDto.rentedOn().toString()))
                .andExpect(jsonPath("$[0].returnedOn").value(rentDto.returnedOn()));
    };
}
