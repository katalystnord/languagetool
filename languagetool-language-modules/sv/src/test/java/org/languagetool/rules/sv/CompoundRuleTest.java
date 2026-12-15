/* LanguageTool, a natural language style checker 
 * Copyright (C) 2011 Daniel Naber (http://www.danielnaber.de)
 * 
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this library; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin St, Fifth Floor, Boston, MA  02110-1301
 * USA
 */
package org.languagetool.rules.sv;

import org.junit.Before;
import org.junit.Test;
import org.languagetool.JLanguageTool;
import org.languagetool.TestTools;
import org.languagetool.language.Swedish;
import org.languagetool.rules.AbstractCompoundRuleTest;

import java.io.IOException;

public class CompoundRuleTest extends AbstractCompoundRuleTest {

  @Before
  public void setUp() throws Exception {
    lt = new JLanguageTool(new Swedish());
    rule = new CompoundRule(TestTools.getEnglishMessages(), new Swedish(), null);
  }

  @Test
  public void testRule() throws IOException {
    // correct:
    //check(0, "skit-bra");
    check(0, "IP-Adress");
    check(0, "moll-tonart");
    check(0, "e-mail");
    check(0, "källkod");
    check(0, "källkoden");
    check(0, "brandvägg");
    check(0, "integritetspolicy");
    check(0, "lösenordshanterare");
    check(0, "operativsystem");
    check(0, "säkerhetskopia");
    check(0, "säkerhetsuppdatering");
    check(0, "tvåfaktorsautentisering");
    check(0, "webbläsare");
    check(0, "Den används i bland annat Sverige.");
    check(0, "I bland annat Norge är det så.");
    check(0, "Data i bland annat system X behöver skyddas.");
    // incorrect:
    check(1, "skit bra", "skitbra");
    check(1, "skit-bra", "skitbra");
    check(1, "IP Adress", "IP-Adress");
    check(1, "moll tonart", "moll-tonart", "molltonart");
    check(1, "e mail", "e-mail");
    check(1, "käll kod", "källkod");
    check(1, "käll koden", "källkoden");
    check(1, "brand vägg", "brandvägg");
    check(1, "integritets policy", "integritetspolicy");
    check(1, "lösenords hanterare", "lösenordshanterare");
    check(1, "operativ system", "operativsystem");
    check(1, "säkerhets kopia", "säkerhetskopia");
    check(1, "säkerhets uppdatering", "säkerhetsuppdatering");
    check(1, "tvåfaktors autentisering", "tvåfaktorsautentisering");
    check(1, "webb läsare", "webbläsare");
    // one-letter first part, joined form only (SAOL):
    check(1, "i hop", "ihop");
    check(1, "i bland", "ibland");
    check(1, "å sido", "åsido");
    check(1, "I bland", "Ibland");
    // an error right before an antipattern is still found:
    check(1, "Han kom åter igen i bland annat Norge.", "återigen");
  }
  
}
