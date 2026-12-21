---
mapped_pages:
  - https://www.elastic.co/guide/en/elasticsearch/client/java-api-client/current/installation.html
---

# Installation [installation]

Requirements:

* Java 17 or later.
* A JSON object mapping library to allow seamless integration of your application classes with the Elasticsearch API. The Java client has support for [Jackson](https://github.com/FasterXML/jackson) or a [JSON-B](https://github.com/eclipse-ee4j/jsonb-api) library like [Eclipse Yasson](https://github.com/eclipse-ee4j/yasson).

Releases are hosted on [Maven Central](https://search.maven.org/search?q=g:co.elastic.clients). If you are looking for a SNAPSHOT version, the Elastic Maven Snapshot repository is available at [https://snapshots.elastic.co/maven/](https://snapshots.elastic.co/maven/).


## Installation in a Gradle project [gradle]

```groovy subs=true
dependencies {
    implementation 'co.elastic.clients:elasticsearch-java:{{version}}'
}
```


## Installation in a Maven project [maven]

In the `pom.xml` of your project, add the following repository definition and dependencies:

```xml subs=true
<project>
  <dependencies>

    <dependency>
      <groupId>co.elastic.clients</groupId>
      <artifactId>elasticsearch-java</artifactId>
      <version>{{version}}</version>
    </dependency>

  </dependencies>
</project>
```


## HTTP client dependencies [http-client-dependencies]

The Java API Client communicates with {{es}} through an HTTP client, and two implementations are available:

* [Rest5Client](/reference/transport/rest5-client/index.md), the default and recommended implementation, based on the Apache HttpClient 5 library. It is included in the `elasticsearch-java` dependency, so no additional dependency is needed to use it.
* [RestClient](/reference/transport/rest-client/index.md), the legacy implementation, based on the deprecated Apache HttpClient 4 library. Since version 9.0 it is an optional dependency, meaning that it has to be added explicitly to the project.

Refer to [the transport layer documentation](/reference/transport/index.md) for guidance on which implementation to choose.

To use the legacy RestClient, add the following dependency, using the same version as `elasticsearch-java`:

```groovy subs=true
dependencies {
    implementation 'org.elasticsearch.client:elasticsearch-rest-client:{{version}}'
}
```

```xml subs=true
<project>
  <dependencies>

    <dependency>
      <groupId>org.elasticsearch.client</groupId>
      <artifactId>elasticsearch-rest-client</artifactId>
      <version>{{version}}</version>
    </dependency>

  </dependencies>
</project>
```

:::{note}
This is especially relevant when upgrading an application from version 8.x, where the legacy RestClient was the only available HTTP client and was included by default. Applications upgrading to 9.x that keep using the legacy RestClient must add this dependency to keep compiling. Refer to the [9.0.0 release notes](/release-notes/9-0-0.md) for the full list of breaking changes.
:::


## Using the Java module system [java-modules]

:::{note}
Module names are available starting with versions 9.6.1, 9.5.9, and 8.19.27 of the Java API client.
:::

The Java API Client can be used in applications that use the Java Platform Module System. Its jars declare the automatic module names `co.elastic.clients` for `elasticsearch-java` and `co.elastic.clients.rest5_client` for `elasticsearch-rest5-client`.

Automatic modules can't declare their dependencies, so the application's `module-info.java` also has to require the modules that the client needs at runtime:

```java
module my.app {
    requires co.elastic.clients;
    requires jakarta.json; // <1>
    requires com.fasterxml.jackson.databind; // <2>
    requires org.apache.commons.logging;
    requires jdk.net; // <3>

    opens com.example.model to com.fasterxml.jackson.databind; // <4>
}
```

1. The JSON-P API, used to read and write JSON.
2. When using the default Jackson 2 mapper. Use `tools.jackson.databind` with `Jackson3JsonpMapper`. The client only depends on Jackson at runtime, so the application must also declare `com.fasterxml.jackson.core:jackson-databind` (or `tools.jackson.core:jackson-databind`) as a dependency to compile this `requires`.
3. Needed by Apache HttpClient 5, used by `Rest5Client`. Without it, requests never complete.
4. The packages of the application classes that are sent to or read from {{es}}, such as documents, so that Jackson can access them. Use `tools.jackson.databind` with `Jackson3JsonpMapper`. With JSON-B and Eclipse Yasson, export these packages instead, with `exports com.example.model;`.

Alternatively, add these modules when starting the application, with `--add-modules ALL-MODULE-PATH,jdk.net`.

Version 8.19, which uses the legacy `RestClient`, only needs `jakarta.json` and the Jackson module, plus `elasticsearch.rest.client` when the application creates the `RestClient`.

The client depends on `com.google.code.findbugs:jsr305` for its `@Nullable` annotations. If the application also depends on a library that contains the `javax.annotation` package, such as `javax.annotation-api`, it fails to start with a `ResolutionException` about the `javax.annotation` package. In that case, put the `jsr305` jar on the class path instead of the module path.


## If you get ClassNotFoundException: jakarta.json.spi.JsonProvider [class-not-found-jsonprovider]

It may happen that after setting up the dependencies, your application fails with `ClassNotFoundException: jakarta.json.spi.JsonProvider`.

If this happens, you have to explicitly add the `jakarta.json:jakarta.json-api:2.1.3` dependency.

```groovy
dependencies {
    ...
    implementation 'jakarta.json:jakarta.json-api:2.1.3'
}
```

```xml
<project>
  <dependencies>
    ...
    <dependency>
      <groupId>jakarta.json</groupId>
      <artifactId>jakarta.json-api</artifactId>
      <version>2.1.3</version>
    </dependency>

  </dependencies>
</project>
```

**Why is this needed?**

Some frameworks like Spring Boot or Helidon come with their Gradle and Maven plugins or their Maven BOM files to ease development and dependency management. These plugins and BOM define the versions to use for a number of well-known libraries.

One of these libraries can be `jakarta.json:json-api` that defines the standard Java JSON API. In version `1.x` this library used the `javax.json` package, while in version `2.x` it uses the `jakarta.json` package after [the transition from JavaEE to JakartaEE](https://blogs.oracle.com/javamagazine/post/transition-from-java-ee-to-jakarta-ee).

The Java API Client depends on version `2.1.3` of this library, in order to use the newer and future-proof `jakarta.json` package. But some build plugins and BOMs override the Java API Client’s dependency to use version `1.x` in the older `javax.json` namespace, resulting in `ClassNotFoundException: jakarta.json.spi.JsonProvider`.

Adding the correct version as top-level project dependency solves the problem.
