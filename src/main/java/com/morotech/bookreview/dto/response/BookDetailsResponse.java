package com.morotech.bookreview.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookDetailsResponse {

    private Long id;

    private String title;

    private List<AuthorResponse> authors;

    private List<String> languages;

    private Integer downloadCount;

    private Double averageRating;

    private List<ReviewResponse> reviews;
}
