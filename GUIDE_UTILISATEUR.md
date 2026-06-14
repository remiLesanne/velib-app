# Guide utilisateur — Vélib' Métropole

Application Android de consultation des stations Vélib' en temps réel.

---

## Fonctionnalités

### Carte
- Vue cartographique de toutes les stations Vélib' de Paris et petite couronne
- Marqueurs colorés selon la disponibilité :
  - **Vert** — 3 vélos ou plus disponibles
  - **Orange** — 1 ou 2 vélos disponibles
  - **Rouge** — aucun vélo disponible
- Barre de recherche en haut pour filtrer les stations par nom
- Tirer vers le bas pour rafraîchir les données
- Appuyer sur un marqueur pour voir le détail de la station

### Détail d'une station
- Nombre de vélos mécaniques disponibles
- Nombre de vélos électriques disponibles
- Nombre de places libres (docks)
- Bouton pour ajouter ou retirer la station des favoris

### Favoris
- Liste de toutes vos stations sauvegardées
- Données consultables hors connexion (dernière mise à jour connue)
- Appuyer sur une carte pour voir le détail
- Icône poubelle pour retirer un favori
- Tirer vers le bas pour rafraîchir

### Proches
- Affiche les stations dans un rayon autour de votre position actuelle
- Les stations sont triées par distance croissante
- La distance est affichée en mètres (en dessous de 1 km) ou en kilomètres
- Nécessite l'autorisation de localisation

### Réglages
- Modifier le rayon de recherche des stations proches (100 m, 500 m, 1 km, 2 km)
- Le rayon est sauvegardé automatiquement

---

## Première utilisation

1. Lancer l'application — la carte se charge automatiquement
2. Aller dans l'onglet **Proches** et autoriser la localisation quand demandé
3. Naviguer sur la carte et appuyer sur une station pour la mettre en favori

---

## En cas de problème

| Problème | Solution |
|---|---|
| Carte vide ou données anciennes | Tirer vers le bas pour rafraîchir |
| "Position introuvable" | Vérifier que le GPS est activé et retenter |
| Aucune station dans les Proches | Vérifier le rayon dans les Réglages |
| Pas de connexion | Les favoris restent disponibles hors ligne |

---

## Données

Les données proviennent de l'API officielle Vélib' Métropole (GBFS 1.0) et sont mises à jour en temps réel lors de chaque rafraîchissement.
