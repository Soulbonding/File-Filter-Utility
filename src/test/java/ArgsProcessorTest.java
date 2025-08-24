import cli.CmdArgProcessor;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class ArgsProcessorTest {
    @Test
    public void testValidArgs() {
        String[] args = "-s -a -p sample- in1.txt in2.txt".split(" +");
        CmdArgProcessor processor = new CmdArgProcessor(args);
        assertTrue(processor.isValid());
        assertEquals("sample-", processor.getPrefix());
        assertTrue(processor.isAppendMode());
        assertTrue(processor.isShortStatistics());
        assertFalse(processor.isFullStatistics());
        assertEquals(Path.of("in1.txt"), processor.getInputFiles().get(0));
        assertEquals(Path.of("in2.txt"), processor.getInputFiles().get(1));
    }

    @Test
    public void testNoArgumentForOptionsWithArgument() {
        String[] args = "-s -a -o -p sample- in1.txt in2.txt".split(" +");
        CmdArgProcessor processor = new CmdArgProcessor(args);
        assertFalse(processor.isValid());
    }

    @Test
    public void testUnrecognizedOptions() {
        String[] args = "-s -a -x -p sample- in1.txt in2.txt".split(" +");
        CmdArgProcessor processor = new CmdArgProcessor(args);
        assertFalse(processor.isValid());
    }
}
