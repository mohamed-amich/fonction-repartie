# TP5 : Application Distribuée CORBA - Gestion d'un Compte Bancaire

Ce TP met en place une application distribuée client/serveur basée sur l'architecture CORBA (Common Object Request Broker Architecture) en Java. L'interface distante ainsi que les structures de données (`Compte`, séquence de comptes) sont spécifiées dans un fichier IDL (`Banque.idl`), puis compilées à l'aide de l'outil `idlj` (`-fall`) pour générer les stubs côté client et les squelettes POA côté serveur. Le serveur implémente l'interface distante (`IBanqueRemotePOA`).

## Execution

![image](image.png)
