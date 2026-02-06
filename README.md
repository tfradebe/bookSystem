Docker must be available

Open terminal in root project folder

run: docker compose up  // initialize db and create database book_service

run application 
- fly migration tool will create table books

endpoints
GetBook
http://localhost:8085/books/5

GetBooks
http://localhost:8085/books

UpdateBooks
http://localhost:8085/books/update/2
{
"author": "Author",
"id": 2,
"isbn": "0.2852995705865031",
"title": "Test title 2"
}

CreateBook
http://localhost:8085/books
{
"title": "Test title",
"author": "Author"
}

//