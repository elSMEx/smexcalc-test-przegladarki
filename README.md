# smexcalc-test-przegladarki

Statyczna strona testowa dla SMExCalc. Sprawdza, czy aplikacja licząca w przeglądarce może działać na komputerze z ograniczeniami administracyjnymi, bez instalacji.

- Brak pól na dane i brak danych pacjentów.
- Polityka CSP blokuje połączenia wychodzące. Strona pobiera z serwera tylko `index.html` i `sw.js`.
- Wyniki zostają na ekranie. Przycisk „Kopiuj wyniki” daje tekst do przekazania.

Źródło: repozytorium SMExCalc, folder `test-przegladarki`, dyskusja D004.
