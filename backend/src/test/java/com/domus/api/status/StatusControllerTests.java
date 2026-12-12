package com.domus.api.status;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.domus.api.config.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(StatusController.class)
@Import(SecurityConfig.class)
class StatusControllerTests {

	@Autowired
	private MockMvc mvc;

	@Test
	void statusEhPublico() throws Exception {
		mvc.perform(get("/api/status"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.status").value("no ar"));
	}

	@Test
	void demaisRotasExigemAutenticacao() throws Exception {
		mvc.perform(get("/api/qualquer"))
				.andExpect(status().isUnauthorized());
	}

}
