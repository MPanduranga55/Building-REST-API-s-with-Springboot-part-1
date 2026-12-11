In large-scale applications, four types of operations are necessary to manage the application which are known as CRUD operations (i.e., Create, Read, Update, and Delete the data)

In this unit, we'll build a Goodreads application, and write REST APIs to read the data.

1. Goodreads Application
   
Goodreads is a popular website where we can find a lot of books to read. Let's build a similar application where the user can create, read, update and delete a book.

To have cleaner code and for ease of maintenance, programmers divide the code and create different classes to handle different types of responsibilities. 

Basically they are, 

Models: These are the classes that holds the actual data representations.
Services: These consist the business logic.
Controllers: These are the classes that handle all our HTTP requests.
Let's create a Spring Boot project/application and name it goodreads.

2. Creating a Model Class

Model class holds the actual data representations. In our case, Book class is the model that is responsible to create book objects and consists of attributes and methods that are required for a book object.

We create a new file Book.java in the goodreads directory, and write Book class in that file.

Every book consists of an id, name, and an imageUrl. So, let's add these as non-static attributes.

To restrict access to the non-static attributes, let's declare them as private and provide getters and setters to access these attributes.

3. Creating Service and Controller Classes
   
We have to create a service class that holds the logic and a controller class to handle the HTTP requests.

3.1 Creating Service Class

In our case, the service class holds the logic of creating, reading, updating and deleting the books.

Let's create a service class BookService in a new file BookService.java.

In the above code, we have made the hmap as private to restrict the access of the hmap out side the class to avoid unnecessary modifications.

To start with, let's add a constructor and create some sample books,

In the above code, the constructor BookService creates two books whenever it is invoked.   

Now, we have to create a controller class to handle all our HTTP requests.

3.2 Creating Controller Class

Let's create a controller class BookController in a new file BookController.java.

4. Getting Books
   
To get the list of all books, we need to write the logic to get all the books from the hmap.

Let's create an interface for consistency and abstraction across the services. The interface will provide standardized methods for managing books in the service classes to implement.

File: BookRepository.java

We have an interface with an abstract method getBooks(). So, the classes that implement the BookRepository should override and provide implementation to the getBooks() method.

In the BookService class we have to implement the BookRepository interface.

File: BookService.java

In the above code, the HashMap method values() returns a collection of objects of Book class. We have converted it to an ArrayList and returned it.

We have also used a @Override annotation in our code.

Note

In Java, the @Override annotation is used to indicate that a method is intended to override a method in a superclass

It helps ensure the correct method is being overridden and improves code clarity.

Now, our logic for getting all the books in the hmap is ready. So, we have to write a method in our Restcontroller class to handle the HTTP request.

So, let's create a get() method that handles the HTTP GET request to the path as /books and returns the list of all books.

File: BookController.java

5. Getting a Specific Book
   
In the real world, we may find use cases where we want to get data of a specific item. In our case, let's say we want to get the details of a specific book.

To get a specific book, we need to write the logic to get a specific book from the hmap.

Let's update our BookRepository interface with an abstract  method to get a specific book.

File: BookRepository.java

We have added an abstract method getBookById() that takes a bookId as an argument and returns the Book object.

In the BookService class we have to implement the getBookById() method as it is an abstract method.

In the above code, the HashMap method get() returns a single Book object with based on the bookId.

We have also used a @Override annotation in our code.

Now, our logic for a specific book from the hmap is ready. So, we have to write a method in our BookController class to handle the HTTP request.

Let's use /books/{bookId}/ as a path to identify a single book resource, where bookId is a path parameter. For example, in the URL https://example.com/books/1, the bookId is 1.

So, let's create a getBookById() method that handles the HTTP GET request to the path as /books/{bookId} and returns the specified book.

In above code, we have used new annotation called @PathVariable. In Spring Boot, the @PathVariable annotation is used to extract a value from the URL path and bind it to a method parameter

File: BookController.java

6. Handling Exceptions
In Spring Boot we can use the ResponseStatusException to raise an exception. It is used to signal that a request has failed and that a specific HTTP status code should be returned as the response.

In our case, if a book requested is not found the hmap.get(id) returns a null value. So, let's raise a ResponseStatusException when the hmap.get(id) returns a null value.
