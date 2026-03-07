Aplikacja dostosowana do pracy z bazą PostgreSQL.
W folderze "library" znajduje się plik "schema.sql" tworzący identyczną bazę danych z przykładowymi danymi, na których pracowałem.
Dane połączenia z bazą danych znajdują się w pl.edu.wszib.library.configuration.DatabaseConfig.java

Wybrane zaimplementowane funkcjonalności:
### 1. System wypożyczeń książek
- USER może wypożyczyć dostępną książkę
- USER może zobaczyć swoje aktywne wypożyczenia
- USER może zwrócić książkę
- Książka wypożyczona nie jest dostępna dla innych
- Historia wypożyczeń (opcjonalnie)

### 2. Kategorie książek
- Przypisywanie książek do kategorii (np. Fantasy, Sci-Fi, Kryminał, Historia)
- Filtrowanie książek po kategorii
- ADMIN może zarządzać kategoriami (dodawać, edytować, usuwać)

### 5. Rozbudowana wyszukiwarka
- Wyszukiwanie po wielu kryteriach jednocześnie (tytuł, autor, rok, kategoria)
- Sortowanie wyników (alfabetycznie, po roku wydania)
- Paginacja wyników (wyświetlanie po X książek na "stronę")
