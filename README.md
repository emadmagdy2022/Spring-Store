# 🚀 Spring Store API - Portfolio Project

<div align="left">

**A Hands-On Spring Boot REST API Project for Your Learning Portfolio**

*Built with: Spring Boot 3.4, Spring Data JPA, MySQL*

📝 Based on "Spring Boot Building APIs" by Mosh Hamidani
🔗 [Original Course](https://codewithmosh.com/p/spring-boot-building-apis)

</div>

---

**Author: Emad Magdy**  
GitHub: [@EmadMagdy](https://github.com/EmadMagdy)  
Portfolio Project 🚀

<div align="right">
  <a href="https://www.linkedin.com/in/emadmagdy/" target="_blank">Connect on LinkedIn</a>
  | 
  <a href="mailto:emad.magdy@example.com">Contact</a>
</div>

---

## 🎯 What This Project Is For

This is a curated starter project designed to help you **apply what you learn** while building your Spring Boot portfolio. Use this template to practice hands-on development:

- ✅ Building REST APIs with Spring Boot 3.4
- ✅ Using JPA repositories and entity classes
- ✅ Database migrations with Flyway
- ✅ Testing with Spring Test framework

### 🏆 Perfect for Learning Alongside the Course

Clone this repository and code along with [Mosh's "Spring Boot Building APIs" course](https://codewithmosh.com/p/spring-boot-building-apis) to build your portfolio!

```bash
git clone https://github.com/EmadMagdy/spring-api-starter.git
cd spring-api
```

---

## 🏗️ Project Structure

The starter is based on the final project from Part 1 of Mosh's course, but cleaned up and focused on API development:

- **Spring Boot** 3.4.x for REST API structure
- **Spring Data JPA** for database persistence  
- **MySQL** with Flyway for schema migrations
- **Lombok** to reduce boilerplate code
- Comprehensive test suite for hands-on practice

---

## 🚀 Quick Start

### Prerequisites

Before running this project, ensure you have:

- [ ] Java 23+ installed
- [ ] Maven 3.8+ installed  
- [ ] MySQL server running (or Docker)
- [ ] IDE of your choice (IntelliJ IDEA, Eclipse, VS Code)

### Clone & Build

```bash
git clone https://github.com/EmadMagdy/spring-api-starter.git
cd spring-api
mvn clean install
```

### Run the Application

Start the local MySQL database first (Docker Desktop must be running):

```bash
docker compose up -d
```

Then start Spring Boot:

```bash
./mvnw spring-boot:run
```

Flyway creates the schema and inserts two demo users on the first run. The API will be available at `http://localhost:8080`; view them at `http://localhost:8080/users`. The MySQL data is stored in a Docker volume and remains between restarts.

---

## 📚 Course Links

- [Mosh's Spring Boot Building APIs (Part 2)](https://codewithmosh.com/p/spring-boot-building-apis)
- [Mosh's Spring Boot Part 1 (Building Apps)](https://codewithmosh.com/p/spring-boot-building-apps)

---

## 🏬 Project Modules

### Core Entities & Repositories

This project includes foundational entities demonstrating core Spring Data JPA patterns:

| Entity | Description | Purpose |
|--------|-------------|---------|
| User | User accounts and authentication | Register, login, profile management |
| Product | E-commerce product catalog | Manage products in store |
| Category | Product categorization hierarchy | Organize products by category |
| Address | Customer address management | Store shipping/billing addresses |
| Profile | Additional user information | Link social profiles to users |

### REST API Endpoints

The starter is designed to build these core endpoints:

| Base Path | Method | Endpoint | Purpose |
|-----------|--------|----------|---------|
| `/api/users` | CRUD | User management | Register, login, profile management |
| `/api/products` | CRUD | Product catalog | Manage products & categories |
| `/api/profiles` | CRUD | Profile data | Link social profiles to users |

### 🧪 Testing Included

The project comes with a test suite for:

- Entity testing (basic validation)
- Repository layer testing  
- Spring Boot application context tests

---

## 🎯 Learning Outcomes

By completing this project, you'll demonstrate:

1. **REST API Development** - Build RESTful endpoints using Spring MVC
2. **Database Design** - Model entities with proper JPA relationships
3. **Database Migrations** - Use Flyway for production-grade schema management
4. **Testing Practices** - Write tests for entities, repositories, and application context

---

## 🌟 Portfolio Tips

### When Adding to Your Portfolio

1. **Update personal info**:
   - Replace all author sections with your name
   - Add your LinkedIn profile link
   - Update GitHub URL to point to your own repository
   
2. **Customize README.md**:
   - Document your tech stack
   - Add screenshots of running API
   - Include key learnings from the project

3. **Enhance with additional work**:
   - Implement additional features yourself
   - Create a "Learning Log" documenting what you learned
   - Add diagrams of architecture decisions

---

## 📋 Technologies Used

| Technology | Purpose |
|------------|---------|
| Spring Boot | REST framework foundation |
| Java 23+ | Backend language |
| Spring Data JPA | Database persistence layer |
| Flyway | Schema versioning and migrations |
| MySQL | Primary database engine |
| Lombok | Code generation and boilerplate reduction |

---

## 🎓 What You'll Learn

### Spring Boot Essentials

- Setting up a REST API with Spring Boot 3.4
- Using Maven for dependency management
- Creating and configuring the main application class
- Understanding application lifecycle and context

### Spring Data JPA Mastery

- Implementing repository interfaces with method-based queries
- Mapping entities to database tables with proper relationships
- Managing entity-lifecycle operations (save, delete)
- Working with JPA annotations and configurations

### Database & Migrations

- Using Flyway for versioned schema management
- Writing safe migration SQL scripts
- Managing database lifecycle properly

---

*Built with ❤️ for your Spring Boot portfolio | 2026*

<div align="left">
  <i>Last Updated: December 8, 2026</i>
</div>
