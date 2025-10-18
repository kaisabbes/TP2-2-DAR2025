Étendre l’application précédente pour permettre l’envoi et la réception d’objets Java sérialisés.

Le client ne transmet plus une chaîne de texte, mais un objet Operation contenant :

Le premier opérande,
L’opérateur (+, -, *, /),
Le deuxième opérande.

Le serveur reçoit cet objet, extrait les valeurs, effectue le calcul et renvoie le résultat (un double) au client.
