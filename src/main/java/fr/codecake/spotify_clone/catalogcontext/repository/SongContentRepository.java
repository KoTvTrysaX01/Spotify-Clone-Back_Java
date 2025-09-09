package fr.codecake.spotify_clone.catalogcontext.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SongContentRepository extends JpaRepository<SongRepository, Long> {
}
