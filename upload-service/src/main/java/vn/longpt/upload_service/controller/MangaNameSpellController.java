package vn.longpt.upload_service.controller;

import jakarta.validation.constraints.NotBlank;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import vn.longpt.upload_service.dto.response.CheckNameSpellResponse;
import vn.longpt.upload_service.service.MangaNameSpellService;

@Validated
@RestController
@RequestMapping("/upload-service/api")
public class MangaNameSpellController {

	private final MangaNameSpellService mangaNameSpellService;

	public MangaNameSpellController(MangaNameSpellService mangaNameSpellService) {
		this.mangaNameSpellService = mangaNameSpellService;
	}

	@GetMapping("/check-namespell")
	public CheckNameSpellResponse checkNameSpell(@RequestParam("manga_name") @NotBlank String mangaName) {
		return mangaNameSpellService.checkNameSpell(mangaName);
	}
}
