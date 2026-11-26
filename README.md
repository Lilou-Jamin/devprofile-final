# Profil développeur Compose

## Description
Ce projet a été fait dans le cadre du cours de développement Android avec Jetpack Compose.
Le but était de créer une petite application qui affiche le profil d'un développeur. On y retrouve son nom, son métier, son avatar, une petite description, ses compétences, ses projets, sa disponibilité et une zone de contact. 

## Composants Compose utilisés
- Text
- Button
- Icon
- Image
- Card
- OutlinedTextField

## Layouts utilisés
- Column
- Row
- Box
- Spacer
- Surface

## LazyRow et LazyColumn
J'ai utilisé deux types de listes Lazy dans mon application :
- LazyRow : pour afficher les compétences de manière horizontale. Cela permet d'afficher plusieurs compétences sans prendre trop de place sur l'écran.

- LazyColumn : pour organiser l'ensemble du profil et permettre à l'utilisateur de défiler verticalement lorsque le contenu dépasse la taille de l'écran.

L'avantage des listes Lazy est qu'elles composent principalement les éléments visibles à l'écran ou proches de celui-ci, contrairement à une Column classique qui compose directement tous ses éléments. 

## Choix du thème
Pour le design de l'application, j'ai utilisé Material Design 3 avec une palette de couleurs globalement violette pour ajouter un peu de couleur. 

Le thème se base sur trois éléments :
MaterialTheme.colorScheme : permettant la gestion des couleurs de l'application
MaterialTheme.typography : gère la taille et le style des textes
MaterialTheme.shapes : gère la forme des composants, comme les cards 

L'application possède aussi un thème clair et un thème sombre. 

## Resultat final de l'application
![Screen des previews](previews.png)


## Quelles notions du chapitre Compose UI avez-vous réutilisées dans cette application ? 
J'ai réutilisé plusieurs notions vues lors du premier TP comme :
- Les fonctions @Composable
- Le passage de paramètres entre les composables
- La création de composants réutilisables
- La gestion des espacements avec padding
- L'organisation des éléments avec Column
- L'utilisation de Text, Surface et Button
- La gestion des clics avec les callbacks
- L'accessibilité avec les descriptions de contenu

Ce deuxième TP m'a permis de reprendre mon ancienne application et de l'améliorer avec de nouveaux composants, les listes Lazy et  la personnalisation du thème Material Design 3.
