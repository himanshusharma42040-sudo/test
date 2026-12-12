# Spring Framework -- Setter Injection, Configuration File & Data Types

## Groot Academy

> **Language:** English + Hindi\
> **Topic:** Spring Core / Spring IoC and Dependency Injection\
> **Based on:** The provided class slides, with step-by-step
> explanations and a working-style example.

------------------------------------------------------------------------

## 1. What is Setter Injection?

### English

Setter Injection is a type of **Dependency Injection (DI)** in Spring.
In this approach, Spring creates an object and supplies its required
dependency by calling the object's **setter method**.

For example: - `Student` is a class. - `Address` is another class. - A
`Student` object needs an `Address` object. - Spring creates both
objects and injects the `Address` object into `Student` through
`setAddress()`.

### हिंदी

Setter Injection, Spring में Dependency Injection का एक तरीका है। इसमें
Spring object बनाता है और उसकी dependency को **setter method** के माध्यम से
set करता है।

उदाहरण: - `Student` एक class है। - `Address` दूसरी class है। - `Student` को
`Address` object की जरूरत है। - Spring दोनों objects बनाकर `setAddress()`
method के द्वारा `Address` को `Student` में inject करता है।

### Student class

``` java
public class Student {
    private int id;
    private String name;
    private Address address;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Setter used by Spring to inject the Address dependency
    public void setAddress(Address address) {
        this.address = address;
    }

    public void display() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        address.display();
    }
}
```

### Address class

``` java
public class Address {
    private String street;
    private String city;
    private String state;
    private String country;

    public void setStreet(String street) {
        this.street = street;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void display() {
        System.out.println(street + ", " + city + ", "
                + state + ", " + country);
    }
}
```

**Important / ध्यान दें:** `Student` class में `Address` का reference field
है। `setAddress(Address address)` setter के जरिए Spring इसमें `Address` bean
का object देता है।

------------------------------------------------------------------------

## 2. Configuration File

### English

A Spring configuration file tells the Spring container: 1. Which objects
(beans) should be created. 2. Which class should be used to create each
bean. 3. What values should be assigned to bean properties. 4. Which
bean should be injected as a dependency into another bean.

The slides introduce an XML configuration file, commonly named
`config.xml` or `springconfig.xml`.

### हिंदी

Spring configuration file, Spring Container को बताती है: 1. कौन-कौन से
objects यानी beans बनाने हैं। 2. हर bean किस class से बनेगा। 3. Bean की
properties में कौन-सी values set करनी हैं। 4. एक bean की dependency दूसरे bean
में कैसे inject करनी है।

Slides में XML configuration file दिखाई गई है। इसका नाम `config.xml` या
`springconfig.xml` रख सकते हैं।

### Basic XML configuration structure

``` xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xmlns:context="http://www.springframework.org/schema/context"
       xmlns:p="http://www.springframework.org/schema/p"
       xsi:schemaLocation="
       http://www.springframework.org/schema/beans
       https://www.springframework.org/schema/beans/spring-beans.xsd
       http://www.springframework.org/schema/context
       https://www.springframework.org/schema/context/spring-context.xsd">

</beans>
```

`<beans>` is the root element. Bean declarations are written inside it.

`<beans>` root element है। इसी के अंदर bean declarations लिखते हैं।

### Declaring beans and injecting the dependency

``` xml
<bean id="address" class="com.grootacademy.Address">
    <property name="street" value="Main Road"/>
    <property name="city" value="Jaipur"/>
    <property name="state" value="Rajasthan"/>
    <property name="country" value="India"/>
</bean>

<bean id="student" class="com.grootacademy.Student">
    <property name="id" value="101"/>
    <property name="name" value="Rahul"/>
    <property name="address" ref="address"/>
</bean>
```

**Explanation / समझिए:** - `id="address"` gives the Address bean its
name. - `class="..."` tells Spring which Java class to instantiate. -
`property name="city"` calls `setCity(...)`. - `value` is used for a
simple value such as text or a number. - `ref="address"` refers to
another bean. Spring passes that bean to `setAddress(...)`. -
`property name="address"` therefore performs **Setter Injection**.

