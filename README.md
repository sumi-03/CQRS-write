# CQRS Write Service

Spring Boot와 Kafka를 활용한 CQRS 실습 프로젝트의 Command 서비스입니다.

책 등록 요청을 MySQL에 저장하고, 저장된 책 정보를 Kafka의 `cqrs-topic`으로 발행합니다.

## 기술 스택

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Apache Kafka

## API

- 책 등록: `POST /cqrs/book`
- 실행 포트: `7001`

## 실행

MySQL과 Kafka를 먼저 실행한 후 애플리케이션을 실행합니다.

`MYSQL_PASSWORD` 환경변수 설정이 필요합니다.

## 관련 프로젝트

- [CQRS Read Service](https://github.com/itggangpae/cqrs_read)
