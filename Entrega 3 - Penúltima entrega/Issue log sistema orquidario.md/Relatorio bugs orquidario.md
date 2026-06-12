# Relatório de Bugs - Sistema Orquidário

## Tópico 1: Erro de Banco de Dados na Exclusão de Plantas Antigas

**Módulo Afetado:** Tela de Plantas (antiga Sementes / Plantas)
**Imagens de referência:**
![Tela de Plantas](Imagens/VerificarTelaPlantas.png)
![Erro ao excluir](Imagens/VerificarTelaPlantas2.png)
![Log NetBeans](Imagens/ErroNetBeans.png)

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
![Pop up](Imagens/VerificarTelaPlantas3.png)
![Pop up 2](Imagens/VerificarTelaPlantas4.png)

### O Problema:

Quando o usuário seleciona corretamente um item na tabela (planta ou cruzamento) e clica no botão "Excluir", o sistema abre o pop-up de confirmação de exclusão. No entanto, se o usuário clica em "Não" ou "Cancelar" nesse momento, o sistema exibe incorretamente um segundo pop-up — aquele mesmo aviso que só deveria aparecer quando o usuário tenta excluir algo com a tabela vazia ou sem nada selecionado.

## Tópico 3: Falta de Validação no Campo CPF de Usuários

**Módulo Afetado:** Tela de Controle de Usuários -> Novo Usuário
**Imagens de referência:**
![Erro Tela Usuário 1](Imagens/ErroTelaUsuario1.png)
![Erro Tela Usuário 2](Imagens/ErroTelaUsuario2.png)

### O Problema:

Ao acessar a tela de "Controle de usuários" e clicar no botão "Novo Usuário", o campo destinado ao "CPF" não possui máscara ou bloqueio de caracteres inválidos. O sistema permite a digitação de letras (caracteres alfabéticos) e consegue salvar o cadastro no banco de dados com sucesso, registrando letras ao invés de aceitar exclusivamente números.

## Tópico 4: Problemas de Layout e Validação no Cadastro de Clientes

**Módulo Afetado:** Tela de Controle de Clientes -> Novo Cliente
**Imagens de referência:**
![Erro Tela Cliente 1](Imagens/ErroTelaCliente1.png)
![Erro Tela Cliente 2](Imagens/ErroTelaCliente2.png)

### O Problema:

Na tela de "Controle de clientes", ao clicar no botão para adicionar um "Novo Cliente" (no modal "Novo usuário"), foram identificados múltiplos comportamentos incorretos que precisam de alteração:
1. **Inconsistência de Fonte:** As fontes dos rótulos (labels) de "Telefone" e "Endereço" estão com a formatação incorreta/diferente do padrão dos demais campos (destacado na imagem de referência).
2. **Comportamento do Placeholder:** Os textos pré-definidos dentro dos campos de texto (placeholders) não estão desaparecendo quando o usuário clica no campo para começar a digitar. 
3. **Falta de Validação no CPF:** Assim como ocorre na tela de Controle de Usuários, o campo "CPF" no cadastro de clientes também está aceitando a entrada de texto (letras) ao invés de restringir a digitação apenas para números.
