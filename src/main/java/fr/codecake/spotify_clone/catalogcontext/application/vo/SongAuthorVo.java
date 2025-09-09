package fr.codecake.spotify_clone.catalogcontext.application.vo;

import jakarta.validation.constraints.NotBlank;

public record SongAuthorVo(@NotBlank String value) {
}
