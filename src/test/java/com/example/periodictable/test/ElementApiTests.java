package com.example.periodictable.test;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.greaterThan;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ElementApiTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllElements_returnsListOfElements() throws Exception {
        mockMvc.perform(get("/elements"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(greaterThan(100)))
                .andExpect(jsonPath("$[0].name").value("Hydrogen"))
                .andExpect(jsonPath("$[0].atomicNumber").value(1));
}

    @Test
    void getElementDetails_returnsSulfur() throws Exception {
        mockMvc.perform(get("/elements/16"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Sulfur"))
                .andExpect(jsonPath("$.alternativeName").value("sulphur"));
    }

    @Test
    void getElementDetails_elementNotFound() throws Exception {
        mockMvc.perform(get("/elements/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Element not found with atomic number 999"));
    }

    @Test
    void getElementsByGroup_invalidGroup() throws Exception {
        mockMvc.perform(get("/elements/group/0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Invalid group number: 0"));
    }
}

