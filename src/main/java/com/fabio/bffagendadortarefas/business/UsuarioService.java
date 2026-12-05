package com.fabio.bffagendadortarefas.business;

import com.fabio.bffagendadortarefas.business.dto.in.EnderecoDTORequest;
import com.fabio.bffagendadortarefas.business.dto.in.LoginRequestDTO;
import com.fabio.bffagendadortarefas.business.dto.in.TelefoneDTORequest;
import com.fabio.bffagendadortarefas.business.dto.in.UsuarioDTORequest;
import com.fabio.bffagendadortarefas.business.dto.out.EnderecoDTOResponse;
import com.fabio.bffagendadortarefas.business.dto.out.TelefoneDTOResponse;
import com.fabio.bffagendadortarefas.business.dto.out.UsuarioDTOResponse;
import com.fabio.bffagendadortarefas.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    //injeção de dependências
    private final UsuarioClient client;

    public UsuarioDTOResponse salvarUsuario(UsuarioDTORequest usuarioDTO) {
       return client.salvarUsuario(usuarioDTO);
    }

    public String loginUsuario(LoginRequestDTO usuarioDTO) {
        return client.login(usuarioDTO);
    }

    public UsuarioDTOResponse buscarUsuarioPorEmail(String email, String token) {
        return client.buscaUsuarioPorEmail(email, token);
    }

    public void deleteUsuarioPorEmail(String email, String token) {
        client.deletaUsuarioPorEmail(email, token);
    }

    public UsuarioDTOResponse atualizarDadosUsuario(String token, UsuarioDTORequest usuarioDTO) {
        return client.atualizaDadosUsuario(usuarioDTO, token);
    }

    public EnderecoDTOResponse atualizaEndereco(Long idEndereco, EnderecoDTORequest enderecoDTO, String token) {
        return client.atualizaEndereco(enderecoDTO, idEndereco, token);
    }

    public TelefoneDTOResponse atualizaTelefone(Long idTelefone, TelefoneDTORequest telefoneDTO, String token) {
        return client.atualizaTelefone(telefoneDTO, idTelefone, token);
    }

    public EnderecoDTOResponse cadastraEndereco(String token, EnderecoDTORequest enderecoDTO) {
        return client.cadastraEndereco(enderecoDTO, token);
    }

    public TelefoneDTOResponse cadastraTelefone(String token, TelefoneDTORequest telefoneDTO) {
        return client.cadastraTelefone(telefoneDTO, token);
    }
}
