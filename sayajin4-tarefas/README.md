# API de Tarefas (Spring Boot + JPA + H2)
Rodar: `mvn spring-boot:run` (ou Run na IDE em `TarefasApplication`).
```
curl -X POST localhost:8080/tarefas -H "Content-Type: application/json" -d '{"titulo":"Estudar","descricao":"Spring","prioridade":3}'
curl localhost:8080/tarefas
curl localhost:8080/tarefas/1
curl -X PUT localhost:8080/tarefas/1/concluir
curl -X DELETE localhost:8080/tarefas/1
```
Camadas: Controller → Service → Repository (injeção por construtor). Prioridade validada de 1 a 5 (400 se fora); id inexistente retorna 404.
