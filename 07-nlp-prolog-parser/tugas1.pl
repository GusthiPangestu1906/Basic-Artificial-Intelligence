% --- TERMINAL ---
determiner([D], determinan(D)) :- 
    member(D, [seorang, seekor]).

noun([N], katabenda(N)) :- 
    member(N, [manusia, anjing, nasi, daging, air]).

verb([V], katakerja(V)) :- 
    member(V, [makan, minum]).

adverb([K], keterangan(K)) :- 
    member(K, [kemaren, tadi]).

% --- NON-TERMINAL ---
noun_phrase(NP, subyek(DTree, NTree)) :- 
    determiner(D, DTree), 
    noun(N, NTree), 
    append(D, N, NP).

verb_phrase(VP, predikat(VTree, NTree)) :- 
    verb(V, VTree), 
    noun(N, NTree), 
    append(V, N, VP).

% --- RULES KALIMAT ---
% Kalimat dasar (S - P)
sentence(S, kalimat(NPTree, VPTree)) :- 
    noun_phrase(NP, NPTree), 
    verb_phrase(VP, VPTree), 
    append(NP, VP, S).

% Kalimat dengan Keterangan (S - P - K)
sentence(S, kalimat(NPTree, VPTree, AdvTree)) :- 
    noun_phrase(NP, NPTree), 
    verb_phrase(VP, VPTree), 
    adverb(Adv, AdvTree),
    append(NP, VP, Temp),
    append(Temp, Adv, S).