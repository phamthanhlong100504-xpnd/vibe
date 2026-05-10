package vn.longpt.upload_service.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import vn.longpt.upload_service.repository.MangaRepository;

class MangaNameSpellServiceTest {

	@Test
	void checkNameSpell_whenExactMatchExists_returnsExistsMessage() {
		var repo = Mockito.mock(MangaRepository.class);
		when(repo.existsExactNameNormalized("tho san bong dem")).thenReturn(true);

		var svc = new MangaNameSpellService(repo);
		var res = svc.checkNameSpell("  Thợ   Săn  Bóng   Đêm ");

		assertThat(res.exists()).isTrue();
		assertThat(res.message()).isEqualTo("Đã có truyện tồn tại");
		assertThat(res.suggestions()).isEmpty();
	}

	@Test
	void checkNameSpell_whenNotExists_returnsSuggestions() {
		var repo = Mockito.mock(MangaRepository.class);
		when(repo.existsExactNameNormalized(anyString())).thenReturn(false);
		when(repo.findNameSuggestionsByPrefixNormalized("dai", 10)).thenReturn(List.of("Đại Chúa Tể", "Dai Chien Truong"));

		var svc = new MangaNameSpellService(repo);
		var res = svc.checkNameSpell("Dại");

		assertThat(res.exists()).isFalse();
		assertThat(res.message()).isNull();
		assertThat(res.suggestions()).containsExactly("Đại Chúa Tể", "Dai Chien Truong");
	}

	@Test
	void checkNameSpell_blankInput_returnsEmpty() {
		var repo = Mockito.mock(MangaRepository.class);
		when(repo.existsExactNameNormalized(anyString())).thenReturn(false);
		when(repo.findNameSuggestionsByPrefixNormalized(anyString(), anyInt())).thenReturn(List.of("X"));

		var svc = new MangaNameSpellService(repo);
		var res = svc.checkNameSpell("    ");

		assertThat(res.exists()).isFalse();
		assertThat(res.message()).isNull();
		assertThat(res.suggestions()).isEmpty();
	}
}
