# Database setup

1. Install MySQL Server 8 and MySQL Workbench.
2. Start the local MySQL server and connect in Workbench.
3. Open `create_database.sql` and execute it.
4. Start RentFlow once. Hibernate creates the tables from the JPA entities.
5. Optionally execute `insert_sample_data.sql`. The application also seeds three vehicles when the vehicle table is empty.
6. Configure credentials with environment variables `DB_USERNAME` and `DB_PASSWORD`. The default local username is `root`; the default password is blank and should be changed to match your own MySQL setup.

The database server is not bundled in this ZIP. `create_database.sql` creates the database and five application tables; Hibernate is configured to update mappings at startup. Keep SQL and entity mappings aligned when you modify the project.
