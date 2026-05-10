package vn.longpt.upload_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import vn.longpt.upload_service.entity.Manga;

public interface MangaRepository extends JpaRepository<Manga, Integer> {

	@Query(
			value = "select exists (" +
					" select 1" +
					" from manga m" +
					" where lower(unaccent(m.name)) = :normalized" +
					")",
			nativeQuery = true)
	boolean existsExactNameNormalized(@Param("normalized") String normalized);

	// @Query(
	// 		value = "select m.name" +
	// 				" from manga m" +
	// 				" where lower(unaccent(m.name)) like (:prefix || '%')" +
	// 				" order by m.id desc" +
	// 				" limit :limit",
	// 		nativeQuery = true)
	// List<String> findNameSuggestionsByPrefixNormalized(
	// 		@Param("prefix") String prefix,
	// 		@Param("limit") int limit);
}
