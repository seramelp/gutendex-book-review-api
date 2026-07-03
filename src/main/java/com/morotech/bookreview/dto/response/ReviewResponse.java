package com.morotech.bookreview.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponse {

    private Long id;

    private Long bookId;

    private Integer rating;

    private String reviewText;

    private LocalDateTime createdAt;
}
