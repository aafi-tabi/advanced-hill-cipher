# Advanced Hill Cipher (Java)

🚧 **Work in progress:** the core encryption and decryption work, and I plan to add a front end.

Text encryption and decryption using a 4×4 involutory (self-inverse) key matrix over mod 256.

## Features
- Key matrix built from a 5-character ASCII password
- UTF-8 support, including Urdu and emoji
- Block padding and Base64 output
- Input validation and error messages

## Usage
```java
String encrypted = AdvancedHillCipher.encrypt("hello", "Hello"); // qXATj6ttg40=
String decrypted = AdvancedHillCipher.decrypt(encrypted, "Hello"); // hello
```

## Running
Requires JDK 25. Open in IntelliJ IDEA and run `Main.java`.

## Planned
- A front end for encrypting and decrypting text

## Note
This is a learning project and is not secure for real data.
