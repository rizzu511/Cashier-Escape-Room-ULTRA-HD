package toko;

import java.util.NoSuchElementException;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertThrows;

public class CatalogTest {
    public static void testRemoveMengembalikanTrueJikaAdaDanFalseJikaTidakAda() {
        Catalog c = new Catalog();
        c.add(new Item("A1", "Beras", 68000, 5));

        assertEquals(false, c.remove("ZZ"));
        assertEquals(true, c.remove("A1"));
        assertEquals(false, c.remove("A1"));
        assertThrows(NoSuchElementException.class, () -> c.find("A1"));
    }
}
