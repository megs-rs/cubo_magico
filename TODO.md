# Tarefas Pendentes

## 1️⃣ Rotação de faces (core)
- Implementar a lógica de transformação do estado do cubo para cada valor de `Move`. A implementação atual só clona o array e não altera o estado.
- Garantir que inversão (`*_INV`) aplique a rotação reversa (90 ° no sentido horário/inverso).
- Criar testes unitários JUnit que verificam:  
  - Uma rotação válida muda exatamente os stickers esperados. \n  - A rotação de `*_INV` devolve o cubo ao estado anterior.

## 2️⃣ Representações adicionais / Persistência
- Adicionar métodos auxiliares em `Cube`:  `toJson()` e `fromJson(String)` para exportação/importação do estado.
- Implementar testes garantindo que conversão‑para‑JSON‑depois‑de‑importa preserve o estado.
- Crie arquivo de exemplo `scramble.txt` na raiz contendo a última sequência gerada pelo `Scrambler`. Atualize‑se sempre que gerar novo scramble (desktop).

## 3️⃣ Integração desktop e 3D
- A aplicação deve renderizar o cubo em 3‑d, utilizando os modelos/texturas do diretório `core/src/assets/`. O código atual desenha apenas um layout 2‑d.
- Após a implementação de rotação correta (ver **Rotação de faces**), atualizar o _launcher_ para usar libGDX 3‑D (`ModelBatch`, `ModelInstance`) em vez de `_ShapeRenderer`.
- Garantir que rotações do usuário via mouse/touch atualizem visualmente as faces, refletindo a mudança no estado.

## 4️⃣ Android (manter estrutura)
- Nenhum código faltante detectado; apenas garantir que a lógica do core esteja pronta e compilável.

---
**Observação de progresso**: todas as tarefas acima são necessárias para completar o simulador. As próximas etapas recomendadas são:
1. Implementar rotação em `Cube` + testes.
2. Implementar exportação/importação JSON + testes.
3. Atualizar desktop para refletir alterações.