# FORAGE
## initialisaion de l environnement
- creation de ripository (git)
- configuration des dependances(spring initializr)
## database:
### creation table
CREATE TABLE users 
CREATE TABLE client 
CREATE TABLE region 
CREATE TABLE district 
CREATE TABLE commune 
CREATE TABLE demande
CREATE TABLE status 
CREATE TABLE demandestatus 
### insertion donne test
## etapes de developpement
### premier objectif {crud demande}
#### configuration base de donne dans 'application.properties'
`spring.application.name=
spring.datasource.url=
spring.datasource.username=
spring.datasource.password=

spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update`
#### Models
-UserModel
-ClientModel
-RegionModel
-DistrictModel
-CommuneModel
-StatusModel
-DemandeStatusModel
#### Repository
-UserRepository
-ClientRepository
-RegionRepository
-DistrictRepository
-CommuneRepository
-StatusRepository
-DemandeStatusRepository
#### Services
-UserService
-ClientService
-RegionService
-DistrictService
-CommuneService
-StatusService
-DemandeStatusService
#### Controllers
-Usercontroller
-Clientcontroller
-Statuscontroller
-DemandeStatuscontroller
#### views {thymlief}
-DemandeStatus/form.html
-DemandeStatus/list.html

