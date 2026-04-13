# 💰 Financas App — Atividade 2

Aplicativo Android nativo desenvolvido em **Kotlin + Jetpack Compose** para controle financeiro pessoal: ganhos, gastos e sonhos/metas financeiras com persistência local.

---

## 📱 Capturas de tela

> _Compile e execute o projeto para visualizar as telas._

| Home | Ganhos | Gastos | Sonhos |
|------|--------|--------|--------|
| Saldo + estatísticas + gráfico | Cadastro e histórico de receitas | Cadastro e histórico de despesas | Metas com barra de progresso |

---

## ✨ Funcionalidades

### 🏠 Home
- Exibe o **saldo atual** em tempo real (ganhos − gastos), com gradiente visual indicando saúde financeira (verde = positivo, vermelho = negativo)
- Cards de estatísticas: total de ganhos, total de gastos e quantidade de sonhos ativos
- **Gráfico comparativo** Ganhos × Gastos com barras proporcionais
- Botões de acesso rápido às demais telas
- Botão de atualização manual dos dados

### 📈 Ganhos
- Cadastro de receitas com **valor, descrição, mês e ano**
- **Edição** de lançamentos existentes (formulário pré-preenchido, rolagem automática ao topo)
- **Exclusão** de lançamentos
- Total do mês atual exibido no banner da tela
- **Gráfico de barras animado** por mês do ano selecionado (dropdown de ano)
- Mensagens de erro e sucesso com feedback visual em cards coloridos
- Estado vazio com orientação ao usuário

### 📉 Gastos
- Todas as funcionalidades de Ganhos, porém para despesas
- Tema visual vermelho para diferenciação imediata
- Gráfico de barras mensais em vermelho
- Edição e exclusão com rolagem automática ao topo

### 🌟 Sonhos
- Cadastro de **metas financeiras** com nome, valor objetivo, mês e ano-alvo
- **Barra de progresso animada** (0–100 %) calculada sobre o saldo atual
- Percentual numérico de progresso exibido ao lado da barra
- Indicador de **valor que ainda falta** para atingir o objetivo
- **Estimativa de tempo** em meses para alcançar a meta
- **Status colorido** com chip:
  - ✅ Atingível — saldo ≥ objetivo
  - 📈 Parcialmente atingível — saldo > 0
  - ❌ Não atingível — saldo negativo ou zerado
- Exclusão de sonhos com mensagem de confirmação

---

## 🏗️ Arquitetura

O projeto segue o padrão **MVVM (Model-View-ViewModel)** com separação de camadas:

```
┌──────────────────────────────────────┐
│            UI (Compose)              │
│  HomeScreen / GanhosScreen /         │
│  GastosScreen / SonhosScreen         │
└──────────────┬───────────────────────┘
               │ UiState + Events
┌──────────────▼───────────────────────┐
│           ViewModel                  │
│  HomeViewModel / GanhosViewModel /   │
│  GastosViewModel / SonhosViewModel   │
└──────────────┬───────────────────────┘
               │ Repository interface
┌──────────────▼───────────────────────┐
│         Repository                   │
│  FinanceRepository (interface)       │
│  FinanceRepositoryImpl               │
└──────────────┬───────────────────────┘
               │ DAO (Room)
┌──────────────▼───────────────────────┐
│         Data Layer                   │
│  FinanceDatabase (Room)              │
│  FinanceDao                          │
│  EntryEntity / DreamEntity           │
└──────────────────────────────────────┘
```

### Padrão de UiState + Events

Cada tela possui seu próprio:
- **UiState** — `data class` imutável com todo o estado da UI
- **Event** — `sealed class` com todos os eventos possíveis do usuário
- **ViewModel** — consome `Flow` do repositório e transforma em `StateFlow<UiState>`

---

## 🛠️ Tecnologias e Bibliotecas

| Tecnologia | Versão | Finalidade |
|---|---|---|
| Kotlin | 2.x | Linguagem principal |
| Jetpack Compose | BOM 2025.x | UI declarativa |
| Material3 | Incluído no Compose BOM | Design system |
| Navigation Compose | 2.x | Navegação entre telas |
| ViewModel + StateFlow | Lifecycle 2.x | Gerenciamento de estado |
| Room | 2.x | Persistência local (SQLite) |
| KSP | 2.x | Processamento de anotações (Room) |
| Coroutines | 1.x | Operações assíncronas |

---

## 📁 Estrutura do Projeto

