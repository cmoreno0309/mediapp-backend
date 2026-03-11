package com.mitocode.controller;

import com.mitocode.dto.PatientDTO;
import com.mitocode.model.Patient;
import com.mitocode.service.IPatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/patients")
@RequiredArgsConstructor
//@CrossOrigin(origins = "*")
public class PatientController {

    //@Autowired
    private final IPatientService service;

    @Qualifier("defaultMapper")
    private final ModelMapper modelMapper;

    @GetMapping
    public ResponseEntity<List<PatientDTO>> findAll() throws Exception {
        //List<PatientDTO> list = service.findAll().stream().map(e -> new PatientDTO(e.getIdPatient(), e.getFirstName(), e.getLastName(), e.getDni(), e.getAddress(), e.getPhone(), e.getEmail())).toList();
        //List<PatientDTO> list = service.findAll().stream().map(e -> modelMapper.map(e, PatientDTO.class)).toList();
        List<PatientDTO> list = service.findAll().stream().map(this::convertToDto).toList();

        return ResponseEntity.ok(list);
    }

    /*
    public ResponseEntity<GenericResponse<List<Patient>>> findAll() throws Exception {
        List<Patient> list = service.findAll();

        return ResponseEntity.ok(new GenericResponse<List<Patient>>(200, list));
    }
     */

    @GetMapping("/{id}")
    public ResponseEntity<PatientDTO> findById(@PathVariable Integer id) throws Exception {
        Patient obj = service.findById(id);

        return ResponseEntity.ok(convertToDto(obj));
    }

    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody PatientDTO dto) throws Exception {
        Patient obj = service.save(convertToEntity(dto));

        //localhost:8080/v1/patients/2
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getIdPatient()).toUri();

        return ResponseEntity.created(location).build();
        //return new ResponseEntity<>(obj, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientDTO> update(@PathVariable Integer id, @Valid @RequestBody PatientDTO dto) throws Exception {
        Patient obj = service.update(id, convertToEntity(dto));

        //return new ResponseEntity<>(obj, HttpStatus.OK);
        return ResponseEntity.ok(convertToDto(obj));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        //return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/pageable")
    public ResponseEntity<Page<Patient>> listPage(Pageable pageable) throws Exception {
        Page<Patient> page = service.listPage(pageable);

        return ResponseEntity.ok(page);
    }

    private Patient convertToEntity(PatientDTO dto){
        return modelMapper.map(dto, Patient.class);
    }

    private PatientDTO convertToDto(Patient obj){
        return modelMapper.map(obj, PatientDTO.class);
    }

    /*public PatientController(IPatientService service) {
        this.service = service;
    }*/

    /*@GetMapping
    public Patient getById() {
        //service = new PatientService();
        return service.validAndGet(1, "mitocode");
    }*/

}
