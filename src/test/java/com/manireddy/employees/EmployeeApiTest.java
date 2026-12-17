package com.manireddy.employees;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:employee-test;DB_CLOSE_DELAY=-1","spring.jpa.hibernate.ddl-auto=create-drop"})
@AutoConfigureMockMvc
class EmployeeApiTest {
    @Autowired MockMvc mvc;
    @Autowired EmployeeRepository repository;
    private static final String EMPLOYEE = """
      {"name":"Demo Employee","email":"demo@example.com","department":"Engineering","jobTitle":"Developer","hireDate":"2020-01-01","status":"ACTIVE"}
      """;
    @BeforeEach void clear(){repository.deleteAll();}
    @Test void crudAndSearch() throws Exception {
        mvc.perform(post("/api/employees").contentType(MediaType.APPLICATION_JSON).content(EMPLOYEE)).andExpect(status().isCreated()).andExpect(jsonPath("$.name").value("Demo Employee"));
        long id=repository.findAll().getFirst().getId();
        mvc.perform(get("/api/employees/"+id)).andExpect(status().isOk()).andExpect(jsonPath("$.department").value("Engineering"));
        mvc.perform(get("/api/employees").param("department","Engineering").param("search","demo")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1));
        mvc.perform(put("/api/employees/"+id).contentType(MediaType.APPLICATION_JSON).content(EMPLOYEE.replace("Developer","Senior Developer"))).andExpect(status().isOk()).andExpect(jsonPath("$.jobTitle").value("Senior Developer"));
        mvc.perform(delete("/api/employees/"+id)).andExpect(status().isNoContent());
        mvc.perform(get("/api/employees/"+id)).andExpect(status().isNotFound());
    }
    @Test void duplicateEmail() throws Exception {
        mvc.perform(post("/api/employees").contentType(MediaType.APPLICATION_JSON).content(EMPLOYEE)).andExpect(status().isCreated());
        mvc.perform(post("/api/employees").contentType(MediaType.APPLICATION_JSON).content(EMPLOYEE)).andExpect(status().isConflict());
    }
    @Test void invalidInput() throws Exception {
        mvc.perform(post("/api/employees").contentType(MediaType.APPLICATION_JSON).content(EMPLOYEE.replace("demo@example.com","invalid"))).andExpect(status().isBadRequest()).andExpect(jsonPath("$.fields.email").exists());
    }
}
