# 🚀 Building Your Spring Boot Portfolio with This Project

---

## **How to Use This Project for Your Portfolio**

This starter project is based on Mosh's "Spring Boot Building APIs" course and has been customized to help you build a hands-on portfolio project. Follow these steps to make this truly yours!

---

## 📋 Quick Setup & Customization Checklist

### ✅ **Step 1: Update Personal Information**

#### A. Update GitHub Repository
```bash
# Create your repository on GitHub first
# Then rename the cloned folder or change the URL
cd spring-api
mv git_url YOUR_GITHUB_USERNAME/spring-api-starter.git
```

Update in `pom.xml`:
- Replace `<github.username.YOUR_GITHUB_USERNAME>` with your actual GitHub username
- Update the developer section: name, email, LinkedIn URL
- Set the correct GitHub connection URLs

#### B. Update Configuration Files

1. **pom.xml**:
   - Update developer info (see above)
   - Change database credentials to yours

2. **application.yaml**:
   - Change database username and password
   - Set your application name if needed

### ✅ **Step 2: Customize Your README**

Create a new `README.md` for your repository with these sections:

```markdown
# [Your Project Name] - Spring Boot Portfolio Project

**Author: Your Name**  
**GitHub:** [@your-github-username](https://github.com/your-github-username)  
**LinkedIn:** [Link to your profile](https://linkedin.com/in/your-profile)

## 📝 Project Description
<div>
A REST API built with Spring Boot that demonstrates my understanding of:
</div>

## 🎯 Key Learning Outcomes
| Skill | What I Learned |
|-------|----------------|
| Spring Boot 3.4 | Creating REST endpoints with controllers |
| JPA & Hibernate | Entity mapping and database relationships |
| Flyway | Managing database schema migrations |
| Maven | Building dependency chains |
| Testing | Writing unit tests for services |

## 🏆 Technologies Used
- Java 21+ / 23
- Spring Boot 3.4.x
- Spring Data JPA
- MySQL (or PostgreSQL)
- Flyway for migrations
- Lombok for code generation