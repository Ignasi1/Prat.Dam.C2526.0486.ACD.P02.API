package prat.dam.c2526._6.acd.p02.api.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import prat.dam.c2526._6.acd.p02.api.model.domain.VisitaMedica;
import prat.dam.c2526._6.acd.p02.api.model.service.IVisitaMedicaService;

@RestController
@RequestMapping("/visites-mediques")
public class VisitaMedicaController {

    @Autowired
    IVisitaMedicaService iVisitaMedicaService;

    @PostMapping("/add")
    public ResponseEntity<VisitaMedica> afegir(@RequestBody VisitaMedica visitaMedica) {
        VisitaMedica novaVisita = iVisitaMedicaService.afegir(visitaMedica);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaVisita);
    }

    @PutMapping("/upd")
    public ResponseEntity<VisitaMedica> modificar(@RequestBody VisitaMedica visitaMedica) {
        VisitaMedica visitaActualitzada = iVisitaMedicaService.modificar(visitaMedica);
        if (visitaActualitzada == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(visitaActualitzada);
    }

    @DeleteMapping("/del/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        VisitaMedica visitaMedica = iVisitaMedicaService.buscarPerId(id);
        if (visitaMedica == null) {
            return ResponseEntity.notFound().build();
        }
        iVisitaMedicaService.eliminarPerId(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<VisitaMedica> getById(@PathVariable int id) {
        VisitaMedica visitaMedica = iVisitaMedicaService.buscarPerId(id);
        if (visitaMedica == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(visitaMedica);
    }

    @GetMapping("/get")
    public ResponseEntity<List<VisitaMedica>> getAll() {
        List<VisitaMedica> visitesMediques = iVisitaMedicaService.totes();
        if (visitesMediques.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(visitesMediques);
    }
}
