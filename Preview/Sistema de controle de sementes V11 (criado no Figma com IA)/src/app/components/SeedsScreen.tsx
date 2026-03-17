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

interface Seed {
  id: number;
  nome: string;
  especie: string;
  quantidade: number;
  dataColeta: string;
  origem: string;
  viabilidade: string;
}

interface SeedsScreenProps {
  onNavigate: (screen: string) => void;
}

export function SeedsScreen({ onNavigate }: SeedsScreenProps) {
  const [searchTerm, setSearchTerm] = useState("");
  const [selectedSeeds, setSelectedSeeds] = useState<number[]>([]);

  // Dados de exemplo - substituir por dados reais do banco
  const seeds: Seed[] = [
    {
      id: 1,
      nome: "Cattleya labiata",
      especie: "Cattleya",
      quantidade: 150,
      dataColeta: "15/01/2024",
      origem: "Mata Atlântica",
      viabilidade: "Alta"
    },
    {
      id: 2,
      nome: "Phalaenopsis amabilis",
      especie: "Phalaenopsis",
      quantidade: 200,
      dataColeta: "20/02/2024",
      origem: "Sudeste Asiático",
      viabilidade: "Média"
    },
    {
      id: 3,
      nome: "Dendrobium nobile",
      especie: "Dendrobium",
      quantidade: 80,
      dataColeta: "10/03/2024",
      origem: "Himalaias",
      viabilidade: "Alta"
    },
    {
      id: 4,
      nome: "Oncidium flexuosum",
      especie: "Oncidium",
      quantidade: 120,
      dataColeta: "05/12/2023",
      origem: "Brasil Central",
      viabilidade: "Média"
    },
    {
      id: 5,
      nome: "Vanda coerulea",
      especie: "Vanda",
      quantidade: 60,
      dataColeta: "28/02/2024",
      origem: "Índia",
      viabilidade: "Baixa"
    }
  ];

  const filteredSeeds = seeds.filter(seed =>
    seed.nome.toLowerCase().includes(searchTerm.toLowerCase()) ||
    seed.especie.toLowerCase().includes(searchTerm.toLowerCase()) ||
    seed.origem.toLowerCase().includes(searchTerm.toLowerCase())
  );

  const toggleSeedSelection = (id: number) => {
    setSelectedSeeds(prev =>
      prev.includes(id)
        ? prev.filter(seedId => seedId !== id)
        : [...prev, id]
    );
  };

  const toggleSelectAll = () => {
    if (selectedSeeds.length === filteredSeeds.length) {
      setSelectedSeeds([]);
    } else {
      setSelectedSeeds(filteredSeeds.map(seed => seed.id));
    }
  };

  const handleVerDetalhes = () => {
    if (selectedSeeds.length === 1) {
      alert(`Ver detalhes da semente ID: ${selectedSeeds[0]}`);
    } else if (selectedSeeds.length === 0) {
      alert("Selecione uma semente para ver os detalhes");
    } else {
      alert("Selecione apenas uma semente para ver os detalhes");
    }
  };

  const handleNovaSemente = () => {
    alert("Abrir formulário de nova semente");
  };

  const handleEditar = () => {
    if (selectedSeeds.length === 1) {
      alert(`Editar semente ID: ${selectedSeeds[0]}`);
    } else if (selectedSeeds.length === 0) {
      alert("Selecione uma semente para editar");
    } else {
      alert("Selecione apenas uma semente para editar");
    }
  };

  const handleExcluir = () => {
    if (selectedSeeds.length > 0) {
      const confirmacao = window.confirm(
        `Deseja realmente excluir ${selectedSeeds.length} semente(s)?`
      );
      if (confirmacao) {
        alert(`Excluindo sementes: ${selectedSeeds.join(", ")}`);
        setSelectedSeeds([]);
      }
    } else {
      alert("Selecione ao menos uma semente para excluir");
    }
  };

  const getViabilidadeColor = (viabilidade: string) => {
    switch (viabilidade) {
      case "Alta":
        return "text-green-400";
      case "Média":
        return "text-yellow-400";
      case "Baixa":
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
                className="bg-primary text-primary-foreground hover:bg-primary/90"
              >
                <Package className="w-4 h-4 mr-2" />
                Sementes
              </Button>
              <Button
                onClick={() => onNavigate("clients")}
                variant="outline"
                className="border-border text-foreground hover:bg-secondary"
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
            Controle de Sementes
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
              placeholder="Pesquisar por nome, espécie ou origem..."
              className="pl-11 bg-input-background border-border text-foreground focus:border-primary"
            />
          </div>
        </div>

        {/* Container de Sementes */}
        <Card className="bg-card border-border mb-6">
          <div className="overflow-x-auto">
            <table className="w-full">
              {/* Cabeçalho da Tabela */}
              <thead className="border-b border-border bg-muted/30">
                <tr>
                  <th className="px-6 py-4 text-left w-[50px]">
                    <Checkbox
                      checked={selectedSeeds.length === filteredSeeds.length && filteredSeeds.length > 0}
                      onCheckedChange={toggleSelectAll}
                      className="border-primary data-[state=checked]:bg-primary"
                    />
                  </th>
                  <th className="px-6 py-4 text-left font-medium text-foreground">Nome</th>
                  <th className="px-6 py-4 text-left font-medium text-foreground">Espécie</th>
                  <th className="px-6 py-4 text-left font-medium text-foreground">Quantidade</th>
                  <th className="px-6 py-4 text-left font-medium text-foreground">Data Coleta</th>
                  <th className="px-6 py-4 text-left font-medium text-foreground">Origem</th>
                  <th className="px-6 py-4 text-left font-medium text-foreground">Viabilidade</th>
                </tr>
              </thead>

              {/* Corpo da Tabela */}
              <tbody className="divide-y divide-border">
                {filteredSeeds.length > 0 ? (
                  filteredSeeds.map((seed) => (
                    <tr
                      key={seed.id}
                      className={`hover:bg-primary/5 transition-colors cursor-pointer ${
                        selectedSeeds.includes(seed.id) ? "bg-primary/10" : ""
                      }`}
                      onClick={() => toggleSeedSelection(seed.id)}
                    >
                      <td className="px-6 py-4">
                        <Checkbox
                          checked={selectedSeeds.includes(seed.id)}
                          onCheckedChange={() => toggleSeedSelection(seed.id)}
                          className="border-primary data-[state=checked]:bg-primary"
                        />
                      </td>
                      <td className="px-6 py-4 text-foreground font-medium" style={{ fontFamily: 'Playfair Display, serif' }}>
                        {seed.nome}
                      </td>
                      <td className="px-6 py-4 text-foreground">{seed.especie}</td>
                      <td className="px-6 py-4 text-foreground">{seed.quantidade}</td>
                      <td className="px-6 py-4 text-foreground">{seed.dataColeta}</td>
                      <td className="px-6 py-4 text-foreground">{seed.origem}</td>
                      <td className={`px-6 py-4 font-medium ${getViabilidadeColor(seed.viabilidade)}`}>
                        {seed.viabilidade}
                      </td>
                    </tr>
                  ))
                ) : (
                  <tr>
                    <td colSpan={7} className="px-6 py-12 text-center text-muted-foreground">
                      Nenhuma semente encontrada
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>

          {/* Informação de Seleção */}
          {selectedSeeds.length > 0 && (
            <div className="border-t border-border px-6 py-3 bg-primary/5">
              <p className="text-sm text-foreground">
                {selectedSeeds.length} semente(s) selecionada(s)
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
            onClick={handleNovaSemente}
            className="bg-primary text-primary-foreground hover:bg-primary/90"
          >
            <Plus className="w-4 h-4 mr-2" />
            Nova Semente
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