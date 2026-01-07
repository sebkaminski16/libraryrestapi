package io.github.sebkaminski16.libraryrestapiproject.reader;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class ReaderMapper {

    public ReaderDto mapReaderToReaderDto(Reader reader) {
        if(reader == null) throw new IllegalArgumentException();
        return new ReaderDto(reader.getId(), reader.getName(), reader.getSurname(), reader.getJoinedOn());
    };

    public List<ReaderDto> mapReaderListToReaderDtoList(List<Reader> readers) {
        if(readers == null) throw new IllegalArgumentException();
        List<ReaderDto> readerDtos = new ArrayList<>();
        for(Reader reader : readers) {
            readerDtos.add(mapReaderToReaderDto(reader));
        }
        return readerDtos;
    };

    public Reader mapCreateReaderDtoToReader(CreateReaderDto createReaderDto) {
        Reader reader = new Reader();
        reader.setName(createReaderDto.name());
        reader.setSurname(createReaderDto.surname());
        reader.setJoinedOn(LocalDate.now());
        return reader;
    };
}
