# NullAway Maven Demo

This is a tiny Maven project showing how [NullAway](https://github.com/uber/NullAway)
catches possible `NullPointerException` bugs during compilation.

It is designed for JDK 17 and uses Maven's forked `javac` mode so Error Prone can
run cleanly with the required JDK module flags.

## Why this version exists

If Error Prone runs through Maven's in-process compiler on JDK 17, you may see:

```text
IllegalAccessError: com.google.errorprone.BaseErrorProneJavaCompiler cannot access
com.sun.tools.javac.api.BasicJavacTask
```

This version fixes that by using:

```xml
<fork>true</fork>
```

and passing the required JVM module flags with:

```text
-J--add-exports=...
-J--add-opens=...
```

## Requirements

- JDK 17
- Maven 3.9+

Check:

```bash
java -version
javac -version
mvn -version
```

## Run the passing build

```bash
mvn clean compile
```

Expected result: the build succeeds.

## See NullAway catch a bug

The intentionally broken implementation is under `src/broken-example/java`.
Compile it with the `broken` profile:

```bash
mvn -Pbroken clean compile
```

Expected result: build fails with a NullAway error similar to:

```text
[NullAway] dereferenced expression name is @Nullable
```

That is expected because the demo intentionally contains this bug:

```java
return name.length();
```

## Fix it yourself

Replace:

```java
return name.length();
```

with:

```java
if (name == null) {
    return 0;
}

return name.length();
```

Then run:

```bash
mvn clean compile
```

## Important config

```xml
<fork>true</fork>
```

```xml
<arg>-Xplugin:ErrorProne -XepDisableAllChecks -Xep:NullAway:ERROR -XepOpt:NullAway:AnnotatedPackages=com.example -XepOpt:NullAway:JSpecifyMode=false</arg>
```

This demo uses `javax.annotation.Nullable` from JSR-305 to keep the setup simple.
