-- Korisnici
INSERT INTO "web-stranica-za-anketiranje".korisnici (avatar_url, email, ime, prezime, sub) VALUES (null, 'ana@example.com', 'Ana', 'Anić', '047881078227036825473');
INSERT INTO "web-stranica-za-anketiranje".korisnici (avatar_url, email, ime, prezime, sub) VALUES (null, 'marko@example.com', 'Marko', 'Marković', '958881078227206825123');
INSERT INTO "web-stranica-za-anketiranje".korisnici (avatar_url, email, ime, prezime, sub) VALUES (null, 'iva@example.com', 'Iva', 'Ivić', '746881062449336825123');

-- Uloge
INSERT INTO "web-stranica-za-anketiranje".korisnik_uloga (korisnik_id, uloge) VALUES (1, 'KORISNIK');
INSERT INTO "web-stranica-za-anketiranje".korisnik_uloga (korisnik_id, uloge) VALUES (2, 'KORISNIK');
INSERT INTO "web-stranica-za-anketiranje".korisnik_uloga (korisnik_id, uloge) VALUES (3, 'KORISNIK');

-- Ankete
INSERT INTO "web-stranica-za-anketiranje".ankete (autor_id, vrijeme_kreiranja, vrijeme_zatvaranja, naziv, opis) VALUES (1, '2026-12-12 21:36:05.918193', null, 'Anketa 1', 'Opis ankete 1');


-- Pitanja
INSERT INTO "web-stranica-za-anketiranje".pitanja (obvezno, redni_broj, anketa_id, tekst, vrsta_pitanja) VALUES (true, 1, 1, 'Vise ponudenih jedan odgovor, obvezno pitanje', 'ZATVORENO');
INSERT INTO "web-stranica-za-anketiranje".pitanja (obvezno, redni_broj, anketa_id, tekst, vrsta_pitanja) VALUES (false, 2, 1, 'Vise ponudenih vise odgovora, neobvezno pitanje', 'ZATVORENO');
INSERT INTO "web-stranica-za-anketiranje".pitanja (obvezno, redni_broj, anketa_id, tekst, vrsta_pitanja) VALUES (true, 3, 1, 'Otvoreno pitanje, obvezno pitanje', 'OTVORENO');


-- Odgovori
INSERT INTO "web-stranica-za-anketiranje".odgovori (redni_broj, pitanje_id, tekst) VALUES (1, 1, 'a');
INSERT INTO "web-stranica-za-anketiranje".odgovori (redni_broj, pitanje_id, tekst) VALUES (2, 1, 'b');
INSERT INTO "web-stranica-za-anketiranje".odgovori (redni_broj, pitanje_id, tekst) VALUES (3, 1, 'c');
INSERT INTO "web-stranica-za-anketiranje".odgovori (redni_broj, pitanje_id, tekst) VALUES (4, 1, 'd');
INSERT INTO "web-stranica-za-anketiranje".odgovori (redni_broj, pitanje_id, tekst) VALUES (1, 2, 'a');
INSERT INTO "web-stranica-za-anketiranje".odgovori (redni_broj, pitanje_id, tekst) VALUES (2, 2, 'b');
INSERT INTO "web-stranica-za-anketiranje".odgovori (redni_broj, pitanje_id, tekst) VALUES (3, 2, 'c');
INSERT INTO "web-stranica-za-anketiranje".odgovori (redni_broj, pitanje_id, tekst) VALUES (4, 2, 'd');

