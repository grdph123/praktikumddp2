import org.junit.Test;
import static org.junit.Assert.*;

public class AsciiArtTest {

    @Test
    public void testGetArt() {
        String expected = 
            "x:__--__\n" +
            "x:^__^\n" +
            "x:0__0\n" +
            "x:?__?\n";
        assertEquals(expected, AsciiArt.getArt());
    }

    @Test
    public void testMainOutput() {
        // Jalankan main(), pastikan tidak error
        AsciiArt.main(new String[]{});
    }
}
