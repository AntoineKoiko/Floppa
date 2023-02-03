# TP1

## Conventions de commits

### Fichiers ignorés 

_voir le fichier .gitignore_

### Nommage des commits 

La convention pour l'écriture et le contenu des commits est inspiré de la convention Karma ([Source](http://karma-runner.github.io/6.4/dev/git-commit-msg.html))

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

Afin de facilité la lisibilité de l'historique des commits,
on cherche à faire des commits lorsqu'il y a une version stable, un changement d'objectif ou lorsqu'il y a des 
changements significatifs dans le code.

### Stratégies de branchage

La stratégie de branchage qui a été convenu est inspiré de la stratégie proposé par le GitHub Flow.([Source](https://githubflow.github.io))

La branche principale sera la branche **main** et aussi la seule branche qui sera toujours existante tout au long du projet. Nous avons fait ce choix étant donné qu'à ce moment ci du projet celui-ci nous apparait de taille modeste. Nous ne voyaons pas l'intérêt d'ajouter d'autres branche de base. 
Cette branche devra ainsi toujours ce trouver dans un état qui nous permetterais une mise en production du produit. 

D'autre branches seront ajouté pour chaque issue, lorsque quelqu'un commencera le travail sur un des issues.Le nom de la branche sera le nom de l'issue. 
Lorsque l'issue sera résolu et répondra aux critères de succès de cette issue  avant de pouvroir faire une demande de changement (**Pull request**).
Le code devra être revu par un autre membre de l'équipe avant d'être **merge** avec la branche principale (**main**).

## Planification du travail sur GitHub

### GitHub Project

![GitHubProjectSetup](https://user-images.githubusercontent.com/98790014/215290874-99bb2220-7648-4482-80db-5ef96d94bb0f.png)

### Milestones 

![Milestones](https://user-images.githubusercontent.com/98790014/215290985-2025686f-0c69-42f8-abde-d524db97e004.png)