हिंदी में: - `id` bean का नाम है। - `class` बताता है कि किस Java class का
object बनाना है। - `property` संबंधित setter method को call करके value set
करता है। - `value` simple value के लिए होता है। - `ref` किसी दूसरे bean को
refer करता है। - `ref="address"` की वजह से Spring `Address` bean को
`Student` के `setAddress()` method में inject करता है।

> Replace `com.grootacademy` with the actual package name used in your
> project.

------------------------------------------------------------------------

## 3. Data Types (Dependencies)

The slides group the types into three categories:

Slides में Data Types / Dependencies को तीन categories में समझाया गया है:

### 3.1 Primitive Data Types

The slide lists:

`byte, short, char, int, float, double, long, boolean`

These are Java's eight primitive data types.

ये Java के आठ primitive data types हैं। इनका उपयोग basic values store करने के
लिए होता है।

  -------------------------------------------------------------------------------
  Type                    Example                         हिंदी में
  ----------------------- ------------------------------- -----------------------
  `byte`                  `byte age = 20;`                छोटा पूर्णांक

  `short`                 `short year = 2026;`            पूर्णांक

  `char`                  `char grade = 'A';`             एक character

  `int`                   `int id = 101;`                 पूर्णांक

  `float`                 `float price = 10.5f;`          दशमलव संख्या

  `double`                `double salary = 25000.75;`     अधिक precision वाली
                                                          दशमलव संख्या

  `long`                  `long population = 1000000L;`   बड़ा पूर्णांक

  `boolean`               `boolean active = true;`        true या false
  -------------------------------------------------------------------------------

**Spring XML example:**

``` xml
<bean id="student" class="com.grootacademy.Student">
    <property name="id" value="101"/>
</bean>
```

Spring converts the configured text value to the property's required
Java type when setting it.

Spring property set करते समय configured text value को property के required
Java type में convert करता है।

### 3.2 Collection Types

The slide lists:

`List, Set, Map and Properties`

Collections are used to store groups of values or key-value pairs.

Collections का उपयोग एक से अधिक values या key-value pairs store करने के लिए
होता है।

  -----------------------------------------------------------------------
  Type                    English explanation     हिंदी में
  ----------------------- ----------------------- -----------------------
  `List`                  Ordered collection; can क्रम में values रखती है;
                          contain duplicate       duplicate हो सकती हैं।
                          values.                 

  `Set`                   Collection of unique    Unique values रखता है।
                          values.                 

  `Map`                   Stores key-value pairs. Key और value के जोड़े रखता
                                                  है।

  `Properties`            Stores string-based     Configuration की string
                          key-value configuration key-value values रखता
                          values.                 है।
  -----------------------------------------------------------------------

Simple Java example:

``` java
List<String> subjects = new ArrayList<>();
subjects.add("Java");
subjects.add("Spring");

Set<String> cities = new HashSet<>();
cities.add("Jaipur");
cities.add("Delhi");

Map<Integer, String> students = new HashMap<>();
students.put(101, "Rahul");

Properties settings = new Properties();
settings.setProperty("language", "Java");
```

### 3.3 Reference Type

The slide describes this as **Other class Object**.

A reference type can refer to an object created from another class. In
our example, `Student` has an `Address` reference.

Reference type किसी दूसरी class के object को refer कर सकता है। हमारे example
में `Student` class के अंदर `Address` का reference है।

``` java
public class Student {
    private Address address;

    public void setAddress(Address address) {
        this.address = address;
    }
}
```

Spring XML:

``` xml
<bean id="address" class="com.grootacademy.Address"/>

<bean id="student" class="com.grootacademy.Student">
    <property name="address" ref="address"/>
</bean>
```

**Remember / याद रखें:** - `value` → simple property value. - `ref` →
another Spring bean/object.

------------------------------------------------------------------------

## 4. Software and Tools Mentioned in the Slides

  Purpose              Software / Tool
  -------------------- ---------------------------------------
  Java IDE             Eclipse / NetBeans / IntelliJ IDEA
  Application server   Tomcat Server
  Database             MySQL
  MySQL GUI tools      SQLyog / MySQL Workbench / phpMyAdmin

