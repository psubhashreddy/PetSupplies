# Pet Supplies Web Shop

Pet Supplies is a legacy Java EE web application split into reusable core,
customer, and administration modules.

## Modules

- `webshop/web-shop-core`: JPA entities, DAOs, EJB services, and shared utilities
- `webshop/web-shop-user`: customer-facing JSF application
- `webshop/web-shop-admin`: administrator-facing JSF application

## Technology

- Java 17
- Java EE 8 APIs
- JSF 2.x / CDI
- JPA / Hibernate
- PrimeFaces 12
- Apache Commons Lang 3
- Maven

## Build

Install Java 17 and Maven 3.9 or newer, then run:

```powershell
cd webshop
mvn clean verify
```

Build the application with Maven:

```powershell
mvn clean package
```

Deploy `webshop/web-shop-user/target/web-shop-user.war` and
`webshop/web-shop-admin/target/web-shop-admin.war` to a Java EE 8-compatible
application server such as JBoss/WildFly.

The application expects a JTA datasource named `java:jboss/datasources/ExampleDS`
and the H2/Hibernate configuration in
`webshop/web-shop-core/src/main/resources/META-INF/persistence.xml`.

## Database setup

Run the SQL scripts in the core module, in this order:

1. `webshop/web-shop-core/src/main/resources/dbscripts/create.sql`
2. `webshop/web-shop-core/src/main/resources/dbscripts/insert.sql`

Use `drop.sql` when an existing development database must be recreated.

## Security

- Runtime dependencies are pinned to maintained releases.
- Maven repositories use HTTPS.
- JSF production mode is enabled in both web applications.
- Protected pages use no-cache response headers and security headers.
- Authentication rotates the HTTP session and invalidates the previous session.
- Passwords must not be logged or exposed in application messages.

For production deployments, serve the application over HTTPS and configure
`Secure`, `HttpOnly`, and `SameSite` session-cookie attributes on the application
server. Replace demo credentials and seed data before deployment.
