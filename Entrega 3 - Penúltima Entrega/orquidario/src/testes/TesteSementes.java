package testes;

import Controller.SementeController;
import model.Semente;
import java.time.LocalDate;
import java.util.List;

public class TesteSementes {

    public static void main(String[] args) {
        
        System.out.println("Iniciando conexão e testes do módulo de Sementes...");
        SementeController controller = new SementeController();
        
        // Variável para guardar o ID que o banco vai gerar, assim podemos testar a Edição e a Exclusão
        Integer idGerado = null;

        // ==========================================
        // 1: CADASTRAR SEMENTE
        // ==========================================
        System.out.println("\n--- TESTE 1: CADASTRAR ---");
        try {
            
            controller.cadastrarSemente(
                "Cattleya labiata", 
                "Cattleya", 
                150, 
                LocalDate.of(2024, 1, 15), 
                "Mata Atlântica", 
                "Alta"
            );
            System.out.println("SUCESSO: Semente cadastrada no banco de dados!");
        } catch (Exception e) {
            System.out.println("ERRO AO CADASTRAR: " + e.getMessage());
        }

        // ==========================================
        // 2: LISTAR SEMENTES 
        // ==========================================
        System.out.println("\n--- TESTE 2: LISTAR ---");
        try {
            List<Semente> lista = controller.listarSementes();
            System.out.println("SUCESSO: Foram encontradas " + lista.size() + " sementes no banco.");
            
            // Pega a última semente inserida para continuar os testes
            if (!lista.isEmpty()) {
                Semente sementeCriada = lista.get(lista.size() - 1);
                idGerado = sementeCriada.getId();
                System.out.println("Semente encontrada: " + sementeCriada.getNome() + " (ID: " + idGerado + ")");
            }
        } catch (Exception e) {
            System.out.println("ERRO AO LISTAR: " + e.getMessage());
        }

        // ==========================================
        // TESTE 3: ATUALIZAR SEMENTE
        // ==========================================
        System.out.println("\n--- TESTE 3: ATUALIZAR ---");
        if (idGerado != null) {
            try {
                
                controller.atualizarSemente(
                    idGerado, 
                    "Cattleya labiata", 
                    "Cattleya", 
                    100, 
                    LocalDate.of(2024, 1, 15), 
                    "Mata Atlântica", 
                    "Média"
                );
                System.out.println("SUCESSO: Semente atualizada! (Quantidade alterada para 100 e Viabilidade para Média)");
            } catch (Exception e) {
                System.out.println("ERRO AO ATUALIZAR: " + e.getMessage());
            }
        }

        // ==========================================
        // 4: EXCLUIR SEMENTE
        // ==========================================
        System.out.println("\n--- TESTE 4: EXCLUIR ---");
        if (idGerado != null) {
            try {
                controller.excluirSemente(idGerado);
                System.out.println("SUCESSO: Semente excluída com sucesso do banco de dados!");
            } catch (Exception e) {
                System.out.println("ERRO AO EXCLUIR: " + e.getMessage());
            }
        }

        System.out.println("\nFim dos testes!");
        System.exit(0);
    }
}