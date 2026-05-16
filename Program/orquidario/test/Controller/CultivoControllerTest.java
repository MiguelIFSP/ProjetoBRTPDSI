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
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;
import static org.junit.Assert.*;

/**
 * A anotação FixMethodOrder garante que os testes rodem na ordem alfabética dos nomes.
 * Como estamos testando direto no banco de dados, precisamos que o teste de INICIAR (A) 
 * rode antes do de AVANÇAR FASE (C).
 * * @author Miguel
 */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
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
     * Teste A: Registra um novo cultivo vinculando-o dinamicamente a uma semente.
     */
    @Test
    public void testA_IniciarCultivo() throws Exception {
        System.out.println("A - iniciarCultivo");
        SementeController sementeCtrl = new SementeController();
        
        // Corrigido para "Alta" conforme a regra de negócio do Model Semente
        sementeCtrl.cadastrarSemente("Orquídea Teste", "Especie X", 100, LocalDate.now(), "Laboratório", "Alta", null);
        
        List<model.Semente> sementes = sementeCtrl.listarSementes();
        Integer idSemente = sementes.get(sementes.size() - 1).getId();
        
        Integer qtdSementesUsadas = 1;
        Integer qtdFrascos = 1;
        LocalDate dataInicio = LocalDate.now();
        String observacoes = "Teste de Inicialização";  
        
        CultivoController instance = new CultivoController();
        instance.iniciarCultivo(idSemente, qtdSementesUsadas, qtdFrascos, dataInicio, observacoes);
        
        // VALIDAÇÃO (ASSERT): Busca o último cultivo e verifica se ele nasceu na fase certa
        List<Cultivo> cultivos = instance.listarCultivos();
        Cultivo recemCriado = cultivos.get(cultivos.size() - 1);
        
        assertEquals("O cultivo deve iniciar na fase SEMEADURA", FaseCultivo.SEMEADURA, recemCriado.getFaseAtual());
    }
    
    /**
     * Teste B: Recupera a listagem completa de todos os lotes de cultivo registrados.
     */
    @Test
    public void testB_ListarCultivos() {
        System.out.println("B - listarCultivos");
        CultivoController instance = new CultivoController();
        List<Cultivo> result = instance.listarCultivos();
        
        // VALIDAÇÃO (ASSERT): A lista não pode ser nula e, como já rodamos o Teste A, não pode estar vazia
        assertNotNull("A lista de cultivos não deve ser nula", result);
        assertFalse("A lista de cultivos não deve estar vazia após o cadastro", result.isEmpty());
    }

    /**
     * Teste C: Busca o último cultivo criado e atualiza sua fase.
     */
    @Test
    public void testC_AvancaFase() throws Exception {
        System.out.println("C - avancaFase");
        CultivoController instance = new CultivoController();
        List<model.Cultivo> cultivos = instance.listarCultivos();
        
        // Pega o ID do cultivo criado no Teste A
        Integer idCultivo = cultivos.get(cultivos.size() - 1).getId();
        FaseCultivo novaFase = FaseCultivo.GERMINACAO;
        String novasObservacoes = "Mudança para germinação confirmada";
        
        // Executa a ação
        instance.avancaFase(idCultivo, novaFase, novasObservacoes);
        
        // VALIDAÇÃO (ASSERT): Busca no banco novamente para ver se atualizou de verdade
        Cultivo cultivoAtualizado = new dao.GenericDAO<>(Cultivo.class).buscarPorId(idCultivo);
        assertEquals("A fase do cultivo deve ter sido alterada para GERMINACAO", novaFase, cultivoAtualizado.getFaseAtual());
        assertEquals("A observação deve ter sido atualizada", novasObservacoes, cultivoAtualizado.getObservacoes());
    }

    /**
     * Teste D: Registra que o cultivo foi perdido.
     */
    @Test
    public void testD_RegistrarPerda() throws Exception {
        System.out.println("D - registrarPerda");
        CultivoController instance = new CultivoController();
        List<model.Cultivo> cultivos = instance.listarCultivos();
        
        // Pega o mesmo cultivo
        Integer idCultivo = cultivos.get(cultivos.size() - 1).getId();
        String motivo = "Contaminação por fungos";
        
        // Executa a ação
        instance.registrarPerda(idCultivo, motivo);
        
        // VALIDAÇÃO (ASSERT): Verifica se o status mudou para PERDIDO e se o motivo foi concatenado
        Cultivo cultivoPerdido = new dao.GenericDAO<>(Cultivo.class).buscarPorId(idCultivo);
        assertEquals("A fase do cultivo deve ser PERDIDO", FaseCultivo.PERDIDO, cultivoPerdido.getFaseAtual());
        assertTrue("A observação deve conter o motivo da perda", cultivoPerdido.getObservacoes().contains(motivo));
    }
}