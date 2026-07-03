package com.morotech.bookreview.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TopRatedBookResponse {

    private Long bookId;

    private Double averageRating;

    private Long reviewCount;
}
