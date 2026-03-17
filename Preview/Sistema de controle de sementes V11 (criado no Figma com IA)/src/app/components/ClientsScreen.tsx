import { useState } from "react";
import logoOrquidario from "figma:asset/10fbb740dadea554b2b37a88b39aaf08e174535e.png";
import { Button } from "./ui/button";
import { Input } from "./ui/input";
import { Card } from "./ui/card";
import { Checkbox } from "./ui/checkbox";
import { 
  Package, 
  Users, 
  Flower2, 
  BarChart3, 
  Search,
  Plus,
  Edit,
  Trash2,
  Eye
} from "lucide-react";

interface Client {
  id: number;
  nome: string;
  email: string;
  telefone: string;
  cidade: string;
  estado: string;
  dataCadastro: string;
  status: string;
}

interface ClientsScreenProps {
  onNavigate: (screen: string) => void;
}

export function ClientsScreen({ onNavigate }: ClientsScreenProps) {
  const [searchTerm, setSearchTerm] = useState("");
  const [selectedClients, setSelectedClients] = useState<number[]>([]);

  // Dados de exemplo - substituir por dados reais do banco
  const clients: Client[] = [
    {
      id: 1,
      nome: "Maria Silva Santos",
      email: "maria.silva@email.com",
      telefone: "(17) 98765-4321",
      cidade: "São José do Rio Preto",
      estado: "SP",
      dataCadastro: "10/01/2024",
      status: "Ativo"
    },
    {
      id: 2,
      nome: "João Pedro Oliveira",
      email: "joao.pedro@email.com",
      telefone: "(17) 99876-5432",
      cidade: "Catanduva",
      estado: "SP",
      dataCadastro: "15/02/2024",
      status: "Ativo"
    },
    {
      id: 3,
      nome: "Ana Carolina Ferreira",
      email: "ana.ferreira@email.com",
      telefone: "(11) 97654-3210",
      cidade: "São Paulo",
      estado: "SP",
      dataCadastro: "20/03/2024",
      status: "Ativo"
    },
    {
      id: 4,
      nome: "Carlos Eduardo Costa",
      email: "carlos.costa@email.com",
      telefone: "(17) 98123-4567",
      cidade: "Mirassol",
      estado: "SP",
      dataCadastro: "05/12/2023",
      status: "Inativo"
    },
    {
      id: 5,
      nome: "Juliana Almeida Rocha",
      email: "juliana.rocha@email.com",
      telefone: "(17) 99234-5678",
      cidade: "Votuporanga",
      estado: "SP",
      dataCadastro: "28/02/2024",
      status: "Ativo"
    }
  ];

  const filteredClients = clients.filter(client =>
    client.nome.toLowerCase().includes(searchTerm.toLowerCase()) ||
    client.email.toLowerCase().includes(searchTerm.toLowerCase()) ||
    client.cidade.toLowerCase().includes(searchTerm.toLowerCase()) ||
    client.telefone.includes(searchTerm)
  );

  const toggleClientSelection = (id: number) => {
    setSelectedClients(prev =>
      prev.includes(id)
        ? prev.filter(clientId => clientId !== id)
        : [...prev, id]
    );
  };

  const toggleSelectAll = () => {
    if (selectedClients.length === filteredClients.length) {
      setSelectedClients([]);
    } else {
      setSelectedClients(filteredClients.map(client => client.id));
    }
  };

  const handleVerDetalhes = () => {
    if (selectedClients.length === 1) {
      alert(`Ver detalhes do cliente ID: ${selectedClients[0]}`);
    } else if (selectedClients.length === 0) {
      alert("Selecione um cliente para ver os detalhes");
    } else {
      alert("Selecione apenas um cliente para ver os detalhes");
    }
  };

  const handleNovoCliente = () => {
    alert("Abrir formulário de novo cliente");
  };

  const handleEditar = () => {
    if (selectedClients.length === 1) {
      alert(`Editar cliente ID: ${selectedClients[0]}`);
    } else if (selectedClients.length === 0) {
      alert("Selecione um cliente para editar");
    } else {
      alert("Selecione apenas um cliente para editar");
    }
  };

  const handleExcluir = () => {
    if (selectedClients.length > 0) {
      const confirmacao = window.confirm(
        `Deseja realmente excluir ${selectedClients.length} cliente(s)?`
      );
      if (confirmacao) {
        alert(`Excluindo clientes: ${selectedClients.join(", ")}`);
        setSelectedClients([]);
      }
    } else {
      alert("Selecione ao menos um cliente para excluir");
    }
  };

  const getStatusColor = (status: string) => {
    switch (status) {
      case "Ativo":
        return "text-green-400";
      case "Inativo":
        return "text-red-400";
      default:
        return "text-muted-foreground";
    }
  };

  return (
    <div className="min-h-screen flex flex-col" style={{ fontFamily: 'Montserrat, sans-serif' }}>
      {/* Barra de Navegação Superior */}
      <header className="border-b border-border bg-card">
        <div className="container mx-auto px-6 py-4">
          <div className="flex items-center justify-between">
            {/* Logo e Nome do Sistema */}
            <div className="flex items-center gap-4">
              <img 
                src={logoOrquidario} 
                alt="Orquidário" 
                className="h-12 object-contain"
              />
              <div>
                <h1 className="text-xl" style={{ fontFamily: 'Playfair Display, serif' }}>
                  Sistema de Gestão
                </h1>
                <p className="text-xs text-muted-foreground">
                  Orquidário
                </p>
              </div>
            </div>

            {/* Botões de Navegação */}
            <nav className="flex gap-2">
              <Button
                onClick={() => onNavigate("seeds")}
                variant="outline"
                className="border-border text-foreground hover:bg-secondary"
              >
                <Package className="w-4 h-4 mr-2" />
                Sementes
              </Button>
              <Button
                onClick={() => onNavigate("clients")}
                className="bg-primary text-primary-foreground hover:bg-primary/90"
              >
                <Users className="w-4 h-4 mr-2" />
                Clientes
              </Button>
              <Button
                onClick={() => onNavigate("cultivation")}
                variant="outline"
                className="border-border text-foreground hover:bg-secondary"
              >
                <Flower2 className="w-4 h-4 mr-2" />
                Cultivo
              </Button>
              <Button
                onClick={() => onNavigate("reports")}
                variant="outline"
                className="border-border text-foreground hover:bg-secondary"
              >
                <BarChart3 className="w-4 h-4 mr-2" />
                Relatórios
              </Button>
            </nav>
          </div>
        </div>
      </header>

      {/* Conteúdo Principal */}
      <main className="flex-1 container mx-auto px-6 py-8">
        {/* Título da Página */}
        <div className="mb-6">
          <h2 className="text-3xl mb-2" style={{ fontFamily: 'Playfair Display, serif' }}>
            Controle de Clientes
          </h2>
          <div className="w-24 h-1 bg-primary"></div>
        </div>

        {/* Barra de Pesquisa */}
        <div className="mb-6">
          <div className="relative max-w-xl">
            <Search className="absolute left-3 top-1/2 -translate-y-1/2 w-5 h-5 text-muted-foreground" />
            <Input
              type="text"
              value={searchTerm}
              onChange={(e) => setSearchTerm(e.target.value)}
              placeholder="Pesquisar por nome, email, cidade ou telefone..."
              className="pl-11 bg-input-background border-border text-foreground focus:border-primary"
            />
          </div>
        </div>

        {/* Container de Clientes */}
        <Card className="bg-card border-border mb-6">
          <div className="overflow-x-auto">
            <table className="w-full">
              {/* Cabeçalho da Tabela */}
              <thead className="border-b border-border bg-muted/30">
                <tr>
                  <th className="px-6 py-4 text-left w-[50px]">
                    <Checkbox
                      checked={selectedClients.length === filteredClients.length && filteredClients.length > 0}
                      onCheckedChange={toggleSelectAll}
                      className="border-primary data-[state=checked]:bg-primary"
                    />
                  </th>
                  <th className="px-6 py-4 text-left font-medium text-foreground">Nome</th>
                  <th className="px-6 py-4 text-left font-medium text-foreground">Email</th>
                  <th className="px-6 py-4 text-left font-medium text-foreground">Telefone</th>
                  <th className="px-6 py-4 text-left font-medium text-foreground">Cidade</th>
                  <th className="px-6 py-4 text-left font-medium text-foreground">Estado</th>
                  <th className="px-6 py-4 text-left font-medium text-foreground">Data Cadastro</th>
                  <th className="px-6 py-4 text-left font-medium text-foreground">Status</th>
                </tr>
              </thead>

              {/* Corpo da Tabela */}
              <tbody className="divide-y divide-border">
                {filteredClients.length > 0 ? (
                  filteredClients.map((client) => (
                    <tr
                      key={client.id}
                      className={`hover:bg-primary/5 transition-colors cursor-pointer ${
                        selectedClients.includes(client.id) ? "bg-primary/10" : ""
                      }`}
                      onClick={() => toggleClientSelection(client.id)}
                    >
                      <td className="px-6 py-4">
                        <Checkbox
                          checked={selectedClients.includes(client.id)}
                          onCheckedChange={() => toggleClientSelection(client.id)}
                          className="border-primary data-[state=checked]:bg-primary"
                        />
                      </td>
                      <td className="px-6 py-4 text-foreground font-medium" style={{ fontFamily: 'Playfair Display, serif' }}>
                        {client.nome}
                      </td>
                      <td className="px-6 py-4 text-foreground">{client.email}</td>
                      <td className="px-6 py-4 text-foreground">{client.telefone}</td>
                      <td className="px-6 py-4 text-foreground">{client.cidade}</td>
                      <td className="px-6 py-4 text-foreground">{client.estado}</td>
                      <td className="px-6 py-4 text-foreground">{client.dataCadastro}</td>
                      <td className={`px-6 py-4 font-medium ${getStatusColor(client.status)}`}>
                        {client.status}
                      </td>
                    </tr>
                  ))
                ) : (
                  <tr>
                    <td colSpan={8} className="px-6 py-12 text-center text-muted-foreground">
                      Nenhum cliente encontrado
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>

          {/* Informação de Seleção */}
          {selectedClients.length > 0 && (
            <div className="border-t border-border px-6 py-3 bg-primary/5">
              <p className="text-sm text-foreground">
                {selectedClients.length} cliente(s) selecionado(s)
              </p>
            </div>
          )}
        </Card>

        {/* Seção de Botões de Ação */}
        <div className="flex gap-3 justify-end">
          <Button
            onClick={handleVerDetalhes}
            variant="outline"
            className="border-border text-foreground hover:bg-secondary"
          >
            <Eye className="w-4 h-4 mr-2" />
            Ver Detalhes
          </Button>
          <Button
            onClick={handleNovoCliente}
            className="bg-primary text-primary-foreground hover:bg-primary/90"
          >
            <Plus className="w-4 h-4 mr-2" />
            Novo Cliente
          </Button>
          <Button
            onClick={handleEditar}
            variant="outline"
            className="border-border text-foreground hover:bg-secondary"
          >
            <Edit className="w-4 h-4 mr-2" />
            Editar
          </Button>
          <Button
            onClick={handleExcluir}
            variant="outline"
            className="border-border text-destructive hover:bg-destructive/10"
          >
            <Trash2 className="w-4 h-4 mr-2" />
            Excluir
          </Button>
        </div>
      </main>

      {/* Footer */}
      <footer className="border-t border-border py-6 mt-8">
        <div className="container mx-auto px-6 text-center">
          <p className="text-xs text-muted-foreground">
            Ricardo Vilches Aprile - Orquidário - São José do Rio Preto - SP
          </p>
        </div>
      </footer>
    </div>
  );
}
