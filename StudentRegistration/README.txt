STUDENT REGISTRATION SYSTEM
===========================

Technology:
- Java 17
- Maven
- Jakarta Servlet 6.1
- Apache Tomcat 11

Requirements:
1. JDK 17 or newer
2. Maven installed and available on PATH
3. Apache Tomcat 11

Open the StudentRegistration folder in VS Code.

Build:
    mvn clean package

The WAR file will be created at:
    target/StudentRegistration.war

Deploy:
1. Copy target/StudentRegistration.war into:
   C:\Program Files\Apache Software Foundation\Tomcat 11.0\webapps\
2. Start Tomcat.
3. Open:
   http://localhost:8080/StudentRegistration/

The form submits student details to the /register Java Servlet.
This starter project displays the submitted details; it does not save them
to a database.
