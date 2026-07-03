package com.morotech.bookreview.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MonthlyRatingResponse {

    private String month;

    private Double averageRating;

    private Long reviewCount;
}
