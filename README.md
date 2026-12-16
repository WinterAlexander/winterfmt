# winterfmt

Some Java code formatter for someone with very specific preferences. Some say it's best to stick to a popular standard, but I just didn't like the options available for Java.

This formatter works by forking clang-format to avoid limitations of clang-format.

e.g. clang-format does not provide an option to keep the braces {} together when the body of the catch is empty.

```java
try {
    // some code
} catch(Exception ignored) {}
```

Many other patterns impossible to achieve with pure clang-format are achieved here. See tests for examples.

Feel free to make use of this repo as inspiration if you run into the same problem.