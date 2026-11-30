package com.example.demors.web;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demors.service.IStudentService;

@RestController
@RequestMapping("/service")
public class ServiceController {

    private final IStudentService service;

    public ServiceController(IStudentService service) {
        this.service = service;
    }

    // GET /service/students/total  -> nb students * 4000
    @GetMapping("/students/total")
    public Map<String, Object> totalStudents() {
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("nbStudents", service.countStudents());
        r.put("pricePerStudent", IStudentService.PRICE_PER_STUDENT);
        r.put("total", service.calculTotalStudents());
        return r;
    }

    // GET /service/courses/1/total -> students of course 1 * 4000
    @GetMapping("/courses/{id}/total")
    public Map<String, Object> totalCourse(@PathVariable int id) {
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("idCourse", id);
        r.put("total", service.calculTotalCourse(id));
        return r;
    }

    // GET /service/tva?amount=4000 -> TVA 10 % and TTC
    @GetMapping("/tva")
    public Map<String, Object> tva(@RequestParam double amount) {
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("amountHT", amount);
        r.put("tvaRate", "10%");
        r.put("tva", service.calculTva(amount));
        r.put("amountTTC", service.calculTtc(amount));
        return r;
    }

    // GET /service/summary -> total of all students + TVA + TTC
    @GetMapping("/summary")
    public Map<String, Object> summary() {
        return service.summary();
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> notFound(IllegalArgumentException e) {
        return ResponseEntity.status(404).body(Map.of("error", e.getMessage()));
    }
}
