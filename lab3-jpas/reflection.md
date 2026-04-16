# Lab 3 Reflection — Dirty Checking

Dirty checking in JPA means that once an entity is loaded and managed by the persistence context, JPA automatically detects changes made to it. In this lab, I demonstrated dirty checking by loading an employee with `em.find()`, changing the title and salary, and not calling any explicit update method. Since the entity was managed, JPA synchronized those changes to the database when the transaction committed. This made the code simpler than writing manual SQL update statements.

Screenshots
![img.png](src/assets/img.png)
![img_1.png](src/assets/img_1.png)
![img.png](src/assets/3.png)
![img_1.png](src/assets/4.png)