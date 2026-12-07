# Bibliothèque

Petit projet Java de gestion de bibliothèque, réalisé avec NetBeans pour pratiquer la programmation orientée objet (POO).

Le programme gère deux types de documents (des livres et des revues) qui peuvent être empruntés et rendus.

## Concepts de POO utilisés

- **Héritage** : `Livre` et `Revue` héritent de `Document`
- **Encapsulation** : attributs privés avec getters et setters
- **Redéfinition de méthode** (`@Override`) : `afficherInfos()`
- **Validation des données** : exceptions `IllegalArgumentException` si le code ou le titre est vide

## Structure du projet

| Fichier | Rôle |
|---|---|
| `Document.java` | Classe de base : code, titre, disponibilité |
| `Livre.java` | Hérite de `Document`, ajoute l'auteur et le nombre de pages |
| `Revue.java` | Hérite de `Document`, ajoute le numéro et l'année |
| `Main.java` | Programme principal qui teste les emprunts et les retours |

## Les classes

### `Document`

| Attribut | Type | Description |
|---|---|---|
| `code` | `String` | Identifiant du document (non vide) |
| `titre` | `String` | Titre du document (non vide) |
| `disponible` | `boolean` | `true` par défaut |

Méthode principale : `afficherInfos()` affiche le code, le titre et l'état (Disponible ou Emprunté).

### `Livre` (hérite de `Document`)

| Attribut | Type |
|---|---|
| `auteur` | `String` |
| `nbPages` | `int` |

Méthodes : `emprunter()`, `rendre()`, `afficherInfos()` (redéfinie pour ajouter l'auteur et le nombre de pages).

### `Revue` (hérite de `Document`)

| Attribut | Type |
|---|---|
| `numero` | `int` |
| `annee` | `int` |

Méthodes : `emprunter()`, `rendre()`, `afficherInfos()` (redéfinie pour ajouter le numéro et l'année).

## Exemple d'utilisation

```java
Livre l1 = new Livre("L001", "Java pour les nuls", "Burd", 450);
Revue r1 = new Revue("R001", "Science et Vie", 1280, 2024);

l1.emprunter();   // le livre est emprunté
l1.emprunter();   // refusé : déjà emprunté
l1.rendre();      // le livre est rendu
```

## Exemple de résultat

```
=== Test d'emprunt ===
Le livre "Java pour les nuls" a été emprunté.
Le livre "Java pour les nuls" n'est pas disponible.

=== Test de retour ===
Le livre "Java pour les nuls" a été rendu.
La revue "Science et Vie" a été empruntée.
La revue "Science et Vie" a été rendue.
```

## Compilation et exécution

### Avec NetBeans

1. Ouvrir le projet dans NetBeans
2. Faire un clic droit sur `Main.java`, puis **Run File** (Maj + F6)

### En ligne de commande

Depuis le dossier contenant les fichiers `.java` :

```
javac -d out *.java
java -cp out org.l3tic.bibliotheque.Main
```

## Prérequis

- JDK 8 ou plus récent

## Auteur

Ahmat Younous
