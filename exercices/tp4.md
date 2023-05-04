# TP4

## Stories

### Historique des offres

#### Description

En tant qu'acheteur, je peux obtenir l'historique de mes offres.

#### Critères de succès

- Les acheteurs peuvent accéder à leur historique d'offres.

- L'historique des offres inclut des informations telles que le nom du produit, le nom du vendeur, le prix offert, la date de l'offre et l'état de l'offre (selected/not selected).

- L'historique des offres inclut toutes les offres que l'acheteur a faites, y compris celles qui ont été sélectionnées et celle qui n'ont pas été sélectionnées.

#### Plan de test

Scénario:

1. Lorsque l'utilisateur n'a crée aucune offre,
   lors de la consultation de ses offres,
   alors aucun acheteur n'est trovuée

2. Lorsque l'utilisateur a crée des offres,
   lors de la consultation de ses offres,
   alors les offres sont retrournées sous forme de liste

3. Lorsque l'utilisateur a crée des offres,
   lors de la consultation de ses offres,
   alors l'historique retorunée contient des informations sur les offre, les produit et vendeur associées

4. Lorsque l'utilisateur a crée des offres qui ont été acceptés,
   lors de la consultation de ses offres,
   alors l'historique contient aussi les offres selectionnées

## Open sourcing

#### 1. Nommez 3 avantages à contribuer à des projets open source en tant qu'entreprise et justifiez en quoi cela peut être bénéfique pour tous.

Les projets open source en tant qu'entreprise ont plusieurs avantages tels que la collaboration, la transparence et la confiance ainsi que l'adoption et la réutilisation du code.

Premièrement, dans un projet open source, la collaboration peut se faire avec des personnes du monde entier qui ont tous des expertises et des perspectives variées.
Plus la communauté est grande et variée, plus cela enrichi le projet.
La participation de contributeurs (externe ou bénévole) aident à améliorer le code en identifiant des erreurs et des bogues et en proposant des améliorations tout en stimulant l'innovation du projet.

Deuxièmement, un projet open source permet d'avoir de la transparence puisque le code est accessible à tous.
Cela augmente la confiance des utilisateurs envers la qualité du code puisque tout le monde peut aider à identifier et à résoudre rapidement des problèmes et envers l'entreprise.

Troisièmement, un projet open source peut être utilisé par n'importe qui.
Cela entraîne une plus grande visibilité et une plus grande adoption du projet. De plus, les utilisateurs peuvent réutiliser le code et
construire des solutions personnalisées pour leurs besoins spécifiques ce qui peut aider la création de nouveaux produits ou services.

#### 2. Décrivez 3 défis qu'impose la mise en place d'un projet open source et justifiez.

Un des défis de la mise en place d'un projet open source est la gestion de la qualité.
En effet, comme les contributions proviennent de plusieurs contributeurs différents, il peut être difficile de garantir la qualité du projet.
Il est donc important de mettre en place des processus pour s'assurer que le code est fiable et de haute qualité.

Un deuxième défi est la gestion de la communauté.
Avec un grand nombre de contributeurs de partout dans le monde, il peut y avoir des divergences d'opinion ainsi que des motivations et des attentes différentes.
Il est important que chaque membre soit traité avec respect et de façon égale afin de favoriser la communication.
Il faut donc adopter des processus de décision transparents et un code de conduite bien défini.

Un troisième défi est la gestion de la propriété intellectuelle.
Effectivement, en rendant le code accessible à tous, on doit s'assurer que le code ne contient pas d'éléments protégés par des droits d'auteur ou des brevets.
Il est important de bien choisir une licence qui répond au besoin du projet en termes d'utilisation, de modification et de distribution du code.

#### 3. Quelle information vous a-t-elle le plus surprise à propos de l'open source?

Une information surprenante est que l'open source n'implique pas nécessairement que tout le code est gratuit.
En effet, certains projets open source offrent des fonctionnalités payantes ou des abonnements.

## Publication

### Choix de la licence

Nous avons choisi la licence MIT pour notre projet.
Les raisons sont les suivantes:
- La licence MIT est une licence permissive qui permet aux utilisateurs de faire ce qu'ils veulent avec le code et Floppa est un projet que nous voulons ouvert à tous.
- La licence MIT permet les usages privés ce qui correspond à la possibilté d'utiliser le projet Floppa dans un but éducatif
- La licence MIT est cmopatible avec les autre licene utilisé dans le projet Floppa

### Code of conduct

Pour le "Code of Conduct", nous nous sommes inspirés du template de Contributor Convenant.
source: https://www.contributor-covenant.org/version/2/0/code_of_conduct/
Utiliser ce template est une bonne pratique car il est approuvé par GitHub et il est utilisé par plusieurs projets open source.
Il suit ainsi les conventions d'écriture connues et habituelles dans le milieu de l'open source facilitant la compréhension des contributeurs.
De plus, il couvre tous les aspects nécessaires pour un "Code of Conduct" tel que les comportements attendus, les comportements inacceptables, les conséquences des comportements inacceptables et les procédures de signalement.

### Contributing

Pour le "Contributing.md", nous nous sommes inspirés du template de GitHub.
source: https://github.com/github/docs/blob/main/CONTRIBUTING.md
Comme pour le code de conduite, utiliser un template est une bonne pratique car il est approuvé par GitHub et il est utilisé par plusieurs projets open source.
Il suit ainsi les conventions d'écriture connues et habituelles dans le milieu de l'open source facilitant la compréhension des contributeurs.
De plus il couvre tous les aspects nécessaire pour la contribution tel que les étapes à suivre pour contribuer, les règles de contribution, les informations sur le processus de contribution et les informations de contact.