# Singleton Demo — Java 21 + Spring Boot

Projeto de exemplo demonstrando o padrão de projeto **Singleton** seguindo convenções de **Java**, **Spring Boot**, **arquitetura em camadas** e versionamento com **Git (Conventional Commits)**.

## Estrutura do projeto

```text
src/main/java/br/com/giovani/singleton/
├── SingletonApplication.java          # Ponto de entrada Spring Boot
├── controller/
│   └── SingletonController.java       # Endpoint REST GET /api/singleton
├── dto/
│   └── SingletonStatusResponse.java   # Record imutável de resposta
├── service/
│   └── AppInfoService.java            # Bean Singleton gerenciado pelo Spring
└── domain/
    ├── ClassicSingleton.java          # GoF (Initialization-on-Demand Holder)
    └── EnumSingleton.java             # Enum Singleton (Effective Java)
```

## As três abordagens demonstradas

1. **`ClassicSingleton` (GoF — Bill Pugh Holder):**
   - Construtor privado + classe interna estática `Holder`.
   - *Lazy loading* e *thread-safe* sem precisar de `synchronized` em toda chamada.
2. **`EnumSingleton` (Joshua Bloch):**
   - Forma mais simples e segura em Java puro contra concorrência, serialização e *reflection*.
3. **`AppInfoService` (Spring Singleton Bean — recomendado no dia a dia com Spring):**
   - Por padrão, todo bean `@Service`/`@Component` tem escopo `singleton` por `ApplicationContext`.
   - Injeção via construtor com campos `final` e serviço *stateless* (sem estado mutável compartilhado entre threads).

## Como executar

> No Windows, certifique-se de que `JAVA_HOME` aponta para o JDK 21 (ex.: `C:\Program Files\Microsoft\jdk-21.0.10.7-hotspot`).

### Rodar os testes
```powershell
.\mvnw.cmd test
```

### Subir a aplicação
```powershell
.\mvnw.cmd spring-boot:run
```

Depois acesse `http://localhost:8080/api/singleton` mais de uma vez e compare os campos `classicSingletonId`, `enumSingletonId` e `springBeanId` — eles permanecem idênticos entre requisições.

## Fluxo Git e Conventional Commits

Este repositório utiliza mensagens no padrão **Conventional Commits**:

- `chore:` — configuração inicial do projeto
- `feat(escopo):` — nova funcionalidade
- `test(escopo):` — testes unitários e de integração
- `docs:` — documentação

Para inspecionar o histórico:
```bash
git log --oneline
```
