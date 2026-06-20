# Relatório de Bugs - Sistema Orquidário

## Tópico 1: Falha na Lógica do Pop-up de Cancelamento

**Módulos Afetados:** Tela de Plantas e Tela de Cruzamentos

**Imagens de referência:**
![Pop up](Imagens/VerificarTelaPlantas3.png)
![Pop up 2](Imagens/VerificarTelaPlantas4.png)

### O Problema:

Quando o usuário seleciona corretamente um item na tabela (planta ou cruzamento) e clica no botão "Excluir", o sistema abre o pop-up de confirmação de exclusão. No entanto, se o usuário clica em "Não" ou "Cancelar" nesse momento, o sistema exibe incorretamente um segundo pop-up — aquele mesmo aviso que só deveria aparecer quando o usuário tenta excluir algo com a tabela vazia ou sem nada selecionado.

## Tópico 2: Erro de Ortografia no Pop-up de Alteração de Senha

**Módulo Afetado:** Tela Inicial (Recuperação / Troca de Senha)
**Imagens de referência:**
![Erro Tela Troca Senha](Imagens/ErroTelaTrocaSenha.png)

### O Problema:

Na tela inicial, quando o usuário tenta realizar o processo de troca de senha sem preencher ou informar o e-mail no campo correspondente, o sistema exibe um pop-up de alerta contendo um erro de digitação/ortografia. No texto da mensagem, foi grafada a palavra `"perista"` ao invés do termo correto `"persista"`.

## Tópico 3: Falha no Carregamento Imediato de Imagem da Planta

**Módulo Afetado:** Tela de Plantas
**Imagens de referência:**
![Erro Tela Planta](Imagens/ErroTelaPlanta.png)

### O Problema:

No momento em que o usuário seleciona um arquivo de imagem para anexar a uma planta, a interface gráfica do sistema não atualiza nem renderiza a foto imediatamente. O espaço destinado à exibição da imagem renderiza apenas um quadrado em branco, não dando o feedback visual instantâneo de que o arquivo foi carregado com sucesso.

## Tópico 4: Inconsistência Visual e Falha de Placeholder no Campo "Saúde"

**Módulo Afetado:** Tela de Controle de Plantas -> Nova Planta
**Imagens de referência:**
![Erro Cadastro Planta](Imagens/ErroCadastroPlanta.png)

### O Problema:

No modal de cadastro de "Nova Planta", o campo de entrada destinado à "Saúde" apresenta dois problemas de usabilidade e layout:
1. **Cor da Fonte Incorreta:** O texto exibido no campo está com uma tonalidade cinza/escura, quebrando o padrão visual de texto em amarelo utilizado nos demais campos da interface.
2. **Falha no Placeholder:** O texto que fica pré-definido atua como um texto fixo comum; ele não desaparece automaticamente quando o usuário clica no componente para digitar um novo estado.

## Tópico 5: Erro Crítico de Persistência (GenericJDBCException) ao Salvar Planta

**Módulo Afetado:** Tela de Controle de Plantas -> Nova Planta (Botão Salvar)
**Imagens de referência:**
![Erro SQL Nova Planta](Imagens/ErroCadastroPlanta.png)

### O Problema:

Ao preencher os dados de uma nova planta e acionar o botão "Salvar", a aplicação falha em registrar a entidade no banco de dados e exibe um pop-up com a exceção não tratada: `"org.hibernate.exception.GenericJDBCException: could not execute statement"`. 

*(Nota de Depuração: O erro indica que a instrução SQL de `INSERT` gerada pelo Hibernate foi rejeitada pelo SGBD. É altamente provável que a string convertida em array de bytes da foto tenha excedido o limite de armazenamento da coluna `BLOB` na tabela, ou que o formato da "Data de Aquisição" passado pelo formulário esteja incompatível com o tipo `DATE` do banco).*
