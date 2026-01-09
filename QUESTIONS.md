# Questions

Here we have 3 questions related to the code base for you to answer. It is not about right or wrong, but more about what's the reasoning behind your decisions.

1. In this code base, we have some different implementation strategies when it comes to database access layer and manipulation. If you would maintain this code base, would you refactor any of those? Why?

**Answer:**
```txt
Yes, I would refactor the database access layer to make it more consistent. 
Currently, the code base mixes different approaches, such as the Active Record pattern (using PanacheEntity directly) and the Repository pattern (using PanacheRepository). 
While both approaches work, mixing them increases cognitive load and makes the code harder to reason about and maintain in the long term.

For a growing code base, I would favor a repository‑based approach, where persistence logic is clearly separated from domain and business logic. 
This improves testability, makes transactional boundaries clearer, and aligns better with clean architecture principles. 
Standardizing on one approach would also make it easier for new developers to understand and contribute to the system.
```
----
2. When it comes to API spec and endpoints handlers, we have an Open API yaml file for the `Warehouse` API from which we generate code, but for the other endpoints - `Product` and `Store` - we just coded directly everything. What would be your thoughts about what are the pros and cons of each approach and what would be your choice?

**Answer:**
```txt
Using an OpenAPI‑driven approach has the advantage of contract‑first development.
It provides a clear and explicit API contract, ensures consistency across services, enables automatic documentation, and makes it easier to generate clients or integrate with other teams.
This is especially valuable for APIs that are public, shared across teams, or part of a larger ecosystem, such as the Warehouse API.

On the other hand, manually coding endpoints offers more flexibility and faster iteration, particularly for smaller or internal APIs like Product and Store.
It reduces upfront overhead and allows developers to evolve the API quickly without constantly updating the specification.

My preferred approach would be a hybrid one: use OpenAPI for core domain APIs or APIs with external consumers, where stability and clear contracts are important, and use manual implementations for simpler or purely internal APIs. 
This balances consistency and documentation with development speed and flexibility. 
```