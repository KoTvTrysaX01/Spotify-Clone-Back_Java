package fr.codecake.spotify_clone.catalogcontext.application.dto;

import fr.codecake.spotify_clone.catalogcontext.application.vo.SongAuthorVo;
import fr.codecake.spotify_clone.catalogcontext.application.vo.SongTitleVO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record SaveSongDTO(@Valid SongTitleVO songTitleVO,
                          @Valid SongAuthorVo songAuthorVo,
                          @NotNull byte[] cover,
                          @NotNull String coverContentType,
                          @NotNull byte[] file,
                          @NotNull String fileContentType) {
}
