package vn.longpt.upload_service.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import vn.longpt.upload_service.dto.response.CheckNameSpellResponse;
import vn.longpt.upload_service.repository.MangaRepository;

import vn.longpt.upload_service.utils.NameNormalizer;


@Service
public class MangaNameSpellService {

	private static final int SUGGESTION_LIMIT = 10;

	private final MangaRepository mangaRepository;

	public MangaNameSpellService(MangaRepository mangaRepository) {
		this.mangaRepository = mangaRepository;
	}

	@Transactional(readOnly = true)
	public CheckNameSpellResponse checkNameSpell(String mangaName) {
		String normalized = NameNormalizer.normalizeForSearch(mangaName);
		if (normalized.isBlank()) {
			return new CheckNameSpellResponse(false, null, List.of());
		}

		var exists = mangaRepository.existsExactNameNormalized(normalized);
		if (exists) {
			return new CheckNameSpellResponse(true, "Đã có truyện tồn tại", List.of());
		}

		// var suggestions = mangaRepository.findNameSuggestionsByPrefixNormalized(normalized, SUGGESTION_LIMIT);
		return new CheckNameSpellResponse(false, null, List.of());
	}
}
