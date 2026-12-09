# Activitat 06: Espera wait

## 1. Per què s'atura l'execució al cap d'un temps?

Perquè tots els assistents acaben a wait() dins de ferReserva (no queden places) i ningú queda per cancel·lar i fer notifyAll(). És un bloqueig mutu (*deadlock*): el programa no acaba, però deixa d'escriure.

## 2. Canvi de probabilitats

Només canvia la constant de Assistent:

private static final float PROBABILITAT_RESERVA = 0.7f; // 0.3f per al cas invers

if (random.nextFloat() < PROBABILITAT_RESERVA) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}

**70% reserva / 30% cancel·lació:** les places s'omplen de seguida i el programa s'atura abans.

Assistent-3 ha fet una reserva. Places disponibles: 4

Assistent-9 ha fet una reserva. Places disponibles: 3

Assistent-8 ha fet una reserva. Places disponibles: 2

Assistent-7 ha fet una reserva. Places disponibles: 1

Assistent-2 ha fet una reserva. Places disponibles: 0

[...]

Assistent-1 ha fet una reserva. Places disponibles: 0

Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0


**30% reserva / 70% cancel·lació:** hi ha més intents de cancel·lar sense reserva i tarda més, però també s'acaba aturant.

Assistent-0 ha fet una reserva. Places disponibles: 4

Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4

Assistent-3 ha fet una reserva. Places disponibles: 3

[...]

Assistent-1 ha cancel·lat una reserva. Places disponibles: 1

Assistent-5 ha fet una reserva. Places disponibles: 0

Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0

## 3. Per què cal la llista i no només una variable de reserves?

Perquè cancelaReserva ha de saber si aquest assistent concret té reserva. Amb només un comptador, qui no hagués reservat podria cancel·lar i les places superarien el màxim.