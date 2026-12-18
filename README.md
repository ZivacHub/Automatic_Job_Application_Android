# Poslovi – mobilna aplikacija za studentske poslove

Android aplikacija napisana u Kotlinu s Jetpack Compose-om i Material 3 temom.

Poslovi je mobilna verzija (integracija) web aplikacije "Studentski poslovi" koja je već napravljena: https://github.com/ZivacHub/student-job-assistant. Web aplikacija skuplja oglase za studentske poslove, ocjenjuje ih i priprema prijavu poslodavcu. Ovdje se ne prepisuje cijela web aplikacija u Kotlin, nego se gradi mobilni dio uz nju.

## Verzija 1

Prva verzija je kostur aplikacije s probnim podacima (oglasi, tvrtke i kontakti su izmišljeni). Ostale funkcije dolaze u sljedećim verzijama.

- Popis od 12 probnih oglasa s ocjenom.
- Pretraživanje oglasa po naslovu.
- Filtriranje prema načinu prijave (e-mail, telefon, stranica).
- Označavanje oglasa kao prijavljenog.
- Ekran s detaljima oglasa i povratak na popis.
- Svijetla i tamna tema prema postavci sustava.

Snimke zaslona s mobitela (Samsung Galaxy S22, tamna tema):

<img src="docs/slike/popis.png" alt="Popis oglasa" width="300"> <img src="docs/slike/detalji.png" alt="Detalji oglasa" width="300">

## Teme s laboratorijskih vježbi

| Vježba | Što je u aplikaciji |
|---|---|
| LV5 | data class, null safety, Column, Row, Card, Text, Spacer, Checkbox, LinearProgressIndicator, Button |
| LV6 | remember, rememberSaveable, LazyColumn, LazyRow, OutlinedTextField, pretraživanje, FilterChip, slika pored naslova |
| LV7 | NavHost, ruta s argumentom, povratak, ekran s detaljima |
| LV8 | vlastita Material 3 tema (svijetla i tamna) |

## Pokretanje

Otvoriti mapu projekta u Android Studiju, pričekati da Gradle završi sinkronizaciju i pritisnuti Run.
