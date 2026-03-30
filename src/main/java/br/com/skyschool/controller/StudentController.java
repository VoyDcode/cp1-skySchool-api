package br.com.skyschool.controller;

import br.com.skyschool.model.Student;
import br.com.skyschool.repository.StudentRepository;
import br.com.skyschool.client.ViaCepClient;
import br.com.skyschool.dto.AddressDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*") // Permite acesso do front-end Angular
public class StudentController {

    @Autowired
    private StudentRepository repository;

    @Autowired
    private ViaCepClient viaCepClient; // Demonstrates the HTTP Exchange feature

    @GetMapping
    public List<Student> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Student create(@RequestBody Student student) {
        return repository.save(student);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student studentDetails) {
        return repository.findById(id).map(student -> {
            student.setName(studentDetails.getName());
            student.setEmail(studentDetails.getEmail());
            student.setCourse(studentDetails.getCourse());
            student.setStars(studentDetails.getStars());
            return ResponseEntity.ok(repository.save(student));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if(repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // Endpoint explícito para demonstrar o consumo de API externa utilizando HttpExchange
    @GetMapping("/cep/{cep}")
    public AddressDto addressByCep(@PathVariable String cep) {
        return viaCepClient.getAddress(cep);
    }
}