हिंदी: - Java code लिखने के लिए Eclipse, NetBeans या IntelliJ IDEA में से कोई
एक IDE। - Web application चलाने के लिए Tomcat Server। - Database के लिए
MySQL। - MySQL को GUI से manage करने के लिए SQLyog, MySQL Workbench या
phpMyAdmin।

*Note: The slide lists these tools. A basic Spring Core setter-injection
example does not itself require a database or Tomcat; those are used
when the project needs them.*

------------------------------------------------------------------------

## 5. Steps to Create the Spring Project

The slides show this sequence:

1.  Create a Maven project.
2.  Add dependencies: `spring-core` and `spring-context`.
3.  Create Java beans / POJO classes.
4.  Create the configuration file, for example `config.xml`.
5.  Configure Setter Injection.
6.  Create the Main class to get the object and use it.

हिंदी में step-by-step:

1.  Maven project बनाइए।
2.  `spring-core` और `spring-context` dependencies add कीजिए।
3.  Java beans यानी POJO classes बनाइए, जैसे `Student` और `Address`।
4.  `config.xml` configuration file बनाइए।
5.  XML में beans और Setter Injection configure कीजिए।
6.  Main class में Spring container से object लेकर उसका उपयोग कीजिए।

### Main class example

``` java
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("config.xml");

        Student student = context.getBean("student", Student.class);
        student.display();
    }
}
```

**What happens here? / यहाँ क्या होता है?**

1.  `ClassPathXmlApplicationContext` loads `config.xml`.
2.  Spring reads the bean definitions.
3.  Spring creates the `Address` and `Student` objects.
4.  Spring sets the Address bean into Student through `setAddress()`.
5.  `getBean()` retrieves the configured Student object.
6.  `display()` uses the injected Address object.

हिंदी: 1. Spring `config.xml` file load करता है। 2. XML से bean definitions
पढ़ता है। 3. `Address` और `Student` objects बनाता है। 4. `setAddress()` के
द्वारा Address object को Student में inject करता है। 5. `getBean()` से
Student object मिलता है। 6. `display()` method injected Address का उपयोग
करता है।

------------------------------------------------------------------------

## 6. Quick Revision

  Term                   Short meaning
  ---------------------- ------------------------------------------------
  Spring Bean            Object managed by the Spring container.
  Dependency             An object or service another class needs.
  Dependency Injection   Supplying a class's dependency from outside.
  Setter Injection       Supplying dependency through a setter method.
  Configuration File     File that describes bean creation and wiring.
  `value`                Sets a simple property value.
  `ref`                  Connects one bean to another bean.
  POJO                   Plain Old Java Object; an ordinary Java class.

### Important interview questions

**Q1. What is Setter Injection?**\
Setter Injection is a DI technique in which Spring supplies a dependency
by calling a setter method.

**हिंदी:** Setter Injection में Spring setter method call करके dependency
inject करता है।

**Q2. What is a Spring bean?**\
An object created and managed by the Spring IoC container.

**हिंदी:** Spring IoC Container द्वारा बनाया और manage किया गया object
Spring Bean कहलाता है।

**Q3. What is the use of `ref` in XML?**\
It refers to another bean so that Spring can inject that bean as a
dependency.

**हिंदी:** `ref` दूसरे bean को refer करता है, ताकि Spring उसे dependency के रूप
में inject कर सके।

**Q4. What is the difference between `value` and `ref`?**\
`value` sets a simple value; `ref` connects to another bean.

**हिंदी:** `value` simple value set करता है, जबकि `ref` दूसरे bean का object
connect करता है।

**Q5. Which method is used for Address injection in this example?**\
`setAddress(Address address)`.

**हिंदी:** इस example में Address inject करने के लिए `setAddress()` method
use होता है।

------------------------------------------------------------------------

## 7. One-Line Summary

**English:** In Spring Setter Injection, the IoC container creates the
required beans and injects one bean into another by calling setter
methods, according to the configuration file.

**हिंदी:** Spring Setter Injection में IoC Container configuration file के
अनुसार beans बनाता है और setter methods के माध्यम से एक bean को दूसरे bean में
inject करता है।

------------------------------------------------------------------------

**Groot Academy -- Spring Framework Notes**
