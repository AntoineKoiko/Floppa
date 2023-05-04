# TP4

## Rétrospective finale

#### Décrivez 2 problématiques que possèdent votre processus et développez 2 plans distincts afin de les résoudres. Soyez constructifs dans vos critiques et évitez de mettre la faute sur une ou un groupe de personne en particulier.
Une problématique que nous avons identifiée dans notre processus est que nous ne faisons pas suffisamment de retours sur le code en équipe et ceci peut entrainer des difficultés dans la compréhension du fonctionnement du code et de son architecture. 
Pour résoudre ce problème, on peut se prévoir des rencontres fréquentes dans lesquelles on en profite pour discuter de façon plus détaillée du fonctionnement du code qui a été réalisé en incluant des démonstrations au besoin. 
Le but est d'aider chaque membre de l'équipe à mieux comprendre le code et l'architecture afin que chacun puisse contribuer au projet.

La deuxième problématique que nous avons trouvée est que plus le projet avance, moins nous sommes assidus dans les revues de code. 
Nous manquons un peu de constance. Pour résoudre ce problème, on peut d'abord commencer par établir des délais à respecter pour la revue de code. 
Par la suite, on peut s'assurer que tous les membres de l'équipe s'impliquent dans le processus en assignant les revues à différents membres de l'équipe et en s'assurant que les objectifs sont clairs et précis.

#### Décrivez la démarche que vous aviez entrepris afin d'intégrer de nouveaux outils technologiques.Quelles étaient les étapes du processus? Comment avez-vous réagis aux différents bogues? Exploriez-vous à l'aide de tests unitaires ou manuels? Qu'avez-vous appris suite à cette démarche?
Pour notre démarche, nous y sommes allées étape par étape. À chaque nouvel outil, nous avons lu la documentation, évalué si c'était le bon outil pour nos besoins et déterminer comment implémenter cet outil. 
Ensuite, nous avons fait l'implémentation des outils qui généralement s'est déroulé avec peu de bogues. Afin de déterminer la cause de ses bogues, nous avons utilisé autant des tests unitaires que des tests manuels. 
À la suite de cette démarche, nous avons appris qu'il peut être difficile voir même risquer d'intégrer de nouveaux outils dans du code existant. 
C'est pourquoi, il est important de bien planifier l'intégration de nouveaux outils afin de minimiser les risques et aussi de l'importance de faire des tests rigoureux pour s'assurer de la qualité et de la fiabilité de notre logiciel.

#### Quels sont les bons coups de votre équipe? De quelles parties êtes-vous fiers? Nommez-en 3.
Il y a plusieurs aspects dont nous sommes fiers dans notre travail dont trois dont nous sommes particulièrement satisfaits.

Premièrement, la réussite de la mise en place du déploiement continu avec Fly.io qui permet d'avoir une application déployée et accessible par des utilisateurs.

Deuxièmement, on trouve que le processus s'est bien déroulé et qu'on a une bonne organisation.
De plus, on a bien séparé les tâches plus importantes en sous-tâches plus petites afin d'accomplir un travail efficace en équipe.

Troisièmement, on est aussi fière du bon travail d'équipe surtout au niveau de la communication et de la collaboration.
En effet, tout le monde était respectueux, présent et prêt à donner un coup de main si nécessaire.

#### Quel conseil donneriez-vous aux prochains étudiants qui doivent faire ce projet?
Un conseil pour les futurs étudiants serait de s'assurer que la réponse correspond bien au schéma attendu. 
Comme on est évalué à l'aide de scripts, il faut s'assurer que la réponse corresponde au format attendu. 
En plus de cela, un autre conseil serait de profiter du fait que c'est un cours pour expérimenter de nouvelles techniques et méthode de travail.

#### Quels apprentissages, trucs ou techniques appris dans ce projet croyez-vous pouvoir utiliser plus tard? Décrivez-en au moins 2. Cela peut être des apprentissages techniques, pratiques, sur le travail d'équipe ou encore par rapport au processus.
Dans le cadre du projet, on a appris l'importance du code propre. 
En effet, cela facilite la clarté, la lisibilité, la collaboration et la maintenance. 
C'est un apprentissage qui est facilement transférable dans un futur projet ou sur le marché du travail.
Les tests "end-to-end" impliquant aussi l'intégration de la base de données sont aussi un bon apprentissage qui pourra être utilisé dans le futur afin de produire du code plus robuste, fiable et de meilleure qualité.

## Stories

