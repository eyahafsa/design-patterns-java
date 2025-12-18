# Snake Game - Java Design Patterns

Un jeu Snake classique développé en Java avec une architecture orientée objet démontrant l'utilisation de 7 Design Patterns différents.

---

## Table des Matières

- [Description](#description)
- [Fonctionnalités](#fonctionnalités)
- [Design Patterns Implémentés](#design-patterns-implémentés)
- [Installation et Exécution](#installation-et-exécution)
- [Contrôles](#contrôles)
- [Architecture](#architecture)
- [Technologies](#technologies)

---

## Description

Jeu Snake classique implémenté en Java 21 avec une interface graphique Swing. Le projet illustre l'application pratique de 7 Design Patterns dans un contexte de développement de jeu vidéo, avec une architecture maintenable et extensible.

### Objectifs
- Application de 7 Design Patterns différents
- Architecture orientée objet robuste
- Interface graphique complète
- Système de logging pour la traçabilité
- Code maintenable et extensible

---

## Fonctionnalités

### Gameplay
- Contrôle du serpent avec les touches directionnelles
- Génération aléatoire de nourriture
- Système de score (10 points par nourriture)
- Condition de victoire à 100 points
- Game Over sur collision avec les murs
- Système de pause/reprise du jeu

### Interface Utilisateur
- Menu principal avec gestion d'états
- Panneau de contrôle (Démarrer, Pause, Reprendre, Redémarrer)
- Affichage en temps réel du score et de l'état du jeu
- Messages contextuels (pause, game over, victoire)
- Fenêtre 416x480 pixels, non-redimensionnable

### Power-ups
- **Speed Boost** : Augmente la vitesse du serpent
- **Shield** : Protection temporaire
- **Invincible** : Invulnérabilité temporaire

### Système de Logging
- Logs clairs et formatés
- Traçabilité des changements d'états
- Logs des décorateurs appliqués (fichier decorator.log)
- Événements importants enregistrés

---

## Design Patterns Implémentés

Le projet implémente 7 Design Patterns pour une architecture robuste et extensible.

### 1. State Pattern

**Localisation** : `src/designproject/states/`

Gère les états du jeu et leurs transitions.

**Classes** :
- `GameState.java` - Interface des états
- `GameStateContext.java` - Contexte maintenant l'état actuel
- `MenuState.java` - État menu principal
- `PlayingState.java` - État en cours de jeu
- `PausedState.java` - État pause
- `GameOverState.java` - État game over
- `WinState.java` - État victoire

**Utilisation** :
```java
stateContext.setState(new PlayingState());  // Transition d'état
```

### 2. Decorator Pattern

**Localisation** : `src/designproject/decorators/`

Ajoute dynamiquement des capacités au serpent.

**Classes** :
- `SnakeDecorator.java` - Décorateur abstrait
- `FastSnake.java` - Ajoute la vitesse
- `ShieldSnakeDecorator.java` - Ajoute protection
- `InvincibleSnakeDecorator.java` - Rend invincible

**Utilisation** :
```java
snake = new FastSnake(snake);  // Décore le serpent
```

### 3. Composite Pattern

**Localisation** : `src/designproject/composite/`

Structure hiérarchique des éléments du jeu.

**Classes** :
- `GameComponent.java` - Interface composant
- `GameComposite.java` - Composite (conteneur)
- `SnakeComponent.java` - Composant serpent
- `FoodComponent.java` - Composant nourriture

**Utilisation** :
```java
GameComposite world = new GameComposite();
world.add(new SnakeComponent(snake));
world.render(graphics);
```

### 4. Singleton Pattern

**Localisation** : `src/designproject/patterns/singleton/GameManager.java`

Garantit une instance unique du gestionnaire de jeu.

**Utilisation** :
```java
GameManager.getInstance().setHighScore(score);
```

### 5. Factory Pattern

**Localisation** : `src/designproject/patterns/factory/PowerUpFactory.java`

Création centralisée de power-ups.

**Utilisation** :
```java
PowerUp powerUp = PowerUpFactory.createPowerUp("speed");
powerUp.apply(snake);
```

### 6. Observer Pattern

**Localisation** : `src/designproject/patterns/observer/`

Notification automatique des changements de score.

**Classes** :
- `ScoreSubject.java` - Sujet observable
- `ScoreObserver.java` - Interface observateur
- `GameScoreDisplay.java` - Observateur concret

### 7. Memento Pattern

**Localisation** : `src/designproject/memento/`

Sauvegarde et restauration de l'état du jeu.

**Classes** :
- `GameStateMemento.java` - Memento (snapshot)
- `Caretaker.java` - Gardien des sauvegardes

---

## Installation et Exécution

### Prérequis
- Java 21 LTS (ou supérieur)
- IDE compatible ou ligne de commande

### Compilation

**Avec PowerShell (Windows)** :
```powershell
$env:JAVA_HOME = "C:\chemin\vers\jdk-21"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
$files = Get-ChildItem -Path src -Filter *.java -Recurse | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -source 21 -target 21 -d build/classes $files
```

**Avec Bash (Linux/Mac)** :
```bash
javac -encoding UTF-8 -source 21 -target 21 -d build/classes $(find src -name "*.java")
```

### Exécution

```bash
java -cp build/classes designproject.Designproject
```

### Avec NetBeans
1. Ouvrir le projet dans NetBeans
2. Appuyer sur F6 ou cliquer sur Run

---

## Contrôles

### Clavier

| Touche | Action |
|--------|--------|
| Flèche Haut | Déplacer vers le haut |
| Flèche Bas | Déplacer vers le bas |
| Flèche Gauche | Déplacer à gauche |
| Flèche Droite | Déplacer à droite |
| Espace | Activer un power-up aléatoire |
| Échap | Pause / Reprendre |

### Boutons Interface
- **Démarrer** : Lancer une nouvelle partie
- **Pause** : Mettre en pause
- **Reprendre** : Continuer après pause
- **Redémarrer** : Relancer le jeu

---

## Architecture

### Structure du Projet

```
src/designproject/
│
├── core/                        # Logique métier
│   ├── Snake.java               # Classe serpent
│   ├── SnakeGame.java           # Gestionnaire principal
│   ├── GameBoard.java           # Plateau de jeu
│   └── GameEngine.java          # Moteur de jeu
│
├── ui/                          # Interface graphique
│   ├── SnakeGameUI.java         # Fenêtre principale
│   ├── GamePanel.java           # Zone de jeu
│   └── ControlPanel.java        # Panneau de contrôle
│
├── states/                      # State Pattern
│   ├── GameStateContext.java   # Contexte
│   ├── GameState.java           # Interface
│   ├── MenuState.java
│   ├── PlayingState.java
│   ├── PausedState.java
│   ├── GameOverState.java
│   └── WinState.java
│
├── decorators/                  # Decorator Pattern
│   ├── SnakeDecorator.java
│   ├── FastSnake.java
│   ├── ShieldSnakeDecorator.java
│   └── InvincibleSnakeDecorator.java
│
├── composite/                   # Composite Pattern
│   ├── GameComponent.java
│   ├── GameComposite.java
│   ├── SnakeComponent.java
│   └── FoodComponent.java
│
├── patterns/                    # Autres patterns
│   ├── singleton/
│   │   └── GameManager.java
│   ├── factory/
│   │   ├── PowerUpFactory.java
│   │   └── PowerUp.java
│   └── observer/
│       ├── ScoreSubject.java
│       ├── ScoreObserver.java
│       └── GameScoreDisplay.java
│
├── memento/                     # Memento Pattern
│   ├── GameStateMemento.java
│   └── Caretaker.java
│
└── utils/                       # Utilitaires
    ├── Constants.java           # Constantes
    ├── GameLogger.java          # Logging
    └── Position.java            # Position
```

### Diagramme de Flux

```
MenuState → PlayingState → [PausedState] → GameOverState / WinState
                ↓
         SnakeGame (avec Decorators)
                ↓
         GameComposite (Snake + Food)
                ↓
            Rendering
```

---

## Technologies

| Technologie | Version | Usage |
|------------|---------|-------|
| Java | 21 LTS | Langage principal |
| Swing | Built-in | Interface graphique |
| java.util.logging | Built-in | Système de logging |
| Git | Latest | Gestion de versions |

---

## Structure des Fichiers

```
snakegame-main/
│
├── README.md                       # Documentation principale
├── build.xml                       # Configuration NetBeans
├── manifest.mf                     # Manifeste JAR
│
├── src/designproject/              # Code source
│   ├── Designproject.java          # Point d'entrée
│   ├── core/                       # Logique métier
│   ├── ui/                         # Interface graphique
│   ├── states/                     # State pattern
│   ├── decorators/                 # Decorator pattern
│   ├── composite/                  # Composite pattern
│   ├── patterns/                   # Autres patterns
│   ├── memento/                    # Memento pattern
│   └── utils/                      # Utilitaires
│
├── build/                          # Fichiers compilés
│   └── classes/                    # .class files
│
├── nbproject/                      # Configuration NetBeans
│   ├── build-impl.xml
│   ├── project.properties
│   └── project.xml
│
└── test/                           # Tests unitaires
```

---

## Statistiques

- **Lignes de code** : ~2000+
- **Nombre de classes** : 35+
- **Design Patterns** : 7
- **Packages** : 8
- **Fichiers Java** : 40+

---

## Documentation Complémentaire

- **RAPPORT_DESIGN_PATTERNS.md** : Analyse détaillée de chaque pattern avec exemples de code
- **build.xml** : Configuration du projet NetBeans
- **decorator.log** : Logs des décorateurs appliqués

---

## Fonctionnalités Techniques

### Logging
- Format clair : `[TYPE] Message`
- Traçabilité complète des événements
- Fichiers de logs séparés pour différents composants

### Gestion des États
- Transitions d'états explicites
- Validation des transitions
- Logs de tous les changements d'états

### Décorateurs
- Application dynamique de capacités
- Effets visuels pour chaque décorateur
- Logging automatique dans decorator.log

### Architecture
- Séparation claire des responsabilités
- Code maintenable et extensible
- Respect des principes SOLID

---

## Licence

Ce projet est fourni à titre d'exemple d'implémentation de Design Patterns en Java.

---

Dernière mise à jour : Décembre 2025
