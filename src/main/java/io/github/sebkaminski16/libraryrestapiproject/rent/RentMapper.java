package io.github.sebkaminski16.libraryrestapiproject.rent;

import io.github.sebkaminski16.libraryrestapiproject.book.BookRepository;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopy;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyDto;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyRepository;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyStatus;
import io.github.sebkaminski16.libraryrestapiproject.reader.Reader;
import io.github.sebkaminski16.libraryrestapiproject.reader.ReaderRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class RentMapper {

    //needed to create a rent
    @Autowired
    private ReaderRepository readerRepository;

    //needed to create a rent
    @Autowired
    private BookCopyRepository bookCopyRepository;

    public RentDto mapRentToRentDto(Rent rent) {
        return new RentDto(
                rent.getId(),
                rent.getBookCopy().getId(),
                rent.getReader().getId(),
                rent.getRentedOn(),
                rent.getReturnedOn());
    };

    public List<RentDto> mapRentListToRentDtoList(List<Rent> rents) {
        List<RentDto> rentDtos = new ArrayList<>();
        for(Rent rent : rents) {
            rentDtos.add(mapRentToRentDto(rent));
        }
        return rentDtos;
    };

    public Rent mapCreateRentDtoToRent(CreateRentDto createRentDto) {
        Optional<Reader> reader = readerRepository.findById(createRentDto.readerId());
        if(reader.isEmpty()) throw new EntityNotFoundException();
        Optional<BookCopy> bookCopy = bookCopyRepository.findById(createRentDto.bookCopyId());
        if(bookCopy.isEmpty()) throw new EntityNotFoundException();
        Rent rent = new Rent();
        rent.setReader(reader.get());
        rent.setBookCopy(bookCopy.get());
        rent.setRentedOn(LocalDate.now());
        return rent;
    };

    public Rent mapUpdateRentDtoToRent(UpdateRentDto updateRentDto, Rent rent) {
        if(rent.getReturnedOn() != null) throw new IllegalArgumentException();
        BookCopyStatus bookCopyStatus = updateRentDto.bookCopyStatus();
        if(rent.getRentedOn().isAfter(updateRentDto.returnedOn())) throw new IllegalArgumentException();
        if(bookCopyStatus != null && bookCopyStatus != BookCopyStatus.IN_CIRCULATION) {
            BookCopy bookCopy = rent.getBookCopy();
            bookCopy.setStatus(bookCopyStatus);
            bookCopyRepository.save(bookCopy);
        };
        rent.setReturnedOn(updateRentDto.returnedOn());
        return rent;
    };
}


