package com.morotech.bookreview.client;

import com.morotech.bookreview.client.dto.GutendexBookResponse;
import com.morotech.bookreview.client.dto.GutendexSearchResponse;
import com.morotech.bookreview.dto.response.BookSearchResultResponse;
import com.morotech.bookreview.dto.response.BookSummaryResponse;
import com.morotech.bookreview.exception.ExternalApiException;
import com.morotech.bookreview.exception.ResourceNotFoundException;
import com.morotech.bookreview.mapper.BookMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
@RequiredArgsConstructor
@Slf4j
public class GutendexApiClient {

    private final RestClient restClient;
    private final BookMapper bookMapper;

    @Value("${gutendex.api.base-url}")
    private String gutendexBaseUrl;

    /**
     * Searches books in Gutendex using a title/search term.
     *
     * The returned object is already mapped to our internal API response
     */
    @Cacheable(value = "bookSearchResults", key = "#title + '-' + #page")
    public BookSearchResultResponse searchBooks(String title, Integer page) {
        try {
            log.info("Calling Gutendex search API. title={}, page={}", title, page);

            GutendexSearchResponse response = restClient.get()
                    .uri(gutendexBaseUrl + "/books/?search={title}&page={page}", title, page)
                    .retrieve()
                    .body(GutendexSearchResponse.class);

            return bookMapper.toSearchResult(response);

        } catch (RestClientException ex) {
            log.error("Failed to call Gutendex search API", ex);
            throw new ExternalApiException("Gutendex API is currently unavailable");
        }
    }

    /**
     * Retrieves a single book from Gutendex by its Project Gutenberg id.
     *
     */
    @Cacheable(value = "bookDetails", key = "#bookId")
    public BookSummaryResponse getBookById(Long bookId) {
        try {
            log.info("Calling Gutendex book details API. bookId={}", bookId);

            GutendexBookResponse response = restClient.get()
                    .uri(gutendexBaseUrl + "/books/{id}/", bookId)
                    .retrieve()
                    .body(GutendexBookResponse.class);

            if (response == null) {
                throw new ResourceNotFoundException("Book with id " + bookId + " was not found");
            }

            return bookMapper.toBookSummary(response);

        } catch (RestClientException ex) {
            log.warn("Book was not found in Gutendex. bookId={}", bookId);
            throw new ResourceNotFoundException("Book with id " + bookId + " was not found");
        }
    }

    /**
     * Validate method of a book if exists in  Gutendex.
     *
     */
    public void validateBookExists(Long bookId) {
        getBookById(bookId);
    }
}