### Historique des offres

#### Description

En tant qu'acheteur, je peux obtenir l'historique de mes offres.

#### Critères de succès

- Les acheteurs peuvent accéder à leur historique d'offres.

- L'historique des offres inclut des informations telles que le nom du produit, le nom du vendeur, le prix offert, la date de l'offre et l'état de l'offre (selected/not selected).

- L'historique des offres inclut toutes les offres que l'acheteur a faites, y compris celles qui ont été sélectionnées et celle qui n'ont pas été sélectionnées.

### Détails techniques

#### Requête

Route
```agsl
GET /buyers/{username}
```

#### Réponses

Status

`200 OK`

Body
```
{
   "offerHistory": [
      {
         "productName": String,
         "sellerName": String,
         "offeredPrice": Amount,
         "createdAt": DateTime
         "selectedStatus": SelectedStatus
      },
      ...
   ]
}
```

Example
```json
{
	"offerHistory": [
		{
			"productName": "my product 3",
			"sellerName": "toto",
			"offeredPrice": 150.0,
			"createdAt": "2023-04-25T16:24:45.245443",
			"selectedStatus": "selected"
		},
		{
			"productName": "my product 4",
			"sellerName": "toto",
			"offeredPrice": 150.0,
			"createdAt": "2023-04-25T16:25:07.774715",
			"selectedStatus": "notselected"
		}
	]
}
```

#### Exceptions

- `ITEM_NOT_FOUND` si l'acheteur associé à `username` n'existe pas.

#### Plan de test

Scénario:

1. Lorsque l'utilisateur n'a créé aucune offre,
   lors de la consultation de ses offres,
   alors aucun acheteur n'est trouvé

2. Lorsque l'utilisateur a créé des offres,
   lors de la consultation de ses offres,
   alors les offres sont retournées sous forme de liste

3. Lorsque l'utilisateur a créé des offres,
   lors de la consultation de ses offres,
   alors l'historique retourné contient des informations sur les offres, les produits et les vendeurs associées

4. Lorsque l'utilisateur a créé des offres qui ont été acceptés,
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


## Planification Github

### Github Project

<img width="1780" alt="Capture d’écran, le 2023-05-03 à 22 37 51" src="https://user-images.githubusercontent.com/98790014/236100226-88a20f54-b8a3-405f-b386-104632f44a21.png">

### Milestone

<img width="1263" alt="Capture d’écran, le 2023-05-03 à 22 39 05" src="https://user-images.githubusercontent.com/98790014/236100196-82aae305-0e5b-43cf-a469-5f758e7e0c6f.png">

### Issues

<img width="1263" alt="Capture d’écran, le 2023-05-03 à 22 40 26" src="https://user-images.githubusercontent.com/98790014/236100159-9e6cad15-17aa-466e-bf35-5b1a97310dd6.png">
<img width="1263" alt="Capture d’écran, le 2023-05-03 à 22 39 54" src="https://user-images.githubusercontent.com/98790014/236100176-51f87e6a-5c7d-4371-a36f-ad66833d6f0c.png">
<img width="1263" alt="Capture d’écran, le 2023-05-03 à 22 50 14" src="https://user-images.githubusercontent.com/98790014/236101141-7830772a-54e7-4870-bf6a-2671d542dc5a.png">


### Pull requests

<img width="1263" alt="Capture d’écran, le 2023-05-03 à 22 42 40" src="https://user-images.githubusercontent.com/98790014/236100118-aac8d140-d36e-409b-9ff2-e26114d67bac.png">
<img width="1263" alt="Capture d’écran, le 2023-05-03 à 22 42 08" src="https://user-images.githubusercontent.com/98790014/236100320-b1035a51-570b-4167-a4ca-2b2d967a4fa2.png">
<img width="1263" alt="Capture d’écran, le 2023-05-03 à 22 42 17" src="https://user-images.githubusercontent.com/98790014/236101520-b64ecebc-68f9-49e7-a926-1e2944b1d5ce.png">
<img width="1263" alt="Capture d’écran, le 2023-05-03 à 22 53 01" src="https://user-images.githubusercontent.com/98790014/236101885-7ed38867-d4a9-4eba-9818-4472823d2a05.png">

### Arbre de commits

<img width="1156" alt="Capture d’écran, le 2023-05-03 à 22 35 41" src="https://user-images.githubusercontent.com/98790014/236100283-2e436c53-5d4a-4726-b72c-69e30927bb87.png">
