# Especificação do Simulador do Cubo Mágico

## Visão Geral do Projeto
Este repositório contém um simulador simples do Cubo de Rubik com saída gráfica para dispositivos Java Desktop e Android.

O núcleo da aplicação é implementado em Java puro, permitindo compartilhar o mesmo motor entre plataformas. O mecanismo de renderização utiliza **libGDX**, que fornece uma única API funcional tanto no LWJGL/OpenGL (desktop) quanto no OpenGL ES (Android).

## Arquitetura
```
├─ core          ← Lógica pura em Java – modelo do cubo, algoritmos e utilitários.
│   ├─ model     ← Representação do estado do cubo: seis faces × nove adesivos.
│   ├─ algo      ← Movimentos básicos, gerador de scramble, solucionador trivial.
│   └─ util      ← Classes auxiliares pequenas.
├─ desktop       ← Lançador libGDX Desktop (Java)
└─ android       ← Módulo aplicativo Android (Gradle)
```

### Módulo Core
- **Cube** – Estado imutável do cubo.
- **Move** – 12 rotações básicas mais inversas.
- **Scrambler** – Gera scrambles aleatórios (≤20 movimentos).
- **Solver** – Implementação simples BFS/IDA* para demonstração.

### Camada de Renderização (comum)
`CubeRenderer` é uma abstração fina dentro do `core`. Recebe um contexto drawable libGDX e renderiza:
- Cubo sólido ou em wireframe com texturas por face.
- Estado de animação: eixo de rotação e interpolação.

Os módulos desktop/Android fornecem implementações concretas via os `ShapeRenderer` / `ModelBatch` do libGDX.

### Tratamento de Entrada
| Plataforma | Interação | Implementação |
|------------|-----------|---------------|
| Desktop    | Arrasto do mouse – rotação do cubo inteiro; clique em face para rodar camada | Java `InputProcessor`, conversão de coordenadas |
| Android    | Touch/pinch‑drag – rotação do cubo inteiro; toque + arrasto ao longo de um normal de face | libGDX `InputAdapter` & Android `GestureDetector` |

## Requisitos Funcionais
- Visualização 3D do cubo.
- Usuário pode girar qualquer face horário ou anti‑horário arrastando/tocando.
- Rotação global via arrasto de fundo.
- Botão scramble e display opcional passo a passo da solução.
- Exportação / importação de estado em JSON.

## Requisitos Não Funcionais
- Multiplataforma, funciona no JDK 11+ e nas versões recentes do Android (API 21+).
- Animação suave: ≥60 fps nos dispositivos alvo.
- Design modular que permita expandidos futuros sem alterações de UI.

## Build & Test
```bash
# Executar aplicação desktop
./gradlew desktop:run
# Montar bundle debug Android
./gradlew android:assembleDebug
# Testes unitários (somente core)
./gradlew test
```

## Problemas Conhecidos / Trabalho Futuro
- Solver é simples e pode levar vários segundos em scrambles longos.
- Nenhum recurso multiplayer ou online ainda.
- Interações baseadas em física (fricção, momentum) não implementados – podem ser adicionados no futuro.
