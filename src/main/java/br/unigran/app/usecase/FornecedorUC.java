package br.unigran.app.usecase;

import br.unigran.domain.dto.FornecedorDTO;
import br.unigran.domain.entity.Fornecedor;
import br.unigran.domain.repository.FornecedorRepository;

public class FornecedorUC {
    FornecedorRepository fornecedorRepository;
    
    public FornecedorUC(FornecedorRepository fornecedorRepository) {
        this.fornecedorRepository = fornecedorRepository;
    }
    
    public void salvarFornecedor(FornecedorDTO fornecedorDTO) throws Exception {
        if(fornecedorDTO.getNome() == null || fornecedorDTO.getNome().isEmpty())
            throw new Exception("Nome Vazio !");
        
        Fornecedor fornecedor = new Fornecedor();
        fornecedor.setNome(fornecedorDTO.getNome());
        fornecedor.setCnpj(fornecedorDTO.getCnpj());
        fornecedor.setTelefone(fornecedorDTO.getTelefone());
        fornecedorRepository.salvar(fornecedor);
    }
    
    public FornecedorDTO buscarPorId(Integer id) {
        Fornecedor fornecedor = fornecedorRepository.buscarPorId(id);
        if (fornecedor == null) {
            return null;
        }
        return new FornecedorDTO(fornecedor.getId(), fornecedor.getNome(), fornecedor.getCnpj(), fornecedor.getTelefone());
    }
    
    public void atualizarFornecedor(FornecedorDTO fornecedorDTO) throws Exception {
        if(fornecedorDTO.getNome() == null || fornecedorDTO.getNome().isEmpty())
            throw new Exception("Nome Vazio !");
        
        Fornecedor fornecedor = fornecedorRepository.buscarPorId(fornecedorDTO.getId());
        if (fornecedor == null) {
            throw new Exception("Fornecedor não encontrado");
        }
        fornecedor.setNome(fornecedorDTO.getNome());
        fornecedor.setCnpj(fornecedorDTO.getCnpj());
        fornecedor.setTelefone(fornecedorDTO.getTelefone());
        fornecedorRepository.atualizar(fornecedor);
    }
    
    public void removerFornecedor(Integer id) throws Exception {
        Fornecedor fornecedor = fornecedorRepository.buscarPorId(id);
        if (fornecedor == null) {
            throw new Exception("Fornecedor não encontrado");
        }
        fornecedorRepository.remover(fornecedor);
    }
}
