# TP3
## Rétrospective TP2
## Pipeline CI
#### Combien de temps passiez-vous à vérifier et tester manuellement le code lors des intégrations et des remises avant l'implantation du pipeline de tests automatisés?

Cela devait nous prendre autour 2h-3h pour vérifier et tester le code.

#### Combien de temps passiez-vous à faire ces vérifications après l'implantation du CI?

Après l'implémentation du CI, cela devait nous prendre plus ou moins 30 min.

#### Quels sont les points positifs que le CI a apportés à votre processus? Donnez-en au moins 3.

1. Réduction du temps de développement grâce à l'automatisation des tests, ce qui entraine une diminution du temps accorder à la vérification et aux tests manuels du code existant.

2. La détection plus rapide d'erreurs/bogues dans le code ce qui permet de rapidement les corriger et d'éviter qu'ils ne deviennent plus importants.

3. Amélioration de la collaboration en permettant à tout le monde de travailler sur le même code et de fusionner fréquemment les modifications afin d'avoir toujours accès aux dernières modifications.

#### Le pipeline CI amène-t-il un élément qui pourrait devenir négatif ou dangereux pour le processus, le produit et/ou l'équipe? Justifiez.

Oui, si les tests automatisés sont mal conçus et qu'on se fie trop au pipeline CI sans faire de vérification manuelle, il peut y avoir des erreurs qui ne sont pas détectées.
Cela peut entrainer des bugs dans le produit final.

## Tests

#### Quelle proportion de temps passez-vous à faire l'implémentation du code fonctionnel versus celui des tests? Est-ce que cette proportion évolue au fil du temps? Pourquoi?

On passait environ 60% du temps à faire l'implémentation du code fonctionnel comparé à environ 40% du temps pour la création de tests. 
Cette proportion change dans le temps. En effet, elle peut diminuer plus le projet avance. 

Au début d'un projet, on passe plus de temps à l'écriture des tests pour s'assurer que le code fonctionne correctement. 
Toutefois, plus le projet avance et plus le code devient stable, on peut observer une diminution de la proportion de temps consacrée aux tests puisqu'une partie du code est déjà testée. 
Il est cependant nécessaire de continuer à créer des tests pour s'assurer de la qualité du code et pour identifier les bogues ou les comportements inattendus.

#### L'implémentation de tests augmentent naturellement la charge de travail. Comment cela a-t-il affecté votre processus? (ex : taille des issues/PRs, temps d'implémentation, planification, etc.)

En effet, l'implémentation des tests a entrainé des impacts sur le processus de développement. 
Le temps d'implémentation a augmenté puisque lors de l'ajout de nouvelles fonctionnalités ou de modifications au code, on doit aussi écrire des tests pour s'assurer qu'il n'y a pas de bogue ou de comportement inattendu.

L'ajout des tests a eu aussi un impact sur la planification du projet puisque l'on doit prévoir du temps non seulement pour les nouvelles fonctionnalités, mais aussi pour la réalisation des tests afin de pouvoir livrer à la date prévue.
Si les tests ne sont pas considérés dans la planification alors leurs ajouts peut entraîner des retards pour la livraison du projet.

Cependant, malgré l'augmentation de la charge de travail, l'implémentation de tests apportent plusieurs avantages importants tel qu'une amélioration de la qualité du code et une réduction des erreurs de programmation.

#### Avez-vous plus confiance en votre code maintenant que vous avez des tests? Justifiez.

Oui, l'ajout de test nous permet d'avoir une plus grande confiance en notre code. 
En effet, les tests permettent d'évaluer la qualité de notre logiciel en vérifiant que le code fonctionne correctement et que les requis implémentés répondent aux attentes. 
De plus, les tests nous aident à trouver des erreurs plus rapidement lors de l'ajout ou de la modification du code. 

C'est pourquoi, même si les tests ne permettent pas de garantir que notre logiciel est exempt de problèmes, il apporte toutefois une bonne vérification de la qualité du code et donc une plus grande confiance en notre programme.

#### Que pouvez-vous faire pour améliorer l'état actuel (début TP2) de vos tests? Donnez au moins trois solutions.

1. Corriger les tests liés aux services (ProductServiceTest, SellerServiceTest) puisqu'on ne vérifie présentement pas bien le comportement de notre code étant donné qu'on a aussi « mocker » les sorties. 
Comme on cherche à simuler le comportement des dépendances ou des entrées pour tester le code qui en dépend, il est plus pertinent de « mocker » seulement l'entrée.

2. Mieux lister les comportements attendus du code avant de rédiger les tests. 
En effet, en listant les attentes, on peut mieux identifier les fonctionnalités à tester et créer des tests plus significatifs.

3. Réduire la complexité de nos classes pour faciliter l'écriture des tests.
Des classes plus petites deviennent plus faciles à tester puisqu'il est plus simple d'isoler les fonctionnalités et on se retrouve aussi avec moins de cas à tester.

## Stories