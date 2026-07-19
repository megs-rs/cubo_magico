# AGENTS MD

*Todas as comunicações futuras devem ser em português (BR). O raciocínio interno permanece em inglês.*

Este documento contém orientações resumidas para agentes OpenCode que trabalham no repositório do Simulador do Cubo Mágico. Apenas fatos que um agente perderia sem ajuda explícita são listados.

## Construção & Execução
- **Desktop**: `./gradlew desktop:run`
  - Inicia o lançador libGDX Desktop.
- **Android**: `./gradlew android:assembleDebug` e depois instale o APK gerado via Android Studio ou adb.
- **Testes Unitários** (somente core): `./gradlew test`

## Estrutura de Arquivos
```
root
├─ core          ← Lógica do motor; Cube invariante, enum Move.
│   ├─ model
│   ├─ algo
│   └─ util
├─ desktop       ← Módulo lançador Desktop.
└─ android       ← Módulo aplicativo Android.
```
- Todo código específico de plataforma fica em `desktop` e `android`; o core nunca contém APIs nativas.

## Modelos Core
- **Cube**: Imutável, use `cube.rotate(face, direction)` para obter uma nova instância.
- **Move** enum: `UP`, `DOWN`, `LEFT`, `RIGHT`, `FRONT`, `BACK` mais inversos `UP_INV` …

## Renderização
- Renderizadores estão no pacote core; requerem um `application` (libGDX) para fornecer um `ModelBatch` ou `ShapeRenderer`.
- O cubo 3D usa texturas por face carregadas de `core/src/assets/textures/`.

## API de Interação
- Entrada Desktop via libGDX `InputProcessor`, mapeando arrasto do mouse à rotação do cubo.
- Toque Android tratado estendendo `InputAdapter` + `GestureDetector` para pinça / toque.

## Scramble & Solve
- Scrambler gera uma sequência de `Move`s (máx. 20). Armazenado em `scramble.txt` na raiz do projeto para referência rápida.
- Solver usa IDA*; tempo de execução é negligenciável para ≤10 movimentos, mas pode levar segundos para scrambles mais longos.

## Persistência
- Exportação de estado: `Cube.toJson()` devolve JSON com as seis faces.
- Importação via `Cube.fromJson(String json)`.

---
**IMPORTANTE**: O repositório segue um setup Gradle de módulo único (ver settings.gradle). Não crie novos módulos de construção sem atualizar a configuração do Gradle.
