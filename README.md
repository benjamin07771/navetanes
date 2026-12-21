# Sujet 11 : Gestion d'un tournoi de navétanes

## Lancer (JDK 8 ou plus), depuis ce dossier
    javac -encoding UTF-8 -d bin -sourcepath src src/Main.java
    java -cp bin Main

## Fonctionnalités
Équipes, entraîneurs, joueurs, résultats des matchs, classement (victoire 3 pts, nul 1 pt),
sauvegarde automatique dans `tournoi.dat`.

## Diagramme de classes UML (Mermaid)
```mermaid
classDiagram
    Personne <|-- Joueur
    Personne <|-- Entraineur
    Stockage <|.. StockageFichier
    Tournoi "1" *-- "*" Equipe
    Tournoi "1" *-- "*" Match
    Equipe "1" *-- "*" Joueur
    Equipe "1" --> "1" Entraineur
    Match "*" --> "2" Equipe
    Tournoi ..> LigneClassement
    FenetrePrincipale --> Tournoi
    FenetrePrincipale --> Stockage
    class Personne {
        <<abstract>>
        -String nom
        +getRole() String
    }
    class Stockage {
        <<interface>>
        +sauvegarder(Tournoi)
        +charger() Tournoi
    }
```
