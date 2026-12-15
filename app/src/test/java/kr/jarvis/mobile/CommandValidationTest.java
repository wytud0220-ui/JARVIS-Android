package kr.jarvis.mobile;
import org.junit.Test;
import static org.junit.Assert.*;
public class CommandValidationTest {
 @Test public void validList() throws Exception { MainActivity.validate("{\"version\":1,\"steps\":[{\"tool\":\"list_files\",\"args\":{}}]}"); }
 @Test public void validPath() throws Exception { MainActivity.validate("{\"version\":1,\"steps\":[{\"tool\":\"read_text\",\"args\":{\"path\":\"sample.txt\"}}]}"); }
 private void rejects(String raw) { try { MainActivity.validate(raw); } catch(Exception expected) { return; } fail("Invalid command accepted"); }
 @Test public void invalidVersion(){ rejects("{\"version\":\"1\",\"steps\":[]}"); }
 @Test public void emptySteps(){ rejects("{\"version\":1,\"steps\":[]}"); }
 @Test public void unknownTool(){ rejects("{\"version\":1,\"steps\":[{\"tool\":\"exec\",\"args\":{}}]}"); }
 @Test public void missingPath(){ rejects("{\"version\":1,\"steps\":[{\"tool\":\"read_text\",\"args\":{}}]}"); }
 @Test public void malformed(){ rejects("not JSON"); }
 @Test public void extraArgs(){ rejects("{\"version\":1,\"steps\":[{\"tool\":\"list_files\",\"args\":{\"path\":\"x\"}}]}"); }
}
