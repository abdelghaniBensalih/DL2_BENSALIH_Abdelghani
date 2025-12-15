# MailBox Manager

## Description

Ce mini projet implémente un système de gestion de mails desktop en utilisant JavaFX. Il permet de :

1. **Envoyer et recevoir des mails** via protocole SMTP (Gmail)
2. **Classer les mails** par labels (Important, Travail, Personnel, Spam)
3. **Rechercher les mails** par label
4. **Créer automatiquement des dossiers** quand un mail contient le mot "dossier"
5. **Stocker les mails** dans une base de données MySQL

## Classes principales

- **`Mail`** : Modèle représentant un mail avec expéditeur, sujet, contenu et label
- **`MailDAO`** : Accès à la base de données (CRUD) pour inbox, outbox et recherche
- **`DatabaseConfig`** : Configuration et initialisation de la base de données MySQL
- **`SmtpMailSender`** : Envoi de mails via SMTP/Gmail
- **`MailService`** : Service métier centralisant la logique des mails
- **`MailBoxController`** : Contrôleur JavaFX pour l'interface graphique
- **`MailBoxApplication`** : Point d'entrée de l'application

## Technologie utilisée

- **JavaFX** : Interface graphique avec FXML
- **JavaMail API** : Envoi/réception des mails via SMTP
- **JDBC** : Connexion à la base de données
- **MySQL** : Stockage des mails et dossiers

## Triggers

Automatiquement, quand un mail contient le mot "dossier", un enregistrement est ajouté à la table `folders` avec le nom `dossier_<mail_id>`.

## Dépendances

- JavaFX 21.0.6
- JavaMail 1.6.2
- MySQL Connector 8.0.33
