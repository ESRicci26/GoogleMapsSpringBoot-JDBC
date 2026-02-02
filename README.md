# 📍 Google Maps CRUD – Spring Boot JDBC + SQLite

Projeto **Java 11** com **Spring Boot**, **JdbcTemplate**, **Thymeleaf** e **SQLite**, desenvolvido para cadastro e visualização de endereços com integração ao **Google Maps**, incluindo **CEP automático**, **latitude** e **longitude**.

---

## 🛠️ Tecnologias Utilizadas

- ☕ **Java 11**
- 🌱 **Spring Boot**
- 🗄️ **Spring JDBC (JdbcTemplate + RowMapper)**
- 🧩 **Thymeleaf**
- 💾 **SQLite**
- 🎨 **Bootstrap 5**
- 🌍 **APIs externas**
  - ViaCEP
  - AwesomeAPI (Latitude / Longitude)

---

## 📂 Estrutura do Projeto

```
src/main/java
 └── com.javaricci.GoogleMapsSpringBoot
     ├── Controller
     │   └── GoogleMapsController.java
     ├── Model
     │   └── GoogleMaps.java
     ├── Repository
     │   ├── GoogleMapsRepository.java
     │   └── GoogleMapsRowMapper.java
     ├── Service
     │   └── GoogleMapsService.java
     └── GoogleMapsSpringBootApplication.java

src/main/resources
 ├── templates
 │   ├── index.html
 │   ├── form.html
 │   └── map.html
 ├── static/js
 │   └── cepjs.js
 └── application.properties

GOOGLEGPS.DB
```

---

## 🗃️ Estrutura da Tabela (SQLite)

```sql
CREATE TABLE IF NOT EXISTS googlemaps (
    id              INTEGER PRIMARY KEY AUTOINCREMENT,
    nome_cliente    VARCHAR,
    endereco        VARCHAR,
    numero_endereco VARCHAR,
    bairro          VARCHAR,
    cep             VARCHAR,
    cidade          VARCHAR,
    uf              VARCHAR,
    url_endereco    VARCHAR,
    latitude        TEXT,
    longitude       TEXT
);
```

---

## 🚀 Funcionalidades

✔ CRUD completo de endereços  
✔ Busca automática de endereço pelo **CEP (ViaCEP)**  
✔ Geração automática da **URL do Google Maps**  
✔ Captura de **Latitude e Longitude (AwesomeAPI)**  
✔ Interface **responsiva (Bootstrap 5)**  
✔ Compatível com **Java 11**  
✔ Persistência com **SQLite (arquivo local)**  

---

## 🌐 Endpoints Disponíveis

| Método | Endpoint                  | Descrição |
|------|---------------------------|-----------|
| GET  | `/googlemaps`             | Listagem de endereços |
| GET  | `/googlemaps/new`         | Formulário novo |
| POST | `/googlemaps/save`        | Salvar / Atualizar |
| GET  | `/googlemaps/edit/{id}`   | Editar registro |
| GET  | `/googlemaps/delete/{id}` | Excluir registro |

---

## ▶️ Como Executar o Projeto

```bash
mvn spring-boot:run
```

Acesse:
```
http://localhost:8080/googlemaps
```

---

## 👨‍💻 Autor

**Edilson Salvador Ricci**

Projeto para estudo e prática de **Spring Boot + JDBC + SQLite**.
