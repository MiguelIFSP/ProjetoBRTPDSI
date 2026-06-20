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
2. **Falha no Placeholder:** O texto de dica pré-definido ("Saudável") atua como um texto fixo comum; ele não desaparece automaticamente quando o usuário clica no componente para digitar um novo estado.

## Tópico 5: Erro Crítico de Persistência (GenericJDBCException) ao Anexar Imagens

**Módulos Afetados:** Cadastro de Plantas e Cadastro de Sementes (Botão Salvar)
**Imagens de referência:**
![Erro SQL Planta](ErroCadastroPlanta.png)
![Erro SQL Semente](Imagens/ErroSQLSemente.png)

### O Problema:

Ao tentar salvar uma Nova Planta ou uma Nova Semente contendo uma imagem anexada, o sistema falha e exibe a exceção: `"org.hibernate.exception.GenericJDBCException: could not execute statement"`. 

**Comportamento crucial de diagnóstico:** O erro ocorre *exclusivamente* quando o usuário anexa um arquivo de imagem. Se o formulário for preenchido e salvo deixando o quadro de foto vazio, o registro é gravado no banco de dados normalmente. *(Causa provável: estouro do limite de bytes da coluna BLOB no banco de dados).*

## Tópico 6: Quebra de Layout e Vazamento de Fundo ao Redimensionar Modais

**Módulos Afetados:** Global (Identificado nos modais de Sementes e Plantas, estendendo-se à maioria dos pop-ups do sistema)
**Imagens de referência:**
![Modal Semente Quebrado](Imagens/ErroModalSementeBranco.png)
![Modal Planta Quebrado](Imagens/ErroModalPlantaBranco.png)

### O Problema:

As janelas modais do sistema (como "Nova Semente", "Editar Planta", etc.) permitem que o usuário redimensione/estique a tela horizontalmente. Ao fazer isso, os painéis de fundo (background escuro) não acompanham a nova proporção da janela, gerando um enorme bloco branco vazio no lado direito da interface.

## Tópico 7: Inconsistências Tipográficas e Sugestão de Máscara de Data

**Módulos Afetados:** Modais de Criação e Edição (Plantas e Sementes)

### O Problema:

Identificadas pequenas quebras de harmonia visual nos formulários:
1. **Fontes divergentes:** Na tela de *Sementes*, os campos `Quantidade` e `Origem` estão utilizando uma fonte diferente do restante do formulário. Na tela de *Plantas* (edição), o campo `Origem` apresenta o mesmo desvio.
2. **Sugestão de Usabilidade (Opcional):** Recomenda-se aplicar uma máscara de entrada automática (`DD/MM/YYYY`) nos campos "Data de Coleta" e "Data de Aquisição". Atualmente o usuário é obrigado a digitar as barras `/` manualmente, ao contrário da tela de *Cruzamentos*, onde essa facilidade já existe e funciona bem.
