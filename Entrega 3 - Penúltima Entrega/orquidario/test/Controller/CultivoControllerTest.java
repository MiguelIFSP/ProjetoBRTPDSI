/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Controller;

import java.time.LocalDate;
import java.util.List;
import model.Cultivo;
import model.FaseCultivo;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Miguel
 */
public class CultivoControllerTest {
    
    public CultivoControllerTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Registra um novo cultivo vinculando-o dinamicamente a uma semente recém-cadastrada, 
     * garantindo que o teste utilize o identificador correto gerado pelo banco de dados em cada execução.
     */
   
    @Test
    public void testIniciarCultivo() throws Exception {
        System.out.println("iniciarCultivo");
        SementeController sementeCtrl = new SementeController();
        sementeCtrl.cadastrarSemente("Orquídea Teste", "Especie X", 100, LocalDate.now(), "Laboratório", "90%");
        List<model.Semente> sementes = sementeCtrl.listarSementes();
        Integer idSemente = sementes.get(sementes.size() - 1).getId();
        Integer qtdSementesUsadas = 1;
        Integer qtdFrascos = 1;
        LocalDate dataInicio = LocalDate.now();
        String observacoes = "Teste";  
        CultivoController instance = new CultivoController();
        instance.iniciarCultivo(idSemente, qtdSementesUsadas, qtdFrascos, dataInicio, observacoes);
    }
    
    
    /**
     * Recupera a listagem completa de todos os lotes de cultivo registrados no sistema,
     * validando se a integração com a camada de persistência está retornando os dados armazenados corretamente.
     */
    @Test
    public void testListarCultivos() {
        System.out.println("listarCultivos");
        CultivoController instance = new CultivoController();
        List<Cultivo> result = instance.listarCultivos();
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

    /**
     * Busca o último cultivo criado e atualiza sua fase, validando se o sistema consegue alterar
     * o status do lote e salvar novas observações no banco de dados.
     */
    @Test
    public void testAvancaFase() throws Exception {
        System.out.println("avancaFase");
        CultivoController instance = new CultivoController();
        List<model.Cultivo> cultivos = instance.listarCultivos();
        Integer idCultivo = cultivos.get(cultivos.size() - 1).getId();
        model.FaseCultivo novaFase = model.FaseCultivo.GERMINACAO;
        String novasObservacoes = "Mudança para germinação";
        instance.avancaFase(idCultivo, novaFase, novasObservacoes);
}

    /**
     * TEste teste localiza o cultivo mais recente e registra que ele foi perdido,
     * movendo-o automaticamente para a fase "PERDIDO" e salvando o motivo da perda no histórico do banco de dados.
     */
    @Test
    public void testRegistrarPerda() throws Exception {
        System.out.println("registrarPerda");
        CultivoController instance = new CultivoController();
        List<model.Cultivo> cultivos = instance.listarCultivos();
        Integer idCultivo = cultivos.get(cultivos.size() - 1).getId();
        String motivo = "Contaminação por fungos";
        instance.registrarPerda(idCultivo, motivo);
    }
}
