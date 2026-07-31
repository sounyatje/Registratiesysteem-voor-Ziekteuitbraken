
Praktijkexamen: Registratiesysteem voor Ziekteuitbraken

Kader

Je ontwikkelt een systeem voor een gezondheidsautoriteit 
die de uitbraken van verschillende soorten ziektes wereldwijd monitort en registreert.
Je moet een applicatie bouwen die specifieke uitbraken kan groeperen, 
analyseren en de impact (het aantal patiënten) kan berekenen.

Deel 1: Uitbraak 

Maak een klasse Uitbraak. Een Uitbraak heeft een unieke identificatiecode (String) 
en een actueel aantal geregistreerde patiënten (integer).

Het mag niet mogelijk zijn om een rechtstreekse instantie aan te maken van Uitbraak, 
maar wel van zijn subklassen.

Bij het aanmaken van een Uitbraak moeten de identificatiecode en het aantal patiënten altijd worden meegegeven.

Twee Uitbraak-objecten moeten hetzelfde zijn als hun identificatiecode 
en aantal geregistreerde patiënten dezelfde zijn. (Overschrijf hiervoor de juiste methoden)

Voorzie de volgende overervende klassen:

ViraleUitbraak: Bevat een transmissietype dat enkel één van de volgende waarden mag aannemen: 
DRUPPELS, AEROSOL, BLOED. Gebruik hiervoor een enumeratie (enum).

BacterieleUitbraak: Bevat een indicatie van de gemiddelde incubatietijd in dagen (integer).

ParasitaireUitbraak: Bevat de naam van de vector/drager, bijvoorbeeld "Mug" of "Teek" (tekst).

Maak een interface Meldbaar die de methode stuurAlert() verplicht. 
Zorg dat ParasitaireUitbraak deze interface implementeert (je mag de methode leeg laten).

Test je code: Maak in de main-methode één ViraleUitbraak en twee BacterieleUitbraak-objecten aan.

Deel 2: Collections & Sortering
Maak een klasse Pandemie die ook de interface Meldbaar implementeert. 
Deze klasse bevat een key-value collection (Map)
waarin de bacteriële uitbraken worden gekoppeld aan de verantwoordelijke overheidsinstantie 
of het labo dat de uitbraak opvolgt.

Gebruik het BacterieleUitbraak-object als key, 
en de naam van de verantwoordelijke gezondheidsinstantie (String, bijv. "Sciensano", 
"Zorg en Gezondheid", of "AVIQ") als value.

De Map zelf mag niet automatisch gesorteerd te zijn.

Voorzie de klasse Pandemie van de volgende twee methoden:

berekenTotaalAantalPatienten(): 
Deze methode berekent het totale aantal patiënten van alle bacteriële uitbraken binnen deze pandemie 
en stuurt dit terug.

geefGesorteerdeUitbraken(): Deze methode geeft een ArrayList van alle BacterieleUitbraak-objecten 
(de keys uit de Map) terug, gesorteerd op basis van de incubatietijd (van kort naar lang). 
Zorg ervoor dat sorteren op incubatietijd de natuurlijke manier van ordenen is.
etape par etape en utilisant par la suite javafx
Test je code: Voeg de twee bacteriële uitbraken uit Deel 1 toe aan een Pandemie-object 
en koppel ze elk aan een instantie naar keuze (bijv. één aan "Sciensano" en één aan "Zorg en Gezondheid"). 
Print het totale aantal patiënten uit. Roep daarna geefGesorteerdeUitbraken() aan 
en toon aan dat de resulterende lijst correct gesorteerd is.

Deel 3: Regionaal Beheer & Data
Maak een klasse MonitoringsZone. 
Een zone heeft een zonecode (bijv. "ZONE-EU"), een naam (bijv. "Regio Europa") 
en een lijst van Uitbraak-objecten.

Deze lijst mag duplicate elementen bevatten.

Geef MonitoringsZone de volgende twee methoden:

geefPatientenPerUitbraak: Deze methode krijgt een identificatiecode mee 
en stuurt het aantal patiënten van de bijbehorende uitbraak terug. Indien de code niet aanwezig is in de zone, 
gooit de methode een zelfgemaakte UitbraakNietGevondenException.

archiveerZoneData: Deze methode schrijft het volledige MonitoringsZone-object weg 
naar de schijf d.m.v. serialisatie.

Test je code: Maak een MonitoringsZone aan en voeg er een Virale en een Bacteriële uitbraak aan toe. 
Gebruik daarna de archiveerZoneData-methode om de gegevens op te slaan in een bestand.
```