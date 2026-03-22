package prat.dam.c2526._6.acd.p02.api.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import prat.dam.c2526._6.acd.p02.api.model.domain.VisitaMedica;
import prat.dam.c2526._6.acd.p02.api.model.repository.VisitaMedicaRepository;

@Service
public class VisitaMedicaService implements IVisitaMedicaService {

    @Autowired
    VisitaMedicaRepository visitaMedicaRepository;

    @Override
    public VisitaMedica afegir(VisitaMedica visitaMedica) {
        return visitaMedicaRepository.save(visitaMedica);
    }

    @Override
    public VisitaMedica modificar(VisitaMedica visitaMedica) {
        if (visitaMedica.getIdVisita() == null || !visitaMedicaRepository.existsById(visitaMedica.getIdVisita())) {
            return null;
        }
        return visitaMedicaRepository.save(visitaMedica);
    }

    @Override
    public void eliminarPerId(Integer id) {
        if (id == null || !visitaMedicaRepository.existsById(id)) {
            return;
        }
        visitaMedicaRepository.deleteById(id);
    }

    @Override
    public VisitaMedica buscarPerId(Integer id) {
        return visitaMedicaRepository.findById(id).orElse(null);
    }

    @Override
    public List<VisitaMedica> totes() {
        return visitaMedicaRepository.findAll();
    }
}
