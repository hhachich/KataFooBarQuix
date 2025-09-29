# KataFooBarQuix

## Description

KataFooBarQuix est une application Spring Boot qui transforme des nombres selon des règles spécifiques appelées "FooBarQuix".
## Enoncé
Ecrire un algorithme qui transforme un nombre (compris entre 0 et 100) en une chaîne de caractères.
Cet algorithme doit suivre les règles suivantes :
- Si le nombre est divisible par 3 ou s'il contient 3, la chaîne de caractères doit contenir "FOO"
- Si le nombre est divisible par 5 ou s'il contient 5, la chaîne de caractères doit contenir "BAR"
- Si le nombre contient 7, la chaîne de caractères doit contenir "QUIX"
- La règle "divisible par" est plus prioritaire que la règle "contient"
- Le contenu est analysé de gauche à droite
- Si aucune des règles n'est vérifiée, retourner le nombre en entrée sous forme de chaîne de caractères

Deux implémentations sont attendues pour cet algorithme.
  - Il doit être exposé par un controller rest prenant en entrée le nombre et retournant la chaîne de
  caractères.
  - Un batch doit pouvoir être lancé, prenant en entrée un fichier .txt et créant un fichier résultat contenant le nombre
  en entrée et sa transformation

Exemeple :

Input | Output
--- | ---
1 | 1 "1"
3| 3 "FOOFOO"
5 | 5 "BARBAR"
7 | 7 "QUIX"
9 | 9 "FOO"
51 | 51 "FOOBAR"
53 | 53 "BARFOO"
33 | 33 "FOOFOOFOO"
15 | 15 "FOOBARBAR"

## Prérequis

- Java 21 (JDK installé et JAVA_HOME configuré)
- Maven 3.9+ installé et accessible via la commande mvn
- Un navigateur ou un outil comme Postman / curl pour tester les endpoints


## Configuration
Les fichiers de input et output sont configurables dans le fichier `application.properties` :
```
batch.input.file=src/main/resources/batchData/input.txt
batch.output.file=src/main/resources/batchData/output.txt
```
___
## Compilation et lancement
1. Compiler le projet
Dans le dossier du projet : `mvn clean package`

2. Lancer l’application
Dans le dossier du projet :`mvn spring-boot:run`

___

## tester l'application
L'application expose deux fonctionnalités principales :

1. Batch de transformation
   - Lit un fichier d'entrée (input.txt) contenant des nombres.
   - Transforme chaque nombre selon les règles définies dans TransformationService.
   - Écrit le résultat dans un fichier de sortie (output.txt).
        ```
        URL : http://localhost:8080/run-job
        Méthode : GET
        ```
2. Endpoints REST
   - Permet de lancer le job batch depuis une requête HTTP.
   - Permet de transformer un nombre à la volée via un endpoint REST.
    ```
    URL : http://localhost:8080/transform/{number}
    number : le nombre à transformer (ex: 15) 
    Méthode : GET
    ```
___
