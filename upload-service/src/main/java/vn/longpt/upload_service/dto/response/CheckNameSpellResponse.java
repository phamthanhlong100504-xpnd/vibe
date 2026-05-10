package vn.longpt.upload_service.dto.response;

import java.util.List;

public record CheckNameSpellResponse(
		boolean exists,
		String message,
		List<String> suggestions) {
}
