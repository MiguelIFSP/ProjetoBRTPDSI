# Sistema de Gestão de Orquidário

## Requisitos Não Funcionais do Sistema

### 1. Segurança

**RNF-S01 – Controle de Acesso por Perfil** O sistema deve permitir cadastrar os usuários com perfil de Administrador ou Operador. O sistema deve garantir que as ações de exclusão de usuários, clientes e registros de cultivo sejam restritas exclusivamente ao nível de acesso "Administrador". As demais operações estão permitidas para ambos perfis.

**RNF-S02 – Segurança de Senhas** Todas as senhas de usuários devem ser armazenadas utilizando o algoritmo de hash SHA-256.

---

### 2. Armazenamento

**RNF-I01 – Compressão de imagens** O sistema deve comprimir automaticamente as fotos das plantas de origem cadastradas no módulo de "Mudas/Cápsulas" para um tamanho máximo de 5MB por arquivo, sem perda drástica de legibilidade visual.

**RNF-AR02 – Backup Local de Segurança** O sistema deve disponibilizar uma ferramenta para que o nível "Administrador" e "Funcionario" realize o backup completo (dump) do banco de dados (clientes e cultivo), salvando um arquivo compactado localmente. Futuramente o cliente pode optar por backup em nuvem.

---

### 3. Compatibilidade

**RNF-CP01 – Formato de Exportação de Relatórios** Todos os relatórios gerados pelo sistema (Envio para laboratório, Estoque atual, etc.) devem ser exportáveis no formato universal PDF ou XLSX, garantindo que o cliente possa abri-los, imprimi-los ou enviá-los em qualquer dispositivo.
