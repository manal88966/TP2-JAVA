# Système de Gestion de Bibliothèque Municipale

## Description

Ce projet est un système de gestion pour une bibliothèque municipale développé en Java. Il permet de gérer des livres, des adhérents et des emprunts avec une architecture orientée objet solide.

## Caractéristiques principales

### Objets-valeur immuables
- **ISBN** : Validation automatique des formats ISBN-10 et ISBN-13
- **Email** : Validation des adresses email avec normalisation

### Modèle de domaine
- **Book** : Représentation d'un livre avec validation complète
- **Member** : Gestion des adhérents avec leurs informations
- **Loan** : Système d'emprunt avec gestion des dates et des statuts
- **Library** : Encapsulation des collections et logique métier

### Fonctionnalités
- ✅ Ajout et recherche de livres (par ISBN, titre, auteur)
- ✅ Enregistrement et recherche d'adhérents
- ✅ Gestion des emprunts avec dates de retour
- ✅ Détection automatique des retards
- ✅ Limitation à 5 emprunts actifs par adhérent
- ✅ Transitions d'état validées pour les emprunts
- ✅ Collections encapsulées (vues non modifiables)

## Structure du projet

```
library-management/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── library/
│   │               └── model/
│   │                   ├── Isbn.java
│   │                   ├── Email.java
│   │                   ├── Book.java
│   │                   ├── Member.java
│   │                   ├── LoanStatus.java
│   │                   ├── Loan.java
│   │                   └── Library.java
│   └── test/
│       └── java/
│           └── com/
│               └── library/
│                   └── model/
│                       ├── IsbnTest.java
│                       ├── EmailTest.java
│                       ├── BookTest.java
│                       ├── MemberTest.java
│                       ├── LoanStatusTest.java
│                       ├── LoanTest.java
│                       └── LibraryTest.java
├── pom.xml
└── README.md
```

## Prérequis

- Java 17 ou supérieur
- Maven 3.6+

## Installation et compilation

```bash
# Cloner le repository
git clone <URL_DU_REPOSITORY>
cd library-management

# Compiler le projet
mvn clean compile

# Exécuter les tests
mvn test

# Générer le JAR
mvn package
```

## Utilisation

### Exemple d'utilisation basique

```java
// Créer une bibliothèque
Library library = new Library("Bibliothèque Municipale");

// Ajouter un livre
Isbn isbn = new Isbn("978-0-306-40615-7");
Book book = new Book(isbn, "Le Petit Prince", "Antoine de Saint-Exupéry", 1943);
library.addBook(book);

// Enregistrer un adhérent
Email email = new Email("jean.dupont@email.com");
Member member = new Member("Jean Dupont", email, LocalDate.now());
library.registerMember(member);

// Emprunter un livre
Loan loan = library.loanBook(book, member);

// Retourner un livre
library.returnBook(loan.getId());
```

## Tests

Le projet inclut une suite complète de tests unitaires couvrant :
- Validation des objets-valeur (ISBN, Email)
- Validation des entités (Book, Member, Loan)
- Comportements de l'énumération LoanStatus
- Encapsulation et logique métier de Library

Pour exécuter les tests :
```bash
mvn test
```

## Architecture

### Principes de conception appliqués

1. **Objets-valeur immuables** : ISBN et Email sont des records immuables
2. **Encapsulation** : Collections exposées via des vues non modifiables
3. **Validation des invariants** : Tous les constructeurs valident les données
4. **Séparation des responsabilités** : Chaque classe a une responsabilité unique
5. **État cohérent** : Les transitions d'état sont validées
6. **Pattern Value Object** : Égalité basée sur les valeurs, pas sur l'identité

### Diagramme de classes (simplifié)

```
Library (1) ----> (*) Book
Library (1) ----> (*) Member
Library (1) ----> (*) Loan
Loan (*) ----> (1) Book
Loan (*) ----> (1) Member
Loan (1) ----> (1) LoanStatus
Book (1) ----> (1) Isbn
Member (1) ----> (1) Email
```

## Améliorations futures possibles

- [ ] Persistance des données (base de données)
- [ ] Interface utilisateur (CLI ou GUI)
- [ ] Gestion des réservations
- [ ] Système de pénalités pour les retards
- [ ] Notifications par email
- [ ] Historique des emprunts
- [ ] Statistiques et rapports

## Auteur

**Nom de l'étudiant** - DUT Informatique - École Supérieure de Technologie

## Licence

Ce projet est réalisé dans le cadre d'un TP académique.
