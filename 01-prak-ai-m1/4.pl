bawahan_langsung(burhan, adi).
bawahan_langsung(bahrun, burhan).
bawahan_langsung(bisrin, burhan).
bawahan_langsung(fahri, bahrun).
bawahan_langsung(farah, bahrun).
bawahan_langsung(ferdi, bisrin).

atasan_langsung(Atasan, Bawahan) :- 
    bawahan_langsung(Bawahan, Atasan).

anak_buah(X, Y) :- 
    bawahan_langsung(X, Y).

anak_buah(X, Y) :- 
    bawahan_langsung(X, P), 
    anak_buah(P, Y).