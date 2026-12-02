# Utilisation de l'IA — TP 2 Web — Khabot

**Brouillon : apprentissages personnels à compléter avant remise.**

Cette synthèse regroupe plusieurs échanges en deux points. J'ai utilisé une IA pour adapter la base du TP0, écrire le client LangChain4j, vérifier l'application, préparer les commits locaux et rédiger le brouillon d'email. Le code du TP a été préparé avant sa publication. Les envois présentent les différentes parties du projet dans l’ordre, avec les dates réelles de publication.

## 1. Liaison entre JSF et LangChain4j

- **Problème rencontré :** relier le backing bean au client LangChain4j, en conservant le rôle système et la mémoire de la conversation.
- **Raison de l'utilisation de l'IA :** j'ai demandé de l'aide pour adapter la base du TP0 aux consignes du TP2.
- **Prompt utilisé :** « voila le TP 2 fais la meme chose sans push dans github: http://richard.grin.free.fr/emsi/rabat-ia/tp/tp2-langchain4j/index.html »
- **Réponse de l'IA — extrait :** « Le TP2 comprend deux projets distincts : sept programmes Java à lancer avec `main`, puis une application Web avec LangChain4j. » L'aide a ensuite porté sur l'adaptation de `Bb`, l'écriture de `LlmClient` et d'`Assistant`, ainsi que la configuration du projet.
- **Ce que j'ai appris :** à compléter personnellement après relecture et essais.

## 2. Vérification de l'application et organisation du rendu

- **Problème rencontré :** vérifier le déploiement, la traduction, la mémoire et le bouton « Nouveau chat », puis organiser les fichiers de rendu.
- **Raison de l'utilisation de l'IA :** j'ai demandé de terminer les vérifications et de préparer le rendu.
- **Prompt utilisé :** « Termine »
- **Réponse de l'IA — extrait :** « Je reprends la finalisation du TP2 : je vais vérifier les fichiers et les résultats déjà obtenus, compléter les emails demandés et préparer l'archive. Aucun push sur GitHub. » L'IA a effectué les contrôles automatisés. La servlet et la JSP ont été ajoutées le 28 novembre, puis vérifiées. Lors du contrôle du 2 décembre, le README facultatif et le traitement d'erreur ajouté dans `Bb.envoyer()` ont été retirés. Les exemples TP0 accessibles ont été comparés au projet ; les six liens de correction Web TP2 ont renvoyé une erreur HTTP 403. Les contrôles réels du 2 décembre ont validé la traduction, la mémoire, « Nouveau chat », la question vide, la servlet et la JSP.
- **Ce que j'ai appris :** à compléter personnellement avec ce que j'ai réellement compris et vérifié.
