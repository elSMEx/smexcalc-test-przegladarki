# smexcalc-test-przegladarki

Statyczna strona testowa dla SMExCalc (wersja 2, D010). Wyłącznie dane syntetyczne, bez pól na dane pacjentów.

Sprawdza:
- funkcje przeglądarki: JavaScript, WebAssembly, pamięć przeglądarki, PDF, druk,
- pracę offline (service worker, manifest PWA),
- aktualizację do nowej wersji,
- silnik syntetyczny z Kotlin Multiplatform: te same wektory na JVM i w przeglądarce.

Polityka CSP pozwala łączyć się tylko z własnym adresem. Brak analityki i zewnętrznych zasobów.

## Pliki
- `index.html`, `sw.js`, `manifest.webmanifest`, `version.json`, ikony: strona.
- `engine.js`: silnik skompilowany z `kmp/` (Kotlin/JS).
- `vectors.js`: wyniki oczekiwane z JVM.
- `kmp/`: projekt Kotlin Multiplatform. Przebudowa: `kmp/build-site.sh`.

Wzór w silniku jest syntetyczny i nie ma znaczenia medycznego.
