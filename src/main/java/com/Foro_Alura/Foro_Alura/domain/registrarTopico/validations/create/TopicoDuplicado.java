package com.Foro_Alura.Foro_Alura.domain.registrarTopico.validations.create;


import com.Foro_Alura.Foro_Alura.domain.registrarTopico.dto.CrearTopicoDTO;
import com.Foro_Alura.Foro_Alura.domain.registrarTopico.repository.TopicoRepository;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TopicoDuplicado implements ValidarTopicoCreado {

    @Autowired
    private TopicoRepository topicoRepository;

    @Override
    public void validate(CrearTopicoDTO data) {
        var topicoDuplicado = topicoRepository.existsByTituloAndMensaje(data.titulo(), data.mensaje());
        if (topicoDuplicado) {
            throw new ValidationException("Este topico existe. Puedes revisar /topicos/"+topicoRepository.findByTitulo(data.titulo()).getId());
        }
    }

}
