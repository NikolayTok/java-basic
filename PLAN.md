# План: Java-бэкенд за 6 месяцев (старт 2026-12-14)

Правило: код пишу сам. ИИ — объяснения и ревью.
Месяц 1: эта папка `java-basics` (чистая Java). С месяца 2: `../iam_service_post_hub` (Post Hub на Spring).

## Месяц 1 — Java руками (дек–янв)
- [ ] ООП: классы, интерфейсы, наследование, `record`, `enum`
- [ ] Коллекции: `List`, `Map`, `Set` — когда что
- [ ] Stream API, `Optional`, лямбды
- [ ] Исключения (checked/unchecked), generics
- [ ] Lombok, `equals`/`hashCode`, иммутабельность
- [ ] Практика синтаксиса: расширенная разминка на сессиях (2–3 метода прошлых уроков с нуля). Codewars — позже, когда синтаксис станет увереннее (решено 2026-12-17)
- [ ] Post Hub: DTO вместо `Map` в контроллере, правильные HTTP-статусы
- **Чекпоинт:** easy/medium задачи без ИИ

## Месяц 2 — Spring Boot + БД
- [ ] IoC/DI, бины, `@Configuration`, профили, properties
- [ ] REST: CRUD постов, валидация, `@RestControllerAdvice`
- [ ] SQL руками: JOIN, GROUP BY, индексы
- [ ] PostgreSQL в Docker (docker-compose)
- [ ] JPA/Hibernate: сущности, связи User–Post, fetch, N+1, `@Transactional`
- [ ] Flyway, MapStruct
- **Чекпоинт:** Post Hub с 3–4 сущностями на Postgres, без ИИ

## Месяц 3 — Kafka + тесты
- [ ] Топики, партиции, ключи, consumer groups, offset'ы
- [ ] `KafkaTemplate`, `@KafkaListener`, retry, DLT, идемпотентность
- [ ] Avro + Schema Registry, эволюция схем
- [ ] JUnit 5, Mockito, `@SpringBootTest`, `@WebMvcTest`, Testcontainers
- [ ] Post Hub: событие «пост создан» → второй сервис (уведомления)
- **Чекпоинт:** 2 сервиса через Kafka, покрыты тестами

## Месяц 4 — Прод-навыки
- [ ] Spring Security + JWT (IAM: регистрация, логин, роли)
- [ ] Dockerfile для сервиса, docker-compose всего стека
- [ ] CI (GitHub Actions / GitLab CI)
- [ ] Логи, Actuator, метрики
- [ ] `RestClient`, таймауты, ретраи
- [ ] На работе: бэкенд-задачи пишу сам, ИИ — только ревью

## Месяц 5 — Глубина
- [ ] Транзакции: propagation, isolation, блокировки
- [ ] Многопоточность, `CompletableFuture`, virtual threads
- [ ] Производительность: планы запросов, пагинация, кэш
- [ ] Паттерны: outbox, SOLID, слои
- [ ] На работе: средние задачи от API до БД и Kafka

## Месяц 6 — Уверенный фулстек
- [ ] Дизайн фичи: контракт API, модель данных, события, ошибки
- [ ] Ревью чужого бэкенд-кода
- [ ] Мок-собеседования: Java, Spring, Kafka, SQL, system design
- [ ] На работе: фича фронт+бэк целиком, презентую на митинге
- **Финал:** прохожу собеседование уровня middle Java
