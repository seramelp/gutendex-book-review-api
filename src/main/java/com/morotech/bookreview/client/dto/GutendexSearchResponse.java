package com.morotech.bookreview.client.dto;

import java.util.List;

public record GutendexSearchResponse(
        Integer count,
        String next,
        String previous,
        List<GutendexBookResponse> results
) {
}
