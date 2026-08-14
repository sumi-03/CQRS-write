package com.example.cqrs_write;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final KafkaProducer kafkaProducer;

    @Transactional
    public void saveBook(BookDTO bookDTO) {
        Date publishedDate = parsePublishedDate(
                bookDTO.getPublished_date()
        );

        Book book = Book.builder()
                .title(bookDTO.getTitle())
                .author(bookDTO.getAuthor())
                .category(bookDTO.getCategory())
                .pages(bookDTO.getPages())
                .price(bookDTO.getPrice())
                .published_date(publishedDate)
                .description(bookDTO.getDescription())
                .build();

        // 먼저 MySQL에 저장
        Book savedBook = bookRepository.saveAndFlush(book);

        // MySQL에서 생성된 bid를 DTO에 넣음
        bookDTO.setBid(savedBook.getBid());

        // bid가 포함된 책 정보를 Kafka로 전송
        kafkaProducer.sendMessage(bookDTO);
    }

    private Date parsePublishedDate(String publishedDate) {
        if (publishedDate == null || publishedDate.isBlank()) {
            throw new IllegalArgumentException(
                    "published_date는 필수입니다."
            );
        }

        SimpleDateFormat formatter = new SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.ENGLISH
        );

        // 2026-99-99 같은 잘못된 날짜를 허용하지 않음
        formatter.setLenient(false);

        try {
            return formatter.parse(publishedDate);
        } catch (ParseException e) {
            throw new IllegalArgumentException(
                    "published_date는 yyyy-MM-dd 형식이어야 합니다.",
                    e
            );
        }
    }
}
