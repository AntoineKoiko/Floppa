# TP1

## Conventions de commits

### Fichiers ignorés 

_voir le fichier .gitignore_

### Nommage des commits 

La convention pour l'écriture et le contenu des commits est inspirée de la convention Karma ([Source](http://karma-runner.github.io/6.4/dev/git-commit-msg.html))

Les commits se font selon la structure suivante:

```
<type>(<scope>): <subject>
<BLANK LINE>
<body> (optional)
<BLANK LINE>
<footer>(optional)
```
Voici les valeurs de `<type>` qui peuvent être utilisées : 
- **feat** : Nouvelle fonctionnalité
- **fix** : Correction d’un bogue
- **perf** : Amélioration de la performance
- **docs** : Modifications apportées à la documentation
- **style** : Changement dans la mise en forme
- **refactor** : Refactoriser le code
- **test** : Ajout de test, refactoriser des tests
- **chore**: Tâches sans changement pour l'utilisateur. Configuration (ex. `.gitignore`)
- **build** : Mise à jour d’outil de développement, configuration du build

Le `<scope>` permet d’ajouter de l’information plus précise sur le commit. Le `<scope>` est optionnel.

Le `<subject>` est une courte description de ce que fait le commit.

Le `<body>` est optionnel. Il sert à décrire la motivation derrière le changement 
et les différences par rapport à l'ancien comportement.

Le `<footer>` est aussi optionnel et permet de référencer les issues.

Exemple de commit:
`feat(product/domain): create Product entity`

Afin de faciliter la lisibilité de l'historique des commits,
on cherche à faire des commits lorsqu'il y a une version stable, un changement d'objectif ou lorsqu'il y a des 
changements significatifs dans le code.

### Stratégies de branchage

La stratégie de branchage qui a été convenu est inspirée de la stratégie proposée par le GitHub Flow.([Source](https://githubflow.github.io))

La branche principale sera la branche **main** et aussi la seule branche qui sera toujours existante tout au long du projet. Nous avons fait ce choix étant donné qu'à ce moment-ci du projet celui-ci nous apparaît de taille modeste. Nous ne voyions pas l'intérêt d'ajouter d'autres branches de base. 
Cette branche devra ainsi toujours ce trouver dans un état qui nous permettrait une mise en production du produit. 

D'autres branches seront ajoutées pour chaque issue, lorsque quelqu'un commencera le travail sur une des issues. Le nom de la branche sera le nom de l'issue. 
Lorsque l'issue sera résolue et répondra aux critères de succès de cette issue, nous devrons faire une demande de changement (**Pull request**) pour intégrer le code à la branche principale.
Le code devra être revu et approuvé  par un autre membre de l'équipe avant d'être **merge** avec la branche principale (**main**).

## Planification du travail sur GitHub

### GitHub Project

<img width="1887" alt="Capture d’écran, le 2023-02-05 à 09 58 16" src="https://user-images.githubusercontent.com/98790014/216832192-2b9d439e-c16e-433f-95dd-dfbe5488b6af.png">


### Milestones 

<img width="2125" alt="Capture d’écran, le 2023-02-05 à 10 02 45" src="https://user-images.githubusercontent.com/98790014/216832181-e79ef496-a86a-4727-9631-043b53b0e506.png">

### Issues 

<img width="2153" alt="Capture d’écran, le 2023-02-05 à 10 03 30" src="https://user-images.githubusercontent.com/98790014/216832254-e6f7b311-e1cc-4d58-a6a5-c2629bb78796.png">

<img width="2254" alt="Capture d’écran, le 2023-02-05 à 10 04 50" src="https://user-images.githubusercontent.com/98790014/216832267-90415420-f536-43b7-bba3-86008e12f699.png">

<img width="2315" alt="Capture d’écran, le 2023-02-05 à 10 05 08" src="https://user-images.githubusercontent.com/98790014/216832272-b2990d98-4a98-4a10-99be-58f2102e049b.png">


### Pull Requests

<img width="1445" alt="Capture d’écran, le 2023-02-05 à 10 06 00" src="https://user-images.githubusercontent.com/98790014/216832276-0e7f402d-5b6d-4e03-b0d8-ce498ff561e0.png">

<img width="1416" alt="Capture d’écran, le 2023-02-05 à 10 06 51" src="https://user-images.githubusercontent.com/98790014/216832289-4aa7d3a3-dbf1-47ba-99ea-31d6a6730936.png">

<img width="1467" alt="Capture d’écran, le 2023-02-05 à 10 07 31" src="https://user-images.githubusercontent.com/98790014/216832293-5bd59800-546d-4d32-b7a1-2e3b33c05336.png">


### Arbre des Commits 

<img width="2827" alt="Capture d’écran, le 2023-02-05 à 12 12 57" src="https://user-images.githubusercontent.com/98790014/216833880-36b62bba-72bf-4a72-ba15-7b71f0e41675.png">
