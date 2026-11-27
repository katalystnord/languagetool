/* LanguageTool, a natural language style checker
 * Copyright (C) 2026 Katalyst Nord AB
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

import org.languagetool.AnalyzedToken;
import org.languagetool.AnalyzedTokenReadings;
import org.languagetool.rules.RuleMatch;
import org.languagetool.rules.patterns.RuleFilter;
import org.languagetool.synthesis.sv.SwedishSynthesizer;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Keeps a match only if the dictionary can produce the form the rule
 * suggests. Arguments: {@code no} (1-based pattern token) and {@code postag}
 * (a regular expression for the wanted form, e.g. {@code NN:OF:PLU:NOM:.*}).
 *
 * Used where a missing form says the word does not take that form at all:
 * a noun with no plural in the dictionary is usually uncountable
 * ("kosmetika", "bulgur") or unknown, so "många kosmetika" is not a
 * number error the checker can fix.
 */
public class SynthesizableFilter extends RuleFilter {

  @Override
  public RuleMatch acceptRuleMatch(RuleMatch match, Map<String, String> args, int patternTokenPos,
                                   AnalyzedTokenReadings[] patternTokens, List<Integer> tokenPositions) throws IOException {
    int no = Integer.parseInt(getRequired("no", args));
    String postag = getRequired("postag", args);
    AnalyzedTokenReadings token = patternTokens[getSkipCorrectedReference(tokenPositions, no)];
    for (AnalyzedToken reading : token) {
      if (reading.getLemma() == null) {
        continue;
      }
      String[] forms = SwedishSynthesizer.INSTANCE.synthesize(reading, postag, true);
      if (forms.length > 0) {
        return match;
      }
    }
    return null;
  }
}