```
app/src/main/
├── AndroidManifest.xml
└── java/com/example/financasapp/
    │
    ├── MainActivity.kt              # Entry point; instancia repositório e ViewModels
    │
    ├── data/
    │   ├── local/
    │   │   ├── FinanceDatabase.kt   # Instância singleton do Room
    │   │   ├── FinanceDao.kt        # Queries SQL via Room DAO
    │   │   └── Converters.kt        # TypeConverters do Room
    │   ├── model/
    │   │   ├── Income.kt            # Modelo de domínio — receita
    │   │   ├── Expense.kt           # Modelo de domínio — despesa
    │   │   ├── Dream.kt             # Modelo de domínio — sonho/meta
    │   │   ├── EntryEntity.kt       # Entidade Room (receitas e despesas)
    │   │   ├── DreamEntity.kt       # Entidade Room (sonhos)
    │   │   └── EntryType.kt         # Enum: INCOME | EXPENSE
    │   └── repository/
    │       ├── FinanceRepository.kt     # Interface do repositório
    │       └── FinanceRepositoryImpl.kt # Implementação com Room
    │
    ├── navigation/
    │   ├── AppDestination.kt        # Rotas e ícones da BottomNavigationBar
    │   └── FinanceApp.kt            # NavHost + Scaffold + BottomBar
    │
    ├── ui/
    │   ├── components/
    │   │   ├── BalanceCard.kt       # Card de saldo com gradiente
    │   │   └── FinanceFormatters.kt # Formatação de moeda, data e input
    │   ├── home/
    │   │   └── HomeScreen.kt        # Tela principal com resumo financeiro
    │   ├── ganhos/
    │   │   └── GanhosScreen.kt      # Tela de receitas (CRUD + gráfico)
    │   ├── gastos/
    │   │   └── GastosScreen.kt      # Tela de despesas (CRUD + gráfico)
    │   ├── sonhos/
    │   │   └── SonhosScreen.kt      # Tela de metas financeiras
    │   └── theme/
    │       ├── Color.kt             # Paleta de cores e gradientes
    │       ├── Theme.kt             # MaterialTheme claro/escuro
    │       └── Type.kt              # Hierarquia tipográfica completa
    │
    └── viewmodel/
        ├── FinanceViewModelFactory.kt  # Factory para injeção manual do repositório
        ├── HomeViewModel.kt            # Estado e lógica da Home
        ├── GanhosViewModel.kt          # Estado e lógica de Ganhos
        ├── GastosViewModel.kt          # Estado e lógica de Gastos
        └── SonhosViewModel.kt          # Estado e lógica de Sonhos
```

---

## 🔄 Fluxo de Dados

```
Room DB ──► FinanceDao ──► FinanceRepositoryImpl
                                    │
                            observeIncomes()   ← Flow<List<Income>>
                            observeExpenses()  ← Flow<List<Expense>>
                            observeDreams()    ← Flow<List<Dream>>
                                    │
                              ViewModel.init { collect }
                                    │
                          _uiState.update { ... }  ← StateFlow<UiState>
                                    │
                      collectAsStateWithLifecycle()
                                    │
                              Composable Screen
                                    │
                        onEvent(XyzEvent.Save)
                                    │
                          ViewModel.save() ──► repository.upsert()
```

---

## ⚙️ Formatação Monetária

O app suporta múltiplos formatos de entrada numérica (veja `FinanceFormatters.kt`):

| Entrada do usuário | Valor interpretado |
|---|---|
| `3.000,21` | R$ 3.000,21 |
| `3000,21` | R$ 3.000,21 |
| `3000.21` | R$ 3.000,21 |
| `3.000` | R$ 3.000,00 |
| `3000` | R$ 3.000,00 |

---

## 🎨 Design System

- **Tema:** Material 3 com suporte a modo claro e escuro
- **Paleta:**
  - 🟢 Verde Esmeralda — ganhos e saldo positivo
  - 🔴 Vermelho — gastos e saldo negativo
  - 🔵 Índigo — sonhos e metas
  - ⬛ Azul-cinza escuro — banner da Home
- **Banners:** gradiente linear no topo de cada tela com identidade de cor própria
- **Cards de lista:** barra lateral colorida (5 dp) indicando categoria
- **Estados vazios:** card ilustrativo com ícone e texto orientativo
- **Mensagens:** cards coloridos para erro (vermelho) e sucesso (cor da tela)

---

## 🚀 Como Executar

### Pré-requisitos
- **Android Studio** Meerkat (2024.3) ou superior
- **JDK 11+**
- **Android SDK** API 24+ (mínimo) / API 36 (compilação)
- Emulador ou dispositivo físico Android

### Passos

```bash
# 1. Clone o repositório
git clone <url-do-repositorio>
cd Android-Turma-2-Atividade-2

# 2. Abra no Android Studio
# File > Open > selecione a pasta do projeto

# 3. Aguarde a sincronização do Gradle

# 4. Execute
# Run > Run 'app'  (Shift + F10)
```

> **Nota:** O arquivo `local.properties` é gerado automaticamente pelo Android Studio com o caminho do SDK. Não é necessário criá-lo manualmente.

---

## 📦 Configuração do Build

```
minSdk     : 24  (Android 7.0 Nougat)
targetSdk  : 36  (Android 16)
compileSdk : 36
versionCode: 1
versionName: "1.0"
```

---

## 🧪 Testes

| Tipo | Localização | Descrição |
|---|---|---|
| Unit Test | `src/test/` | `ExampleUnitTest.kt` — base para testes unitários |
| Instrumented Test | `src/androidTest/` | `ExampleInstrumentedTest.kt` — base para testes de UI |

```bash
# Rodar testes unitários
./gradlew test

# Rodar testes instrumentados (requer dispositivo/emulador)
./gradlew connectedAndroidTest
```

---

## 👤 Autor

Desenvolvido como **Atividade 2** do curso de desenvolvimento Android.

---

## 📄 Licença

Este projeto é de uso acadêmico. Todos os direitos reservados ao autor.
