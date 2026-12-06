# AES File Encryption Tool

A Java application that encrypts and decrypts text files using **AES-256**. The user chooses an action from a menu and enters a file name. Encryption creates a new random key for each file and shows it on screen. Decryption asks for that same key to recover the original content.

## Features

- Encrypts any text file with a newly generated 256-bit AES key
- Decrypts `.encrypted` files using the Base64 key shown during encryption
- Saves encrypted output as Base64 text
- Validates input: rejects empty file names, missing files, wrong file extensions and invalid menu choices
- Shows a clear message for each kind of error (bad key, wrong key, file read/write problem) and returns to the menu instead of crashing

## Requirements

- No external libraries. The tool uses only the standard `javax.crypto` and `java.nio` APIs.

## Project Structure

```
CA2/
├── Main.java      # Entry point: menu loop, encryption and decryption workflows
├── AESUtil.java   # Key generation, encrypt/decrypt, key <-> Base64 conversion
├── FileUtil.java  # Reading and writing text files
└── MenuUtil.java  # Menu display, user input, shared Scanner
```

## Usage

```
----------------------------------------------------------------
Encryption Menu
----------------------------------------------------------------
Please choose from one of the following menu options:
1. Encrypt a File
2. Decrypt a File
3. Quit the application
----------------------------------------------------------------
```

### 1. Encrypt a file

1. Choose option `1`.
2. Enter the file name, for example `notes.txt`.
3. The program creates `notes.txt.encrypted` and prints the key:

### 2. Decrypt a file

1. Choose option `2`.
2. Enter the encrypted file name. It must end in `.encrypted`, for example `notes.txt.encrypted`.
3. Paste the key that was shown during encryption.
4. The program creates `notes.txt.encrypted.decrypted` containing the original text.

### 3. Quit

Choose option `3` to exit.

## Author

Jing Yeng Chew (Gary) — BSc (Hons) Computing in Software Development, Dundalk Institute of Technology
