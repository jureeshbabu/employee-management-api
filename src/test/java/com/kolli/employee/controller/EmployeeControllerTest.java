package com.kolli.employee.controller;
import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest; import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class EmployeeControllerTest {
 @Autowired MockMvc mvc;
 @Test void createAndFetchAndList() throws Exception {
   String body="{\"name\":\"Ravi\",\"email\":\"ravi@example.com\",\"department\":\"Engineering\",\"designation\":\"Developer\",\"salary\":600000}";
   mvc.perform(post("/api/employees").contentType(MediaType.APPLICATION_JSON).content(body))
      .andExpect(status().isCreated()).andExpect(jsonPath("$.name").value("Ravi"));
   mvc.perform(get("/api/employees?page=0&size=5&sortBy=name")).andExpect(status().isOk())
      .andExpect(jsonPath("$.content[0].email").value("ravi@example.com"));
 }
 @Test void invalidEmailRejected() throws Exception {
   mvc.perform(post("/api/employees").contentType(MediaType.APPLICATION_JSON)
     .content("{\"name\":\"X\",\"email\":\"not-an-email\"}")).andExpect(status().isBadRequest());
 }
 @Test void missingReturns404() throws Exception { mvc.perform(get("/api/employees/9999")).andExpect(status().isNotFound()); }
}
