package testes;

import Controller.CultivoController;
import Controller.SementeController;
import model.Cultivo;
import model.FaseCultivo;
import model.Semente;
import java.time.LocalDate;
import java.util.List;

public class TesteCultivo {

    public static void main(String[] args) {
        SementeController sementeController = new SementeController();
        CultivoController cultivoController = new CultivoController();

        try {
            System.out.println("=====================================");
            System.out.println("       INICIANDO TESTE CULTIVO       ");
            System.out.println("=====================================\n");

            // 1. Preparar o ambiente: Cadastrar uma semente para podermos usar no cultivo
            System.out.println("1. Preparando ambiente (Criando semente matriz)...");
            sementeController.cadastrarSemente("Semente Base Cultivo", "Phalaenopsis hibrida", 500, LocalDate.now(), "Estufa", "Alta", null);
            
            // Pega a semente que acabou de ser criada
            List<Semente> sementes = sementeController.listarSementes();
            Semente sementeMatriz = sementes.get(sementes.size() - 1);
            System.out.println("-> Semente ID " + sementeMatriz.getId() + " criada com " + sementeMatriz.getQuantidade() + " unidades no estoque.");

            // 2. Teste: Iniciar Cultivo
            System.out.println("\n2. Testando iniciar cultivo (Dar baixa de 100 sementes)...");
            cultivoController.iniciarCultivo(
                sementeMatriz.getId(), 
                100, // Vai consumir 100 sementes
                10,  // Vai ocupar 10 frascos
                LocalDate.now(), 
                "Cultivo teste inicial em meio nutritivo MS"
            );
            System.out.println("-> Cultivo iniciado! Fase padrão: SEMEADURA");

            // Verifica se o estoque realmente baixou
            Semente sementeAtualizada = sementeController.buscarPorNome("Semente Base Cultivo").get(0);
            System.out.println("-> Verificação de estoque: de 500 para " + sementeAtualizada.getQuantidade());

            // 3. Teste: Listar Cultivos
            System.out.println("\n3. Testando listagem de lotes de cultivo...");
            List<Cultivo> cultivos = cultivoController.listarCultivos();
            Cultivo ultimoCultivo = cultivos.get(cultivos.size() - 1);
            
            for (Cultivo c : cultivos) {
                System.out.println("Lote ID: " + c.getId() + " | Semente: " + c.getSemente().getNome() + 
                                   " | Fase: " + c.getFaseAtual() + " | Frascos: " + c.getQtdFrascos());
            }

            // 4. Teste: Avançar Fase
            System.out.println("\n4. Testando avanço de fase (ID Lote: " + ultimoCultivo.getId() + ")...");
            cultivoController.avancaFase(ultimoCultivo.getId(), FaseCultivo.GERMINACAO, "Protocormos visíveis, germinação excelente.");
            System.out.println("-> Lote avançado para GERMINAÇÃO com sucesso!");

            // 5. Teste: Registrar Perda
            System.out.println("\n5. Testando registro de contaminação/perda...");
            cultivoController.registrarPerda(ultimoCultivo.getId(), "Contaminação por fungo branco (Aspergillus) em 2 frascos.");
            System.out.println("-> Lote marcado como PERDIDO com sucesso!");

            System.out.println("\n*** TODOS OS TESTES DE CULTIVO FORAM CONCLUÍDOS SEM ERROS ***");

        } catch (Exception e) {
            System.err.println("ERRO DURANTE O TESTE: " + e.getMessage());
            e.printStackTrace();
        }
    }
}