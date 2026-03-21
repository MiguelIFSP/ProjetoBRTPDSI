```mermaid
flowchart LR
    %% Estilos para simular UML
    classDef actor fill:#e1f5fe,stroke:#0288d1,stroke-width:2px,color:#000
    classDef usecase fill:#fff9c4,stroke:#fbc02d,stroke-width:2px,color:#555

    %% Atores
    F["👤 Funcionário"]:::actor
    A["👤 Administrador"]:::actor

    %% Herança
    A -. "Estende" .-> F

    %% Módulos e Casos de Uso
    subgraph Seguranca ["Segurança"]
        direction TB
        UC1(["Autenticar (RF01)"]):::usecase
        UC2(["Redefinir Senha (RF04)"]):::usecase
    end

    subgraph Clientes ["Clientes"]
        direction TB
        UC3(["Cadastrar Cliente (RF07)"]):::usecase
        UC4(["Gerenciar Clientes (RF08-10)"]):::usecase
    end

    subgraph Sementes ["Sementes / Cápsulas"]
        direction TB
        UC7(["Cadastrar Semente (RF11)"]):::usecase
        UC8(["Gerenciar Sementes (RF12-13)"]):::usecase
    end

    subgraph Cultivo ["Cultivo"]
        direction TB
        UC11(["Cadastrar Cultivo (RF14)"]):::usecase
        UC12(["Registrar Retorno Lab (RF15)"]):::usecase
        UC13(["Registrar Perdas (RF16)"]):::usecase
        UC14(["Gerenciar Cultivos (RF18-22)"]):::usecase
    end

    subgraph Cruzamentos ["Cruzamentos"]
        direction TB
        UC18(["Registrar Cruzamento (RF26-33)"]):::usecase
    end

    subgraph Relatorios ["Relatórios"]
        direction TB
        UC19(["Gerar Relatórios (RF34-40)"]):::usecase
    end

    subgraph Administracao ["Administração (Adm)"]
        direction TB
        UC20(["Gerenciar Usuários (RF02-05)"]):::usecase
    end

    %% Ligações do Funcionário
    F --> UC1
    F --> UC2
    F --> UC3
    F --> UC4
    F --> UC7
    F --> UC8
    F --> UC11
    F --> UC12
    F --> UC13
    F --> UC14
    F --> UC18
    F --> UC19

    %% Ligações do Administrador
    A --> UC20
