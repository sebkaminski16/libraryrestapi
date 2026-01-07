package io.github.sebkaminski16.libraryrestapiproject.reader;

import io.github.sebkaminski16.libraryrestapiproject.rent.RentDto;
import io.github.sebkaminski16.libraryrestapiproject.rent.RentMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ReaderService {

    @Autowired
    private ReaderRepository readerRepository;

    @Autowired
    private ReaderMapper readerMapper;

    @Autowired
    private RentMapper rentMapper;

    public List<ReaderDto> getAllReaders() {
        return readerMapper.mapReaderListToReaderDtoList(readerRepository.findAll());
    }

    public ReaderDto addReader(CreateReaderDto createReaderDto) {
        return readerMapper.mapReaderToReaderDto(
                readerRepository.save(
                        readerMapper.mapCreateReaderDtoToReader(createReaderDto)
                ));
    };

    private Reader retrieveReaderFromDatabase(Long readerId) {
        Optional<Reader> reader = readerRepository.findById(readerId);
        if(reader.isEmpty()) throw new EntityNotFoundException();
        return reader.get();
    };

    public ReaderDto getReader(Long readerId) {
        return readerMapper.mapReaderToReaderDto(
                retrieveReaderFromDatabase(readerId)
        );
    };

    public List<RentDto> getReaderRents(Long readerId) {
          return rentMapper.mapRentListToRentDtoList(
                  retrieveReaderFromDatabase(readerId).getRents()
          );
    };
}
