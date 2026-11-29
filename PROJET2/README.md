# Jeu du tee-shirt — Projet B

**HAI716I Projet 2 (partie 2)**

**Auteur :** Zeina ABDEL SATTAR

**Langage :** Java

## Prérequis techniques

- JDK : 21
- Java : 21
- Aucune dépendance externe.
Simulation d'une population d'agents cherchant à adopter une convention commune à travers des rencontres aléatoires.

Une interface visuelle dans le terminal permet de suivre l'évolution des couleurs, le nombre d'agents par couleur et les rencontres à chaque tour.

Une video est mise en disposition "failureCase.mp4" pour simuler un cas d'échec.

## Compilation

Depuis la racine du projet :

```bash
javac -d out src/*.java src/rules/*.java
```

## Exécution

```bash
java -cp out src.Main <règle> [population] [tours] [graine] [agents_têtus] [taille_mémoire]
```

| Paramètre | Valeur par défaut | Description |
|---|---:|---|
| règle | — | Règle de mise à jour |
| population | 100 | Nombre d'agents |
| tours | 1000 | Nombre maximal de tours |
| graine | 42 | Graine aléatoire |
| agents_têtus | 0 | Pourcentage d'agents têtus |
| taille_mémoire | -1 | Nombre d'observations conservées (`-1` = illimitée) |

## Règles disponibles

| Argument | Règle |
|---|---|
| `majority` | Majorité simple |
| `strongest` | Plus forte récompense cumulée |
| `tmajority` | Majorité par types |
| `communication` | Communication sur succès |
| `recent` | Majorité récente |
| `random` | Choix aléatoire |

## Exemples

```bash
# Majorité simple, paramètres par défaut
java -cp out src.Main majority

# 100 agents, 100 tours, graine 42
java -cp out src.Main majority 100 100 42

# 25 % d'agents têtus
java -cp out src.Main majority 100 100 42 25

# Mémoire limitée à 5 observations
java -cp out src.Main majority 100 100 42 0 5

# Communication sur succès
java -cp out src.Main communication 50 100 60
```

**Remarque :** Les paramètres facultatifs doivent être renseignés dans l'ordre indiqué. Pour modifier la taille de mémoire sans agents têtus, utiliser `0` comme cinquième argument.