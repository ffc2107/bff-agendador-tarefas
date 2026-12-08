package com.fabio.bffagendadortarefas.controller;

import com.fabio.bffagendadortarefas.business.EmailService;
import com.fabio.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/email")
public class EmailController {

    private final EmailService emailService;

    @PostMapping
    public ResponseEntity<Void> enviarEmail(@RequestBody TarefasDTOResponse tarefasDTO) {
        emailService.enviarEmail(tarefasDTO);
        return ResponseEntity.ok().build();
    }

}
