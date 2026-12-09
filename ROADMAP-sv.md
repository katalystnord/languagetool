# Swedish in LanguageTool: roadmap

Updated 2026-12-09. What we are working on in this fork, and what we plan
to send upstream. The commit history of `sv-improvements` is the changelog:
every rule and fix lands there first, with its evidence in the commit
message.

If you work on Swedish upstream too, open an issue on this fork or write to
us before starting on something listed here, and we will do the same before
touching rules you maintain.

## 1. Upstream pull requests

Open now, one rule each, as a first test of the review process:

- [#12405](https://github.com/languagetool-org/languagetool/pull/12405)
  `PREDIKATIV_KONGRUENS`, predicative adjective agreement
- [#12406](https://github.com/languagetool-org/languagetool/pull/12406)
  `V2_INVERSION_BISATS`, verb second after a fronted subordinate clause

The rest is cut into branches from upstream `master`, each passing the
Swedish tests there. We send them in this order, split smaller if the
maintainers prefer:

| Order | Branch | Contents | Status |
|---|---|---|---|
| 1 | `sv-pr-word-order` | Verb second, adverb placement in subordinate clauses | ready |
| 2 | `sv-pr-verbs` | Verb forms after modals, "att" and "ha" | ready |
| 3 | `sv-pr-pronouns` | de/dem, reflexive possessives | ready |
| 4 | `sv-pr-fixed-expressions` | Fixed expressions, compound hyphens, genitive apostrophe | ready |
| 5 | `sv-pr-np-gender` | Gender agreement in noun phrases | ready |
| 6 | `sv-pr-np-definiteness` | Definiteness and number agreement | ready |
| 7 | `sv-pr-dictionary` | Tagger and synthesizer dictionary with SALDO (CC BY 4.0) | ready |
| 8 | `sv-pr-after-dictionary` | Agreement rules that need the readings from 7 | ready |
| 9 | `sv-pr-java-rules` | Six Java rules, including LIX readability (needs 7) | ready |
| 10 | `sv-pr-hunspell` | Spelling dictionary from Daniel Nylander's hunspell-sv, with credit | ready |
| 11 | not cut yet | 57 n-gram confusion pairs | needs a Swedish n-gram index upstream |

The n-gram index and the corpus it is built from are public:
[sv-ngram-index](https://huggingface.co/datasets/katalystnord/sv-ngram-index),
[sv-ngram-corpus](https://huggingface.co/datasets/katalystnord/sv-ngram-corpus).

Rules 5, 6 and 8 sit next to the existing `JJ.OCH_*` rules. The branches
already use upstream's current `JJ.OCH_n-ord.NN` (#12262).

## 2. Next on the rules

In rough order:

- **False positives first.** On the SweLL learner corpus, `DE_DEM` fires on
  corrected text as often as on errors, and the older `BISATSORDFOLJD_ATT`
  fires on corrected text about half as often as on errors. We will tighten
  both before adding new rules nearby.
- **Spelling.** On the same corpus our spelling rule flags slightly fewer
  real errors than upstream's. To be examined before the hunspell PR goes in.
- **Verb second after a fronted clause with two verbs** ("Om du inte trodde
  det var viktigt, du skulle ..."). The current rule only takes one verb.
- **Confused parts inside compounds** (huvudverk / huvudvärk), a Swedish
  version of the German `ProhibitedCompoundRule`. Needs the n-gram index.

## 3. Related Swedish work, outside LanguageTool

For context only, not part of the checker: we are also building a Swedish read-aloud voice,
Jenny, for Piper (open-source text to speech), trained on public-domain
LibriVox recordings. Her pronunciation comes from a lexicon of about 1.26
million Swedish words: Braxen 1.0 (Språkbanken Tal, KTH, and MTM,
Apache 2.0) plus the words Braxen lacks taken from the NST lexicon (CC0).
We also offered Swedish abbreviations upstream to espeak-ng (#2729).

## How we check a rule

- Zero hits on the 17,760 sentences of the UD Talbanken and LinES treebanks
  (edited native text). The `Swedish checks` workflow re-runs this and the
  Swedish tests on every push.
- Hits on about a million web sentences read by hand.
- Coverage measured on the SweLL learner corpus, aggregates only, under
  Språkbanken's access terms.
