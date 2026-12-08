package com.fabio.bffagendadortarefas.business;


import com.fabio.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.fabio.bffagendadortarefas.infrastructure.client.EmailClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final EmailClient emailClient;

    public void enviarEmail(TarefasDTOResponse tarefasDTO) {
        emailClient.enviarEmail(tarefasDTO);
    }

}
