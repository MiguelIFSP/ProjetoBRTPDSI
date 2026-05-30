/*
package testes;

import Controller.SementeController;
import model.Semente;
import java.time.LocalDate;
import java.util.List;

public class TesteSementes {

    public static void main(String[] args) {
        SementeController controller = new SementeController();

        try {
            System.out.println("=====================================");
            System.out.println("      INICIANDO TESTE SEMENTES       ");
            System.out.println("=====================================\n");

            // 1. Teste de Cadastro (Agora com Data, Origem, Viabilidade e Foto nula)
            System.out.println("1. Testando cadastro de semente...");
            controller.cadastrarSemente(
                "Semente Teste Alpha", 
                "Cattleya walkeriana", 
                150, 
                LocalDate.now(), 
                "Fornecedor Orquidário Teste", 
                "Alta", 
                null // Passando null para a foto no teste de console
            );
            System.out.println("-> Semente cadastrada com sucesso!");

            // 2. Teste de Listagem
            System.out.println("\n2. Testando listagem do estoque...");
            List<Semente> lista = controller.listarSementes();
            Semente ultimaSemente = null;
            
            for (Semente s : lista) {
                System.out.println("ID: " + s.getId() + 
                                   " | Nome: " + s.getNome() + 
                                   " | Qtd: " + s.getQuantidade() + 
                                   " | Viab: " + s.getViabilidade());
                ultimaSemente = s; // Salva a última para o próximo teste
            }

            // 3. Teste de Busca por Nome
            System.out.println("\n3. Testando filtro de pesquisa (Nome/Espécie)...");
            List<Semente> filtro = controller.buscarPorNome("Alpha");
            System.out.println("-> Encontrados " + filtro.size() + " resultado(s) para 'Alpha'.");

            // 4. Teste de Atualização (Editar)
            if (ultimaSemente != null) {
                System.out.println("\n4. Testando edição de semente (ID: " + ultimaSemente.getId() + ")...");
                controller.atualizarSemente(
                    ultimaSemente.getId(), 
                    "Semente Teste Alpha (Editada)", 
                    "Cattleya walkeriana var. alba", 
                    200, 
                    ultimaSemente.getDataColeta(), 
                    "Laboratório Interno", 
                    "Média"
                );
                System.out.println("-> Semente editada com sucesso!");
            }

            System.out.println("\n*** TODOS OS TESTES DE SEMENTE FORAM CONCLUÍDOS SEM ERROS ***");

        } catch (Exception e) {
            System.err.println("ERRO DURANTE O TESTE: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
*/