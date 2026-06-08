# Relatório de Bugs - Sistema Orquidário

## Tópico 1: Erro de Banco de Dados na Exclusão de Plantas Antigas

**Módulo Afetado:** Tela de Plantas (antiga Sementes / Plantas)

**Imagens de referência:** ![Plantas Cadastradas Antigas](Prints%20Orquidário/VerificarTelaPlantas.png)
![Erro ao Excluir na Interface](Prints%20Orquidário/VerificarTelaPlantas2.png)
![Log de Erro no NetBeans](Prints%20Orquidário/ErroNetBeans.png)

### O Problema:

Ao tentar excluir registros antigos de plantas (cadastradas no computador antes da implementação de adição de imagens para as plantas), o sistema exibe o seguinte erro na interface: `"Erro ao excluir: Error while committing the transaction"`.

### Log de Erro (NetBeans):

```text
jun. 08, 2026 3:38:23 PM org.hibernate.engine.jdbc.spi.SqlExceptionHelper logExceptions
WARN: SQL Error: 1451, SQLState: 23000
jun. 08, 2026 3:38:23 PM org.hibernate.engine.jdbc.spi.SqlExceptionHelper logExceptions
ERROR: Cannot delete or update a parent row: a foreign key constraint fails (`orquidario_db`.`cultivos`, CONSTRAINT `FKkef7cus57bmiajt5r4jw333g1` FOREIGN KEY (`semente_id`) REFERENCES `sementes` (`id`))
jun. 08, 2026 3:38:23 PM org.hibernate.engine.jdbc.batch.internal.AbstractBatchImpl release
INFO: HHH000010: On release of batch it still contained JDBC statements
```

## Tópico 2: Falha na Lógica do Pop-up de Cancelamento

**Módulos Afetados:** Tela de Plantas e Tela de Cruzamentos

**Imagens de referência:** 
![Pop Up de confirmação de exclusão](Prints%20Orquidário/VerificarTelaPlantas3.png)
![Pop Up de planta não selecionada](Prints%20Orquidário/VerificarTelaPlantas4.png)

### O Problema:

Quando o usuário seleciona corretamente um item na tabela (planta ou cruzamento) e clica no botão "Excluir", o sistema abre o pop-up de confirmação de exclusão. No entanto, se o usuário clica em "Não" ou "Cancelar" nesse momento, o sistema exibe incorretamente um segundo pop-up — aquele mesmo aviso que só deveria aparecer quando o usuário tenta excluir algo com a tabela vazia ou sem nada selecionado.
O mesmo erro acontece dentro da tela de cruzamentos ao cancelar o processo de exclusão.
