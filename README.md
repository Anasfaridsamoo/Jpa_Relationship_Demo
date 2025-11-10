# Spring Boot JPA Relationships Demo

This is my second "spoke" project, built to demonstrate a deep understanding of JPA relationships. It models a `@OneToMany` and `@ManyToOne` relationship between an `Author` and their `Books`.

## Features

* Demonstrates a `One-to-Many` relationship between `Author` and `Book`.
* Uses `@JoinColumn` to define the foreign key.
* Uses `Response Dto` to prevent infinite loops in the JSON response.

## Technologies Used

* Java / Spring Boot
* Spring Data JPA
* H2 (File-based) Database
* Maven

## API Endpoints

### Author Endpoints

* **Create Author:** `POST /authors`
* **Update Author:** `Put /authors/{authorId}`
* **Get All Authors:** `GET /authors`
* **Get Author by ID (and their books):** `GET /authors/{authorId}`
* **Delete Author:** `Delete /authors/{authorId}`

### Book Endpoints

* **Create Book for an Author:** `POST /authors/{authorId}/books`
* **Get All Books:** `GET /books`
* **Update Book**:** `Put /books/{bookId}`
* **Get Book by ID (and their books):** `GET /books/{bookId}`
* **Delete Book:** `Delete /books/{bookId}`
