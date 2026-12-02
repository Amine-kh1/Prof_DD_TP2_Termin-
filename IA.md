1. Traducteur
- Problème rencontré — Comprendre comment le rôle « Traducteur », sélectionné sur la page JSF, arrive jusqu’à Gemini.
- Raison de l’utilisation de l’IA — Comprendre le lien entre le choix sur la page, le backing bean et la mémoire.
- Prompt utilisé —comment je peux commprendre le lien entre le choix sur la page, le backing bean et la mémoire avec meilleur explication
- Réponse de l’IA — Au début de la conversation, Bb.envoyer() appelle setSystemRole(). Cette méthode vide la mémoire, puis y ajoute le rôle sous forme de SystemMessage. Ensuite, LlmClient envoie la question à Gemini.
- Ce que j’ai appris · J’ai compris que le choix « Traducteur » agit dès le premier message parce que le rôle est ajouté à la mémoire avant l’envoi de la question.



2. « Nouveau chat »
- Problème rencontré — Comprendre comment Gemini retrouve une information donnée plus tôt et pourquoi elle disparaît après « Nouveau chat ».
- Raison de l’utilisation de l’IA — Comprendre ce que JSF conserve pendant une conversation.
- Prompt utilisé — explique cela: Comprendre comment Gemini retrouve une information donnée plus tôt et pourquoi elle disparaît après « Nouveau chat »
- Réponse de l’IA — Bb a la portée @ViewScoped et conserve son client pendant la conversation. Le client garde jusqu’à 20 messages. « Nouveau chat » ouvre une nouvelle vue avec un nouveau Bb et un nouveau client, dont la mémoire est vide.
- Ce que j’ai appris  J’ai compris que « Nouveau chat » remet aussi la mémoire à zéro, parce qu’il démarre avec un nouveau client.

3.  Assistant.chat()
- Problème rencontré — Comprendre comment Assistant.chat() fonctionne alors qu’`Assistant` est une interface.
- Raison de l’utilisation de l’IA — Identifier quelle partie du code effectue l’appel à Gemini.
- Prompt utilisé — J'ai pas compris explique moi (code avec  Assistant.chat())
- Réponse de l’IA — AiServices.builder(Assistant.class) crée une implémentation de l’interface. Quand LlmClient appelle assistant.chat(question), LangChain4j utilise le modèle Gemini et la mémoire configurés.
- Ce que j’ai appris ·J’ai compris que l’interface déclare la méthode chat et que LangChain4j fournit le code qui l’exécute.
