pembuat(terry, shrdlu).
pembuat(bill, lunar).
pembuat(roger, sam).
pembuat(gottlob, begriffsschrift).
pembuat(bertrand, principia).
pembuat(alfred, principia).

buku(begriffsschrift).
buku(principia).

program(lunar).
program(sam).
program(shrdlu).

% ATURAN (RULES)
% ==========================================

% Seseorang adalah penulis jika dia pembuat sesuatu dan sesuatu itu adalah buku.
penulis(X) :- 
    pembuat(X, Y), 
    buku(Y).

% Pengarang beserta bukunya dengan predikat penulisbuku(X, Y)
penulisbuku(X, Y) :- 
    pembuat(X, Y), 
    buku(Y).