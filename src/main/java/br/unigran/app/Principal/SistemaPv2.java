package br.unigran.app.Principal;

import br.unigran.app.usecase.ClienteUC;
import br.unigran.domain.repository.ClienteRepository;
import br.unigran.infra.persistence.JPAUtil;
import br.unigran.ui.TelaCliente;

/**
 * Classe Principal - Ponto de entrada do sistema.
 * Responsável por orquestrar a inicialização e conexão das camadas.
 */
public class SistemaPv2 {

    public static void main(String[] args) {
        // 1. Inicializa o EntityManagerFactory (Persistência)
        JPAUtil.getJPAUtil();
        
        // 2. Injeção de Dependência Manual (Wiring)
        
        // Instanciamos a implementação concreta do repositório (Camada de Infra)
        // Note que a variável é do tipo da Interface (Domínio)
        ClienteRepository repo = new br.unigran.infra.repository.ClienteRepository();
        
        // Instanciamos o Caso de Uso passando o repositório (Camada de Aplicação)
        ClienteUC clienteUC = new ClienteUC(repo);
        
        // 3. Inicializa a UI passando o Caso de Uso (Camada de UI)
        java.awt.EventQueue.invokeLater(() -> {
            new TelaCliente(clienteUC).setVisible(true);
        });
    }
}
