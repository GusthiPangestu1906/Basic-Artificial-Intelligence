lelaki(anto). lelaki(deni). lelaki(budi). lelaki(rudi). lelaki(hadi). lelaki(andi).

wanita(wati). wanita(ita). wanita(ida). wanita(dina). wanita(rita).

ortu(anto, ita). ortu(anto, budi). ortu(anto, ida).
ortu(wati, ita). ortu(wati, budi). ortu(wati, ida).

ortu(deni, hadi). ortu(ita, hadi).

ortu(budi, dina).

ortu(ida, andi). ortu(ida, rita).
ortu(rudi, andi). ortu(rudi, rita).

% ATURAN/RULES
% ==========================================================

% putra & putri
putra(Anak, Orangtua) :- ortu(Orangtua, Anak), lelaki(Anak).
putri(Anak, Orangtua) :- ortu(Orangtua, Anak), wanita(Anak).

% saudara kandung (laki-laki & perempuan)
saudara_laki_laki(X, Y) :- ortu(P, X), ortu(P, Y), lelaki(X), X \== Y.
saudara_perempuan(X, Y) :- ortu(P, X), ortu(P, Y), wanita(X), X \== Y.

% kakek & nenek
kakek(K, Cucu) :- ortu(K, P), ortu(P, Cucu), lelaki(K).
nenek(N, Cucu) :- ortu(N, P), ortu(P, Cucu), wanita(N).

% cucu
cucu(C, G) :- ortu(G, P), ortu(P, C).

% paman & bibi (saudara dari orang tua)
paman(P, Keponakan) :- ortu(Ortu, Keponakan), saudara_laki_laki(P, Ortu).
bibi(B, Keponakan) :- ortu(Ortu, Keponakan), saudara_perempuan(B, Ortu).