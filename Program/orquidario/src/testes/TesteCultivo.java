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
        
        System.out.println("Iniciando testes do módulo de Cultivo/Laboratório...");
        
        SementeController sementeController = new SementeController();
        CultivoController cultivoController = new CultivoController();
        
        Integer idSementeGerada = null;

        // ==========================================
        // 1: PREPARAR O ESTOQUE (criar uma semente para o teste)
        // ==========================================
        System.out.println("\n--- TESTE 1: CRIANDO SEMENTE BASE ---");
        try {
            sementeController.cadastrarSemente(
                "Phalaenopsis amabilis", "Phalaenopsis", 
                500,
                LocalDate.now(), "Estufa Principal", "Alta"
            );
            
            // pega o ID da semente que acabou de ser criada
            List<Semente> lista = sementeController.listarSementes();
            Semente novaSemente = lista.get(lista.size() - 1);
            idSementeGerada = novaSemente.getId();
            
            System.out.println("SUCESSO: Semente criada com ID " + idSementeGerada + " | Estoque inicial: " + novaSemente.getQuantidade());
        } catch (Exception e) {
            System.out.println("ERRO NO TESTE 1: " + e.getMessage());
        }

        // ==========================================
        // 2: INICIAR CULTIVO E DESCONTAR ESTOQUE
        // ==========================================
        System.out.println("\n--- TESTE 2: INICIAR LOTE NO LABORATÓRIO ---");
        if (idSementeGerada != null) {
            try {
                // 100 sementes divididas em 5 frascos
                cultivoController.iniciarCultivo(
                    idSementeGerada, 
                    100, // Quantidade a descontar
                    5,   // Quantidade de frascos
                    LocalDate.now(), 
                    "Semeado em meio nutritivo MS."
                );
                System.out.println("SUCESSO: Lote de Cultivo iniciado e salvo no banco!");
                
                // conferir se o estoque caiu de 500 para 400
                List<Semente> listaAtualizada = sementeController.listarSementes();
                
                // CORREÇÃO AQUI: Criando uma cópia imutável para o Java aceitar dentro do filter
                final Integer idBusca = idSementeGerada;
                
                Semente sementeConferida = listaAtualizada.stream()
                        .filter(s -> s.getId().equals(idBusca))
                        .findFirst().orElse(null);
                        
                if (sementeConferida != null) {
                    System.out.println("MÁGICA ACONTECENDO! Novo estoque da semente: " + sementeConferida.getQuantidade());
                }
                
            } catch (Exception e) {
                System.out.println("ERRO NO TESTE 2: " + e.getMessage());
            }
        }

        // ==========================================
        // 3: AVANÇAR FASE DE CULTIVO
        // ==========================================
        System.out.println("\n--- TESTE 3: AVANÇAR FASE ---");
        try {
            List<Cultivo> cultivos = cultivoController.listarCultivos();
            if (!cultivos.isEmpty()) {
                Cultivo ultimoLote = cultivos.get(cultivos.size() - 1);
                System.out.println("Lote ID " + ultimoLote.getId() + " criado na fase: " + ultimoLote.getFaseAtual());
                
                
                cultivoController.avancaFase(ultimoLote.getId(), FaseCultivo.GERMINACAO, "Protocormos formados, sem contaminação.");
                System.out.println("SUCESSO: Fase atualizada para GERMINAÇÃO com nova observação!");
            }
        } catch (Exception e) {
            System.out.println("ERRO NO TESTE 3: " + e.getMessage());
        }

        System.out.println("\nFim dos testes!");
        System.exit(0);
    }
}