// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4, partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:» e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 *     // Perché: un codice che … farebbe … invece di …
 *     @Test
 *     void unNomeCheDiceIlCaso() {
 *         Forza4 p = new Forza4();          // prepara
 *         …                                 // chiama
 *         assertEquals(…, …);               // controlla
 *     }
 *
 * Non copiate i test di Forza4Test: scrivete i vostri.
 *
 * Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest controlla che qui dentro ci
 * siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    /**
     * Un aiuto, se vi serve: gioca le colonne date, una dopo l'altra (comincia ROSSO), in una
     * partita nuova. Per esempio: Forza4 p = giocaTutte(new int[] {0, 0, 1});
     */
    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }

    /**
     * cominciaRosso perchè il gioco ci dice che la prima mossa deve essere fatta
     * da chi ha il colore rosso
     */
    @Test
    void cominciaRosso(){
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
    }
    
    // Perché: un codice che controlla la vittoria solo fino alla riga 4, o che sbaglia con la riga 5 (l'ultima, in alto), non vedrebbe quattro in fila che finiscono nella riga 5 invece di dichiarare vincitore ROSSO.
    @Test
    void vittoriaNellaRigaPiuInAlto() {
        // GIALLO in (0,0) e (1,0); ROSSO in (2,0), (3,0), (4,0), (5,0): l'ultimo disco sta in cima alla colonna
        Forza4 p = giocaTutte(new int[] {1, 0, 2, 0, 0, 3, 0, 3, 0, 4});
        assertFalse(p.isFinita(), "con tre rossi in colonna non è ancora finita");
        assertEquals(5, p.gioca(0), "l'ultimo disco si ferma nella riga 5");
        assertEquals(Disco.ROSSO, p.get(5, 0));
        assertEquals(Disco.ROSSO, p.getVincitore());
        assertTrue(p.isFinita());
    }

    // Perché: un codice che dichiara la vittoria con tre dischi in fila invece di quattro finirebbe la partita troppo presto.
    @Test
    void treInVerticaleNonBastano() {
        Forza4 p = giocaTutte(new int[] {0, 1, 0, 1, 0});   // tre rossi nella colonna 0, due gialli nella 1
        assertFalse(p.isFinita());
        assertNull(p.getVincitore());
        assertEquals(Disco.GIALLO, p.getTurno());
    }

    // Perché: un codice che conta i dischi dello stesso colore in una riga senza richiedere che siano di seguito farebbe vincere ROSSO con R R G R R invece di continuare la partita.
    @Test
    void quattroRossiInterrottiDaUnGiallo() {
        // riga 0: ROSSO in 0, 1, 3, 4 e GIALLO in 2 (che ha anche altri due dischi sopra)
        Forza4 p = giocaTutte(new int[] {0, 2, 1, 2, 3, 2, 4});
        assertNull(p.getVincitore());
        assertFalse(p.isFinita());
        assertEquals(Disco.GIALLO, p.getTurno());
    }

    // Perché: un codice che tratta la griglia come una sola sequenza di caselle farebbe vincere una fila che esce dal bordo destro e rientra da quello sinistro nella riga sopra, invece di non vedere nessun quattro in fila.
    @Test
    void laFilaNonAvvolgeAiBordi() {
        // ROSSO in (0,5), (0,6), (1,0), (1,1): nessuna fila vera
        Forza4 p = giocaTutte(new int[] {5, 0, 6, 1, 0, 3, 1});
        assertNull(p.getVincitore());
        assertFalse(p.isFinita());
    }

    // Perché: un codice che in una partita nuova segna qualche colonna come non valida (per esempio con un controllo sbagliato su 0 o su 6) impedirebbe di giocare invece di accettare tutte le sette colonne.
    @Test
    void inUnaPartitaNuovaTutteLeColonneSonoValide() {
        Forza4 p = new Forza4();
        for (int c = 0; c < 7; c++) {
            assertTrue(p.isValida(c), "la colonna " + c + " deve essere valida");
        }
    }

}
