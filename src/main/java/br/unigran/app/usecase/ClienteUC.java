package br.unigran.app.usecase;

import br.unigran.domain.dto.ClienteDTO;
import br.unigran.domain.entity.Cliente;
import br.unigran.domain.repository.ClienteRepository;

public class ClienteUC {
    ClienteRepository clienteRepository;
    
    public ClienteUC(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }
    
    public void salvarCliente(ClienteDTO clienteDTO) throws Exception {
        if(clienteDTO.getNome() == null || clienteDTO.getNome().isEmpty())
            throw new Exception("Nome Vazio !");
        
        Cliente cliente = new Cliente();
        cliente.setNome(clienteDTO.getNome());
        cliente.setCpf(clienteDTO.getCpf());
        cliente.setTelefone(clienteDTO.getTelefone());
        clienteRepository.salvar(cliente);
    }
    
    public ClienteDTO buscarPorId(Integer id) {
        Cliente cliente = clienteRepository.buscarPorId(id);
        if (cliente == null) {
            return null;
        }
        return new ClienteDTO(cliente.getId(), cliente.getNome(), cliente.getCpf(), cliente.getTelefone());
    }
    
    public void atualizarCliente(ClienteDTO clienteDTO) throws Exception {
        if(clienteDTO.getNome() == null || clienteDTO.getNome().isEmpty())
            throw new Exception("Nome Vazio !");
        
        Cliente cliente = clienteRepository.buscarPorId(clienteDTO.getId());
        if (cliente == null) {
            throw new Exception("Cliente não encontrado");
        }
        cliente.setNome(clienteDTO.getNome());
        cliente.setCpf(clienteDTO.getCpf());
        cliente.setTelefone(clienteDTO.getTelefone());
        clienteRepository.atualizar(cliente);
    }
    
    public void removerCliente(Integer id) throws Exception {
        Cliente cliente = clienteRepository.buscarPorId(id);
        if (cliente == null) {
            throw new Exception("Cliente não encontrado");
        }
        clienteRepository.remover(cliente);
    }
}
