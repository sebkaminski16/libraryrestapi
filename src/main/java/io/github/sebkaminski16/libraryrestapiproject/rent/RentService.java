package io.github.sebkaminski16.libraryrestapiproject.rent;

import io.github.sebkaminski16.libraryrestapiproject.book.BookRepository;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyDto;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyMapper;
import io.github.sebkaminski16.libraryrestapiproject.reader.ReaderDto;
import io.github.sebkaminski16.libraryrestapiproject.reader.ReaderMapper;
import io.github.sebkaminski16.libraryrestapiproject.reader.ReaderRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RentService {

    @Autowired
    private RentRepository rentRepository;

    @Autowired
    private RentMapper rentMapper;

    @Autowired
    private ReaderMapper readerMapper;

    @Autowired
    private BookCopyMapper bookCopyMapper;

    public List<RentDto> getAllRents() {
        return rentMapper.mapRentListToRentDtoList(rentRepository.findAll());
    };

    public RentDto addRent(CreateRentDto createRentDto) {
        return rentMapper.mapRentToRentDto(rentRepository.save(
                rentMapper.mapCreateRentDtoToRent(createRentDto))
        );
    };

    private Rent retrieveRentFromDb(Long id) {
        Optional<Rent> rent = rentRepository.findById(id);
        if(rent.isEmpty()) throw new EntityNotFoundException();
        return rent.get();
    };

    public RentDto getRent(Long id) {
        return rentMapper.mapRentToRentDto(retrieveRentFromDb(id));
    };

    public RentDto updateRent(Long id, UpdateRentDto updateRentDto) {
        return rentMapper.mapRentToRentDto(rentRepository.save(
                rentMapper.mapUpdateRentDtoToRent(
                        updateRentDto, retrieveRentFromDb(id))));
    };

    public BookCopyDto getBookCopy(Long id) {
        return bookCopyMapper.mapBookCopyToBookCopyDto(retrieveRentFromDb(id).getBookCopy());
    };

    public ReaderDto getReader(Long id) {
        return readerMapper.mapReaderToReaderDto(retrieveRentFromDb(id).getReader());
    };
}
