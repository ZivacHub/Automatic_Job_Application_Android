package com.example.poslovi.model

val sampleJobs = listOf(
    Job(
        id = 1,
        title = "Konobar/ica u kafiću",
        employer = "Kafić Luna",
        city = "Osijek",
        payText = "7,50 €/sat",
        travelMinutes = 12,
        score = 92,
        channel = JobChannel.EMAIL,
        description = "Tražimo studenta ili studenticu za rad vikendom u kafiću u centru grada. Radno vrijeme je " +
            "petkom i subotom od 16 do 24 sata. Iskustvo nije potrebno, uhodat ćemo Vas.",
        reasons = listOf(
            "Vrsta posla koju tražite: ugostiteljstvo",
            "12 min pješice od: Dom",
            "Plaća 7,50 €/sat",
            "Objavljeno prije 15 min"
        ),
        email = "posao@kafic-luna.example",
        phone = null,
        originalUrl = "https://example.com/oglasi/konobar-kafic-luna"
    ),
    Job(
        id = 2,
        title = "Dostavljač/ica hrane",
        employer = "Brza Dostava Osijek",
        city = "Osijek",
        payText = "8,00 €/sat",
        travelMinutes = 15,
        score = 88,
        channel = JobChannel.PHONE,
        description = "Dostava toplih obroka po gradu, najčešće u večernjim satima. Potreban je bicikl ili " +
            "vlastiti auto. Rad po rasporedu koji dogovaramo tjedno.",
        reasons = listOf(
            "Vrsta posla koju tražite: dostava",
            "15 min biciklom od: Dom",
            "Plaća 8,00 €/sat"
        ),
        email = null,
        phone = "031 000 101",
        originalUrl = "https://example.com/oglasi/dostavljac-brza-dostava"
    ),
    Job(
        id = 3,
        title = "Skladištar na pola radnog vremena",
        employer = "Logistika Istok",
        city = "Osijek",
        payText = "6,80 €/sat",
        travelMinutes = 25,
        score = 75,
        channel = JobChannel.EMAIL,
        description = "Zaprimanje i slaganje robe u skladištu, rad u jutarnjoj smjeni. Potrebna je fizička " +
            "spremnost. Moguće je raditi tri do četiri dana u tjednu.",
        reasons = listOf(
            "Vrsta posla koju tražite: skladište",
            "25 min autobusom od: Dom",
            "Plaća 6,80 €/sat"
        ),
        email = "kadrovska@logistika-istok.example",
        phone = null,
        originalUrl = "https://example.com/oglasi/skladistar-logistika-istok"
    ),
    Job(
        id = 4,
        title = "Promotor/ica u trgovačkom centru",
        employer = "Promo Studio",
        city = "Osijek",
        payText = "6,50 €/sat",
        travelMinutes = 10,
        score = 81,
        channel = JobChannel.WEBSITE,
        description = "Promocija proizvoda i dijeljenje uzoraka vikendom u trgovačkom centru. Prijava ide preko " +
            "obrasca na internetskoj stranici oglasa.",
        reasons = listOf(
            "Vrsta posla koju tražite: promocije",
            "10 min pješice od: Dom",
            "Plaća 6,50 €/sat"
        ),
        email = null,
        phone = null,
        originalUrl = "https://example.com/oglasi/promotor-promo-studio"
    ),
    Job(
        id = 5,
        title = "Pomoćni radnik/ca u kuhinji",
        employer = "Restoran Slavonija",
        city = "Osijek",
        payText = "7,00 €/sat",
        travelMinutes = 20,
        score = 79,
        channel = JobChannel.EMAIL,
        description = "Priprema namirnica, pranje posuđa i održavanje čistoće kuhinje. Rad u smjenama, " +
            "uključujući vikende. Osiguran je topli obrok.",
        reasons = listOf(
            "Vrsta posla koju tražite: ugostiteljstvo",
            "20 min autobusom od: Dom",
            "Plaća 7,00 €/sat"
        ),
        email = "posao@restoran-slavonija.example",
        phone = null,
        originalUrl = "https://example.com/oglasi/kuhinja-restoran-slavonija"
    ),
    Job(
        id = 6,
        title = "Prodavač/ica",
        employer = "Trgovina Zeleni dućan",
        city = "Osijek",
        payText = "6,90 €/sat",
        travelMinutes = 8,
        score = 84,
        channel = JobChannel.PHONE,
        description = "Rad u maloj trgovini u blizini fakulteta, poslijepodne od 14 do 20 sati. Javite se " +
            "telefonom i dogovorite razgovor.",
        reasons = listOf(
            "Vrsta posla koju tražite: prodaja",
            "8 min pješice od: Dom",
            "Plaća 6,90 €/sat"
        ),
        email = null,
        phone = "031 000 102",
        originalUrl = null
    ),
    Job(
        id = 7,
        title = "Agent/ica u kontakt centru",
        employer = "Kontakt Servis",
        city = "Osijek",
        payText = "7,20 €/sat",
        travelMinutes = 18,
        score = 70,
        channel = JobChannel.EMAIL,
        description = "Primanje poziva korisnika i odgovaranje na upite. Potrebno je dobro poznavanje hrvatskog " +
            "jezika i osnovno računalo. Edukacija je plaćena.",
        reasons = listOf(
            "Vrsta posla koju tražite: kontakt centar",
            "18 min autobusom od: Dom",
            "Plaća 7,20 €/sat"
        ),
        email = "prijave@kontakt-servis.example",
        phone = null,
        originalUrl = "https://example.com/oglasi/agent-kontakt-servis"
    ),
    Job(
        id = 8,
        title = "Animator/ica na dječjim rođendanima",
        employer = "Maštaonica",
        city = "Osijek",
        payText = "8,50 €/sat",
        travelMinutes = 22,
        score = 66,
        channel = JobChannel.WEBSITE,
        description = "Vođenje igara i radionica na dječjim rođendanima subotom i nedjeljom. Poželjno je " +
            "iskustvo u radu s djecom. Prijava preko internetske stranice.",
        reasons = listOf(
            "Vrsta posla koju tražite: animacija",
            "22 min autobusom od: Dom",
            "Plaća 8,50 €/sat"
        ),
        email = null,
        phone = null,
        originalUrl = "https://example.com/oglasi/animator-mastaonica"
    ),
    Job(
        id = 9,
        title = "Recepcioner/ka u hostelu",
        employer = "Hostel Dunav",
        city = "Osijek",
        payText = "7,30 €/sat",
        travelMinutes = 14,
        score = 77,
        channel = JobChannel.EMAIL,
        description = "Prijava i odjava gostiju, odgovaranje na upite i vođenje jednostavne evidencije. Potrebno " +
            "je poznavanje engleskog jezika. Rad u smjenama.",
        reasons = listOf(
            "Vrsta posla koju tražite: recepcija",
            "14 min autobusom od: Dom",
            "Plaća 7,30 €/sat"
        ),
        email = "info@hostel-dunav.example",
        phone = null,
        originalUrl = "https://example.com/oglasi/recepcija-hostel-dunav"
    ),
    Job(
        id = 10,
        title = "Anketar/ica na terenu",
        employer = "Istraživački centar",
        city = "Osijek",
        payText = "6,40 €/sat",
        travelMinutes = 30,
        score = 58,
        channel = JobChannel.WEBSITE,
        description = "Provođenje kratkih anketa među građanima tijekom radnih dana. Rad je fleksibilan, a plaća " +
            "se obračunava po satu. Prijava preko internetskog obrasca.",
        reasons = listOf(
            "Vrsta posla nije na vašem popisu",
            "30 min autobusom od: Dom",
            "Plaća 6,40 €/sat"
        ),
        email = null,
        phone = null,
        originalUrl = "https://example.com/oglasi/anketar-istrazivacki-centar"
    ),
    Job(
        id = 11,
        title = "Radnik/ca na blagajni",
        employer = "Market Središte",
        city = "Osijek",
        payText = "6,90 €/sat",
        travelMinutes = 9,
        score = 83,
        channel = JobChannel.PHONE,
        description = "Rad na blagajni u marketu u središtu grada, poslijepodnevna smjena. Potrebna je točnost i " +
            "ljubaznost prema kupcima.",
        reasons = listOf(
            "Vrsta posla koju tražite: prodaja",
            "9 min pješice od: Dom",
            "Plaća 6,90 €/sat"
        ),
        email = null,
        phone = "031 000 103",
        originalUrl = "https://example.com/oglasi/blagajna-market-srediste"
    ),
    Job(
        id = 12,
        title = "Pomoć u uredu i arhivi",
        employer = "Računovodstvo Pro",
        city = "Osijek",
        payText = "6,60 €/sat",
        travelMinutes = 16,
        score = 72,
        channel = JobChannel.EMAIL,
        description = "Sortiranje i skeniranje dokumenata te unos podataka u računalo. Rad nekoliko sati dnevno, " +
            "a raspored se dogovara prema Vašim obvezama na fakultetu.",
        reasons = listOf(
            "Vrsta posla koju tražite: uredski poslovi",
            "16 min autobusom od: Dom",
            "Plaća 6,60 €/sat"
        ),
        email = "posao@racunovodstvo-pro.example",
        phone = null,
        originalUrl = "https://example.com/oglasi/ured-racunovodstvo-pro"
    )
)
