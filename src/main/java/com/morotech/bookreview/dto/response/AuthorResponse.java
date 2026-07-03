package com.morotech.bookreview.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthorResponse {

    private String name;

    private Integer birthYear;

    private Integer deathYear;
}
