# 🚗 Parking Management System

Spring Boot 기반 주차 관리 시스템 프로젝트입니다.

---

## 📌 프로젝트 소개

차량 등록, 입차/출차 관리, 주차 요금 계산 기능을 제공하는 웹 프로젝트입니다.

Spring Boot + JPA + Thymeleaf 기반으로 개발했습니다.

---

## 🚀 주요 기능

✅ 차량 등록  
✅ 차량 입차  
✅ 차량 출차  
✅ 현재 주차 차량 조회  
✅ 주차 요금 자동 계산  
✅ Bootstrap 기반 UI

---

## 🛠 기술 스택

| 기술 | 사용 |
|------|------|
| Java | JDK 21+ |
| Spring Boot | 3.x |
| Spring Data JPA | ORM |
| MySQL | Database |
| Thymeleaf | View |
| Bootstrap | UI |

---

## ⚙ 실행 방법

```bash
git clone https://github.com/아이디/parking-system.git
```

application.properties DB 설정 후 실행

```bash
./gradlew bootRun
```

---

## 🌐 접속 주소

```text
http://localhost:8080
```

---

## 📂 프로젝트 구조

```text
src
 ┣ controller
 ┣ service
 ┣ repository
 ┣ entity
 ┣ dto
templates
 ┣ index.html
 ┣ current.html
 ┗ exit-result.html
```