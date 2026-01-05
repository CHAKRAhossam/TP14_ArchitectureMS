# TP14 - Client Android SOAP avec kSOAP2

## Description

Application Android native en **Kotlin** permettant de consommer un service web SOAP. Cette application mobile offre une interface Material Design pour la gestion de comptes bancaires.

## DEMO

<img width="1280" height="690" alt="image" src="https://github.com/user-attachments/assets/f0cce060-0012-4f70-b6dd-6130c898a6a3" />
<img width="1280" height="689" alt="image" src="https://github.com/user-attachments/assets/8445dd36-2ef6-4904-bfc0-8ecd05ed89df" />
<img width="1280" height="689" alt="image" src="https://github.com/user-attachments/assets/a6721e65-b90a-4b06-b984-90172adca115" />
<img width="1277" height="688" alt="image" src="https://github.com/user-attachments/assets/e9ff73db-d674-4298-ba07-e871daee931e" />
<img width="1280" height="689" alt="image" src="https://github.com/user-attachments/assets/6ee9cc6a-9774-435b-a920-8326142d0118" />
<img width="1278" height="689" alt="image" src="https://github.com/user-attachments/assets/fc557a18-c381-4c5b-9e53-df4a44edfed2" />
<img width="1280" height="688" alt="image" src="https://github.com/user-attachments/assets/23469173-ad4a-4285-8bec-a8c7f23e732f" />
<img width="1279" height="688" alt="image" src="https://github.com/user-attachments/assets/5211fbd9-7cde-46c7-aeaf-1604d480aa21" />
21" />


## Architecture

```
Android Client (kSOAP2) <---> SOAP/XML <---> Spring Boot + Apache CXF
```

## Technologies

| Composant | Technologie |
|-----------|-------------|
| Langage | Kotlin |
| Interface | Material Design 3 |
| Client SOAP | kSOAP2 |
| Asynchrone | Coroutines |
| Liste | RecyclerView |

## Structure

```
app/src/main/java/ma/projet/soapclient/
 MainActivity.kt           # Ecran principal
 adapter/CompteAdapter.kt  # Adaptateur RecyclerView
 beans/Compte.kt           # Modele de donnees
 ws/Service.kt             # Client SOAP kSOAP2
```

## Fonctionnalites

- Lister tous les comptes bancaires
- Creer un nouveau compte (COURANT ou EPARGNE)
- Supprimer un compte existant
- Interface Material Design
- Operations asynchrones avec Coroutines

## Configuration

URL du service dans ws/Service.kt :
```kotlin
private val URL = "http://10.0.2.2:8082/services/ws"
```

## Lancement

1. Demarrer le backend SOAP (TP13) sur le port 8082
2. Ouvrir ce projet dans Android Studio
3. Lancer sur un emulateur

## Auteur

CHAKRA Hossam
