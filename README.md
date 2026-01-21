# 🎬 Movie Database API

A REST API for managing a relational movie database containing movies, actors and genres

Built with **Spring Boot + Maven + Java Persistence API + SQLite**

Managed with **Postman**

## 📦 Main Features

* Full CRUD (Create, Read, Update, Delete) functionality for all entities
* Search movies by title, genre, actors, release year or ID
* Search actors by name or ID
* Search genres by ID
* Many-to-Many relationships allowing actors and genres to be related to movies
* Force deletion with relationship removal
* Pagination for all entities (10 entities per page by default)
* Data-Transfer-Object based construction to reduce clutter
* Thorough validation and global error handling

## ⚙️ Installation and Running

1. Install **Java 17+** and **Maven**
2. Install a HTTP Client such as **Postman**
3. Clone the repository
4. Go into the movie-api folder and run the program:
   ```bash
   mvn spring-boot:run
   ```
5. If compiling was successful the database will start running at `http://localhost:8080`
6. Open **Postman** and create a Workspace
7. Import `Movie-API.postman_collection.json` into your new workspace
8. Populate the database by running `01-Genres`, `02-Actors`, `03-Movies` in that order
9. Use/modify the HTTP requests imported from the collection file or write new ones

## 🔬 Usage

The Postman Collection includes most usage examples, here are a few use cases:

*`POST {{baseUrl}}/movie-api/movies` Body: 
```JSON
{"title": "Iron Man", "releaseYear": 2008, "duration": 126, "genreIds": [1, 2], "actorIds": [11, 12]}
```

*`GET {{baseUrl}}/movie-api/actors`

*`GET {{baseUrl}}/movie-api/movies?page=1&size=7`

*`PATCH {{baseUrl}}/movie-api/movies/9` Body: 
```JSON
{"actorIds": [11, 12, 1]}
```

*`GET {{baseUrl}}/movie-api/movies/9`

*`DELETE {{baseUrl}}/movie-api/actors/15?force=true`

## 🚩 Reseting the database

Entity ID's are immutable and deleted ID's are not reused by default.

If you want to reset the database:

1. Go to `src/main/resources/application.properties`
2. Replace `spring.jpa.hibernate.ddl-auto=update` with `spring.jpa.hibernate.ddl-auto=create`
3. Re-run the program (`create` will drop the previous database and create an empty one ready to be populated)
4. Undo the changes to `application.properties` if you dont want the database to be reset every time you run it