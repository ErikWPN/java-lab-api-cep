# 🚀 Rick and Morty - Portal de Personagens

Projeto desenvolvido com **HTML**, **CSS** e **JavaScript Puro** que consome a [Rick and Morty API](https://rickandmortyapi.com/) para exibir personagens do universo da série.

## 📋 Características do Projeto

### ✨ Funcionalidades Principais

- **Consumo de API REST**: Integração completa com a Rick and Morty API
- **Cards Dinâmicos**: Todos os cards são criados automaticamente via JavaScript
- **Paginação**: Navegação entre múltiplas páginas de personagens
- **Busca em Tempo Real**: Pesquise personagens por nome
- **Filtros Avançados**: Filtre por status (vivo/morto/desconhecido) e espécie
- **Design Responsivo**: Interface adaptável para todos os dispositivos
- **Loading States**: Indicadores visuais durante carregamento
- **Tratamento de Erros**: Mensagens amigáveis em caso de falhas

### 🎨 Design e UX

- Interface moderna e atraente com tema Rick and Morty
- Animações suaves e transições elegantes
- Cards interativos com efeito hover
- Cores temáticas baseadas na série
- Layout responsivo (desktop, tablet e mobile)

### 🎯 Informações Exibidas nos Cards

Cada card de personagem exibe:
- **Imagem** do personagem
- **Nome**
- **Status** (Vivo/Morto/Desconhecido) com badge colorida
- **Espécie**
- **Tipo** (quando disponível)
- **Gênero**
- **Origem**
- **Localização atual**

Ao clicar no card, um alerta exibe informações detalhadas incluindo número de aparições em episódios.

## 🚀 Como Executar o Projeto

### Opção 1: Abrir Diretamente no Navegador

1. Baixe todos os arquivos do projeto
2. Abra o arquivo `index.html` em qualquer navegador moderno
3. Pronto! O site está funcionando

### Opção 2: Usando um Servidor Local

Para uma melhor experiência (recomendado):

```bash
# Se você tem Python instalado:
python -m http.server 8000

# Ou usando Node.js com npx:
npx serve

# Ou usando PHP:
php -S localhost:8000
```

Depois acesse: `http://localhost:8000`

## 📁 Estrutura de Arquivos

```
📦 Projeto Rick and Morty
├── 📄 index.html      # Estrutura HTML da página
├── 🎨 style.css       # Estilização e design
├── 📜 script.js       # Lógica e consumo da API
└── 📖 README.md       # Documentação
```

## 🔧 Tecnologias Utilizadas

- **HTML5**: Estrutura semântica e acessível
- **CSS3**: Estilização avançada com:
  - Flexbox e Grid Layout
  - Animações e transições
  - Media queries para responsividade
  - Variáveis CSS customizadas
  - Gradientes e sombras
- **JavaScript (ES6+)**: Lógica do projeto com:
  - Fetch API para requisições HTTP
  - Async/Await para código assíncrono
  - Manipulação do DOM
  - Event listeners
  - Funções de debounce para otimização
  - Template literals

## 🌐 API Utilizada

**Rick and Morty API**: https://rickandmortyapi.com/

- **Endpoint principal**: `https://rickandmortyapi.com/api/character`
- **Documentação**: https://rickandmortyapi.com/documentation
- **Gratuita**: Não requer cadastro ou token de acesso
- **Paginação**: Retorna 20 personagens por página
- **Total**: 826+ personagens disponíveis

### Exemplo de resposta da API:

```json
{
  "info": {
    "count": 826,
    "pages": 42,
    "next": "https://rickandmortyapi.com/api/character?page=2",
    "prev": null
  },
  "results": [
    {
      "id": 1,
      "name": "Rick Sanchez",
      "status": "Alive",
      "species": "Human",
      "type": "",
      "gender": "Male",
      "origin": {
        "name": "Earth (C-137)",
        "url": "https://rickandmortyapi.com/api/location/1"
      },
      "location": {
        "name": "Citadel of Ricks",
        "url": "https://rickandmortyapi.com/api/location/3"
      },
      "image": "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
      "episode": [...],
      "url": "https://rickandmortyapi.com/api/character/1",
      "created": "2017-11-04T18:48:46.250Z"
    }
  ]
}
```

## 🎯 Recursos Implementados

### JavaScript - Funcionalidades

1. **Fetch da API**: Requisições assíncronas com tratamento de erros
2. **Renderização Dinâmica**: Cards criados 100% via JavaScript
3. **Sistema de Filtros**: Busca e filtros funcionais
4. **Paginação Inteligente**: Navegação otimizada entre páginas
5. **Debounce**: Otimização de performance na busca
6. **Loading States**: Feedback visual durante carregamento
7. **Error Handling**: Tratamento robusto de erros
8. **Event Delegation**: Gerenciamento eficiente de eventos

### CSS - Design

1. **Layout Responsivo**: Grid e Flexbox
2. **Animações**: Transições suaves e loading spinner
3. **Variáveis CSS**: Tema consistente e manutenível
4. **Mobile First**: Design adaptativo
5. **Hover Effects**: Interatividade visual
6. **Gradientes**: Background temático
7. **Sombras**: Profundidade e hierarquia visual

## 🎮 Easter Egg

O projeto inclui um easter egg! Tente digitar o famoso **Konami Code** enquanto navega:

```
↑ ↑ ↓ ↓ ← → ← → B A
```

## 📱 Responsividade

O site é totalmente responsivo e se adapta a:

- 📱 **Mobile**: < 480px
- 📱 **Tablet**: 481px - 768px
- 💻 **Desktop**: > 769px

## 🎨 Paleta de Cores

```css
--color-primary: #00b5cc    /* Azul Rick */
--color-secondary: #97ce4c   /* Verde portal */
--color-morty: #f0e14a       /* Amarelo Morty */
--color-alive: #55cc44       /* Verde vivo */
--color-dead: #d63d2e        /* Vermelho morto */
--color-unknown: #9e9e9e     /* Cinza desconhecido */
```

## 🔍 Funcionalidades de Busca e Filtro

### Busca por Nome
- Busca em tempo real (com debounce de 300ms)
- Case insensitive
- Busca enquanto digita

### Filtros
- **Status**: Vivo, Morto, Desconhecido
- **Espécie**: Humano, Alienígena, Robô, Humanoide
- Filtros combinados (busca + status + espécie)
- Botão para limpar todos os filtros

## 📊 Performance

- **Lazy Loading**: Imagens carregadas sob demanda
- **Debounce**: Otimização de requisições na busca
- **Fetch API**: Requisições assíncronas eficientes
- **CSS otimizado**: Transições com GPU acceleration

## 🌟 Diferenciais do Projeto

1. ✅ **Código Limpo**: Funções bem organizadas e comentadas
2. ✅ **Sem Frameworks**: JavaScript puro (Vanilla JS)
3. ✅ **Design Profissional**: UI/UX moderna e atraente
4. ✅ **Totalmente Funcional**: Todas as features implementadas
5. ✅ **Responsivo**: Funciona em qualquer dispositivo
6. ✅ **Documentação**: README completo e código comentado
7. ✅ **Easter Eggs**: Detalhes divertidos para os fãs

## 🐛 Tratamento de Erros

O projeto inclui tratamento completo de erros:

- Mensagens amigáveis ao usuário
- Botão de retry em caso de falha
- Loading states apropriados
- Console logs para debug

## 📝 Observações

- **API Gratuita**: Não requer autenticação
- **Limite de Requisições**: A API é pública e não possui limite documentado
- **CORS**: A API permite requisições de qualquer origem
- **Cache**: Considere implementar cache local para melhor performance

## 🎓 Finalidade Acadêmica

Este projeto foi desenvolvido como trabalho acadêmico, demonstrando:
- Consumo de APIs REST
- Manipulação do DOM
- Design responsivo
- Boas práticas de programação
- HTML semântico
- CSS moderno
- JavaScript assíncrono

## 💡 Possíveis Melhorias Futuras

- [ ] Implementar modo escuro/claro
- [ ] Adicionar mais filtros (gênero, origem)
- [ ] Sistema de favoritos com LocalStorage
- [ ] Modal com detalhes completos do personagem
- [ ] Busca avançada com múltiplos parâmetros
- [ ] Integração com endpoint de episódios
- [ ] PWA (Progressive Web App)
- [ ] Animações mais elaboradas

## 👨‍💻 Autor

Desenvolvido como projeto acadêmico - Trabalho de Faculdade

## 📄 Licença

Este é um projeto educacional. A API Rick and Morty é de propriedade de seus respectivos criadores.

---

**Wubba Lubba Dub Dub!** 🚀✨



#   j a v a - l a b - a p i - c e p  
 