package com.morotech.bookreview.client.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record GutendexBookResponse(
        Long id,
        String title,
        List<GutendexAuthorResponse> authors,
        List<String> languages,

        @JsonProperty("download_count")
        Integer downloadCount
) {
}
