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