% --- TERMINAL ---
determiner([D], determinan(D)) :- 
    member(D, [seorang, para, beberapa]).

noun([N], katabenda(N)) :- 
    member(N, [dokter, perawat, pasien, obat, resep, suntikan, infus]).

verb([V], katakerja(V)) :- 
    member(V, [memeriksa, memberikan, meminum, menebus, menyuntikkan]).

adverb([K], keterangan(K)) :- 
    member(K, [kemarin, tadi, pagi, sekarang]).

% --- NON-TERMINAL ---
noun_phrase(NP, subyek(DTree, NTree)) :- 
    determiner(D, DTree), noun(N, NTree), append(D, N, NP).
noun_phrase(NP, subyek(NTree)) :- 
    noun(NP, NTree).

noun_phrase_obj(NP, obyek(DTree, NTree)) :- 
    determiner(D, DTree), noun(N, NTree), append(D, N, NP).
noun_phrase_obj(NP, obyek(NTree)) :- 
    noun(NP, NTree).

verb_phrase(VP, predikat(VTree, NTree)) :- 
    verb(V, VTree), noun_phrase_obj(N, NTree), append(V, N, VP).
verb_phrase(VP, predikat(VTree)) :- 
    verb(VP, VTree).

% --- RULES KALIMAT ---
% Kalimat dengan Keterangan (S-P-K atau S-P-O-K)
sentence(S, kalimat(NPTree, VPTree, AdvTree)) :- 
    noun_phrase(NP, NPTree), 
    append(NP, Rest, S),      
    verb_phrase(VP, VPTree), 
    append(VP, Adv, Rest),    
    adverb(Adv, AdvTree).

% Kalimat tanpa Keterangan (S-P atau S-P-O)
sentence(S, kalimat(NPTree, VPTree)) :- 
    noun_phrase(NP, NPTree), 
    append(NP, VP, S),
    verb_phrase(VP, VPTree).