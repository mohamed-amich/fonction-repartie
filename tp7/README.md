# TP7 · Messagerie asynchrone avec JMS et ActiveMQ

**Mohamed Amich · LSI 3 · Développement d’applications réparties**

Le producteur publie une salutation sur le topic `tp7.salutations`. ActiveMQ la transmet aux consommateurs abonnés. Le broker, le producteur et le consommateur s’exécutent chacun dans un processus Java distinct.

## Compiler le projet

L’exécution présentée ci-dessous utilise le JDK 21, Maven et ActiveMQ Classic 5.19.1. Depuis le dossier de ce README, lancer dans PowerShell :

```powershell
cd .\AmichMohamed_LSI3_DevAppReparties\TP7_JMS
mvn package dependency:copy-dependencies
```

Maven compile les classes dans `target/classes` et copie les bibliothèques dans `target/dependency`. Dans Eclipse, on peut aussi importer le [pom.xml](AmichMohamed_LSI3_DevAppReparties/TP7_JMS/pom.xml) comme projet Maven existant.

## Exécuter dans trois terminaux

Ouvrir trois terminaux dans le dossier `TP7_JMS`. L’ordre de démarrage compte car l’abonnement au topic est non durable.

1. **Broker** — lancer la commande et attendre le message `Broker TP7 actif sur le port 61616`. Le lanceur `BrokerStarter` appelle `EmbededActiveMQ`, qui configure le connecteur TCP sur toutes les interfaces.

   ```powershell
   java -cp "target/classes;target/dependency/*" tp7.BrokerStarter
   ```

2. **Consommateur** — lancer la commande et attendre la ligne `Abonne a tp7.salutations`. Le programme reste en écoute.

   ```powershell
   java -cp "target/classes;target/dependency/*" tp7.JMSConsumer
   ```

3. **Producteur** — publier le message. Un argument facultatif permet de choisir le nom de l’expéditeur, par exemple `tp7.JMSProducer "Groupe LSI 3"`.

   ```powershell
   java -cp "target/classes;target/dependency/*" tp7.JMSProducer
   ```

Pour tester une deuxième publication, relancer le producteur. Pour observer la diffusion, démarrer un deuxième consommateur avant de publier. À la fin du TP, arrêter les consommateurs puis le broker avec `Ctrl+C`.

## Captures d’exécution

**1. Démarrage du broker.** Le message de disponibilité est affiché après le démarrage d’ActiveMQ et de son connecteur sur le port 61616.

![Sortie du broker ActiveMQ après son démarrage](captures/01-broker.png)

**2. Publication et réception.** Les sorties des deux processus montrent le texte `Hello World! From: Mohamed Amich`. L’identifiant JMS identique permet de suivre le même message du producteur jusqu’au consommateur.

![Sorties du producteur et du consommateur avec le même identifiant JMS](captures/02-echange.png)

## Synthèse

Le producteur envoie un `TextMessage` en mode `NON_PERSISTENT`. Sa session est transactionnelle : l’appel à `commit()` valide l’envoi et rend le message disponible aux abonnés. Dans cette session, JMS ignore le paramètre `AUTO_ACKNOWLEDGE`.

Le consommateur utilise une session non transactionnelle avec `AUTO_ACKNOWLEDGE`. Son `MessageListener` reçoit le message de façon asynchrone, puis JMS en accuse réception lorsque le traitement se termine normalement. Le producteur peut donc quitter après la validation de l’envoi, tandis que le consommateur reste disponible pour la publication suivante.
