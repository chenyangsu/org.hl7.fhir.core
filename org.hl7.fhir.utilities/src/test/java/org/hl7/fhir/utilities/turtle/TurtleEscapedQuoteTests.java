package org.hl7.fhir.utilities.turtle;

import org.hl7.fhir.exceptions.FHIRFormatError;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TurtleEscapedQuoteTests {

  private String parseLiteral(String literal) throws FHIRFormatError {
    Turtle ttl = new Turtle();
    ttl.parse("<http://a.example/s> <http://a.example/p> " + literal + " .");
    Assertions.assertEquals(1, ttl.getObjects().size());
    return ((Turtle.TTLLiteral) ttl.getObjects().values().iterator().next().getPredicates().get("http://a.example/p")).getValue();
  }

  // \' and \" are part of the literal's text, not its closing delimiter
  @Test
  void testEscapedQuoteDoesNotCloseLiteral() throws FHIRFormatError {
    Assertions.assertEquals("'", parseLiteral("'\\''"));
    Assertions.assertEquals("a'", parseLiteral("'''a\\''''"));
    Assertions.assertEquals("\"", parseLiteral("\"\\\"\""));
    Assertions.assertEquals("a\"", parseLiteral("\"\"\"a\\\"\"\"\""));
  }

  // after an escaped backslash (\\), the next quote closes the literal
  @Test
  void testQuoteAfterEscapedBackslashClosesLiteral() throws FHIRFormatError {
    Assertions.assertEquals("a\\", parseLiteral("'a\\\\'"));
    Assertions.assertEquals("a\\", parseLiteral("'''a\\\\'''"));
    Assertions.assertEquals("a\\", parseLiteral("\"a\\\\\""));
    Assertions.assertEquals("a\\", parseLiteral("\"\"\"a\\\\\"\"\""));
  }
}
