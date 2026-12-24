# Spring Store V2

A fresh Spring Boot Maven project copied from Spring Store, using the same MySQL database connection (`store_api` on `localhost:3306`). It keeps the existing Java packages, source code, resources, migrations, and tests.

## IntelliJ IDEA

Open this folder or choose **File → Open** and select `pom.xml`. IntelliJ can import the Maven project and recognize `src/main/java` and `src/test/java` as Java source roots. The Java classes are in `src/main/java/com/spring_store`, with tests in `src/test/java`.

## Run

Start the shared MySQL service if needed:

```bash
docker compose up -d
```

Run the app from this folder:

```bash
./mvnw spring-boot:run
```

The V2 app uses the same database name and credentials as the original project. Avoid starting both app instances simultaneously on the same port unless you change one server port.
