package com.alura.literalura.dto;

import java.util.List;

public record GutendexBook(
        String title,
        List<GutendexAuthor> authors,
        List<String> languages,
        int download_count
) {}
