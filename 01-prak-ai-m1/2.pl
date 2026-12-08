teman_dasar(ani, budi).
suka(ani, pizza).
suka(budi, nasi_pecel).
tidak_suka(budi, pizza).

suka(agus, X) :- makanan(X).
makanan(pizza).
makanan(nasi_pecel).

hobby(andi, membaca).
hobby(budi, travelling).

% Fakta tambahan untuk mendukung aturan nomor 2
bekerjasama(ani, budi).


% a. X dan Y adalah teman jika mereka dapat bekerjasama 
teman(X, Y) :- bekerjasama(X, Y).

% b. X membenci Y jika X tidak suka Y 
membenci(X, Y) :- tidak_suka(X, Y).

% c. X dan Y bermusuhan jika X dan Y tidak menyukai satu sama lain 
bermusuhan(X, Y) :- tidak_suka(X, Y), tidak_suka(Y, X).




