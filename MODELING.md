# Modeling 
This file contains UML diagrams related to the application. 

## Class diagram
The model shows the relation and the structure of the application using object oriented programming principles. It also shows the principles of the MVVM architecture, for example relation between the viewmodels and the screens. 

- [Class diagram](/UML/klassediagram.png)


## Sequence diagram

The model shows how the cache is being used when opening the application. It shows the process of fetching the data from the cache and showing it for the user. 
- [Sequence diagram Open application](/UML/Sekvensdiagram_First.png)

The model shows the process of searching for a specific place using the searchbar, and how the application reacts if there is no internet. 
- [Sequence diagram Using the searchbar](/UML/Sekvensdiagram-1.png) 

The model shows how the application collects the weather forecast when clicking on a suggestion in the searchbar. It also shows how the suggestion is stored in the cache. 
- [Sequence diagram Clicking on searchbar suggestion](/UML/Sekvensdiagram_clicking.png)


## Activity diagram


The model shows the users choices when navigating through the application and how one interaction with the application could look like. 
- [Activity diagram](/UML/Aktivitetsdiagram_VaerSmart.png)

## Use case diagram
The model shows some use cases and what the users can interact with and what the actors are involved in. 

- [Use case diagram](/UML/UseCaseDiagram.jpeg)

### Important use cases

- **Opening the app**: When the user opens the app it automatically checks if the internet is available. If there is internett it collects the weather data from the services that MET provides. If there is no internet then the user will be notified with a snackbar. 

- **Using the search bar**: When using the search bar the user can choose to either search for a new place or pick a stored suggestion from recents (if any). If the user choose to click on a suggestion from recents it will show the data from the services that MET provides, only if internet is available. Else it will show a snackbar for no internet. If the user search for a new place it connects to OpenStreetMap API and fetch the results using what has been searched. When the user clicks on the suggestion that comes with the search it will either fetch the data from MET and save the suggestion in recents, or will also show a no internet snack bar if there is no internet. 

## MVVM model
This model shows the MVVM layers in the application. It shows the relation between the screens, viewmodels, repositories and datasources.

- [MVVM model](/UML/MVVM-Slutt.png)
