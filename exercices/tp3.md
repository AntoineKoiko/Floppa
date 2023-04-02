# TP3
## Stories

###  #1- Description
En tant qu'acheteur, je peux créer mon compte.

#### Critères de succès
- Les acheteurs peuvent créer un compte en fournissant leur nom, prénom et courriel.

- Les informations fournies par l'acheteur sont validées avant d'être enregistrées dans la base de données.

- Si l'acheteur tente de créer un compte avec une adresse électronique déjà existante, un message d'erreur est retourné pour informer qu'un compte existe déjà avec cette adresse électronique.

- Un message de confirmation est affiché à l'acheteur une fois le que le compte a été créé avec succès.


###  #2- Description
En tant qu'acheteur, je peux laisser un commentaire sur un produit.

#### Critères de succès
- Les acheteurs peuvent laisser un commentaire sur les produits à l'aide d'une note et d'un commentaire

- Le commentaire et la note ne sont pas vides.

- Les acheteurs ne peuvent laisser qu'un seul commentaire/note par produit.

- Les commentaires sont enregistrés dans la base de données avec le produit correspondant et l'id de l'acheteur.

- Les commentaires laissés par l'acheteur sont affichés sur la page du produit correspondant.


###  #3- Description
En tant qu'acheteur, je peux laisser un commentaire sur un vendeur.

#### Critères de succès
- Les acheteurs peuvent laisser un commentaire sur les vendeurs à l'aide d'une note et d'un commentaire.

- Le commentaire et la note ne sont pas vides.

- Les acheteurs peuvent voir les commentaires laissés par d'autres acheteurs sur le profil du vendeur.

- Les commentaires ne peuvent pas être plus de 200 caractères.

- La note et le commentaire sont enregistrés dans la base de données avec le vendeur correspondant et l'id de l'acheteur.

###  #4- Description
En tant qu'acheteur, je peux obtenir l'historique de mes offres.

#### Critères de succès
- Les acheteurs peuvent accéder à leur historique d'offres.

- L'historique des offres inclut des informations telles que le nom du produit, le nom du vendeur, le prix offert, la date de l'offre et l'état de l'offre (selected/not selected).

- L'historique des offres inclut toutes les offres que l'acheteur a faites, y compris celles qui ont été sélectionnées et celle qui n'ont pas été sélectionnées.


###  #5- Description
En tant que vendeur, je peux offrir un suivi de livraison pour mes produits.

#### Critères de succès
- Les vendeurs peuvent mettre à jour l'état de la livraison pour chaque produit.

- Les statuts de livraison acceptés sont : en traitement, en attente de livraison, livré.

- L'état de livraison est enregistré dans la base de données avec le produit correspondant.

- Les acheteurs peuvent accéder à l'état de livraison de leurs produits.