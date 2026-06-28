# Ciphers

Projeto para a disciplina de Redes de Computadores II do curso de Engenharia de
Computação feito em 2019 que realiza codificação e decodificação utilizando os
algoritmos **Caesar**, **SDES** e **XOR**.

A aplicação é uma interface gráfica (Kotlin + TornadoFX/JavaFX) que carrega uma
imagem e aplica os algoritmos de cifra sobre os canais de cor de cada pixel.

## Pré-requisitos

- **JDK 17 ou superior** (testado no JDK 21).
- **Maven 3.6+**.

## Como buildar

```powershell
.\build.ps1
```

ou, diretamente com o Maven:

```bash
mvn clean package
```

## Como rodar

```powershell
.\build.ps1 -Run
```

ou, diretamente com o Maven:

```bash
mvn javafx:run
```

## Como usar

1. Clique em **Change** e selecione uma imagem (`.png`, `.jpg`, `.bmp`, `.gif`).
2. Clique em **Caesar**, **XOR** ou **S-DES** para codificar a imagem.
3. Clique no mesmo botão novamente para decodificar.