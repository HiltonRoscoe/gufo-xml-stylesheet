# gUFO-Associating Style Sheets with XML documents

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/xmlss#`. Turtle prefix `xmlss`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary. Glossary generation, content-model automata, and infoset lowering are not part of the harness. Add them here only when this specification needs them.


Pin: Associating Style Sheets with XML documents Version 1.0 (Second Edition), W3C Recommendation 28 October 2010, in `references/REC-xml-stylesheet-20101028.html`. The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file in `references/` and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`. The recommendation uses lowercase requirement words, so the provision table is empty. `gufo-harness-html` is a test dependency. A PDF edition adds `com.hiltonroscoe.gufo:gufo-harness-pdf` and is not part of that comparison.

The spine imports gUFO, markup, and `https://hiltonroscoe.com/ns/gufo/iri#` (RFC 3987, January 2005). The href is an IRI individual. This ontology does not declare a second IRI class. The XML bibliographic entry is November 2008 at the undated latest-version IRI, so XML is a citation plus `markup:alignsWith`, not an import. The processing instruction is not a style sheet and not an XSLT template. The association is a relator between the document and the style sheet.


```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `xmlss:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.


```
references/REC-xml-stylesheet-20101028.html
ontology/foundational.ttl         spine. Imports gUFO, markup, and the IRI ontology. No domain class
ontology/association.ttl          instruction, style sheet, association, pseudo-attributes
ontology/association-abox.ttl     examples, including the href individuals
ontology/alignment.ttl            markup:alignsWith for the document and the processing instruction
ontology/citations.ttl            edition records. Not imported by the spine
ontology/clauses.ttl              leaf manifest
ontology/coverage.ttl             one Coverage- entry per leaf
ontology/extracted-manifest.txt   re-extraction of the pinned HTML
ontology/provisions.tsv           empty requirement table
cq/                               competency-question catalogs the gate executes
docs/clause-map.md                clause to phase map
eventb/                           Camille developments and the Event-B registry
tests are under src/test/java
ci/gate.ps1
```

## Event-B

The closure document for the encoded clauses is `https://hiltonroscoe.com/ns/gufo/xmlss#association`. It imports the spine, and the spine imports gUFO, `https://hiltonroscoe.com/ns/gufo/markup#`, and `https://hiltonroscoe.com/ns/gufo/iri#`. gUFO-markup has no Event-B model; its README on main records that it stays unrefined. gUFO-RFC 3987 has no Event-B model; its README on main records that RFC 3987 behavior stays in OWL. `xmlss:hasHref` stays a functional link to `iri:IRI`. This ontology does not import `https://hiltonroscoe.com/ns/gufo/xml#`. The XML machines are not carriers. An alignment triple is not an import.

Three developments state the transitions. Each concrete event repeats the abstract guards and sets a flag. The gluing invariant is `phase=<after>⇔<flag>=TRUE`.

| Development | Clause | What changes |
|---|---|---|
| `eventb/parse-error/` | 3 | Parsing yields `xmlss:PseudoAttributeParseError` when the string is unmatched, a character reference is illegal, or a name is repeated. |
| `eventb/parse-success/` | 3 | When parsing has not failed, the result is the set of `xmlss:PseudoAttribute` individuals. |
| `eventb/prolog-report/` | 4 | `xmlss:PseudoAttributeReport` delivers that result when the instruction is in the document children. |

The processor and the consuming application share one carrier set, `xmlss:SoftwareModule`. The sample individual plays both roles, so the machine does not split them into disjoint sets. A document-type instruction may be reported or ignored. The edition does not choose, so that sentence is recorded. Character replacement, the productions, the media-type and media-query grammars, the charset registry, a non-empty title, and the external-link order have no closure document, or the after-state is a class this closure does not import. The registry is `eventb/behavior-coverage.ttl`. It does not import the association module.

The Rodin job is `.github/workflows/eventb.yml`. It translates with the harness pin in `ci/upstream.lock`. It is not a required check.

Write the clause map before adding a class. Generation declares no domain class. Do not fill the empty spine with a `gufo:Kind` of `gufo:Object`. For each construct that also exists in another ontology, record import, subclass, alignment, citation, or a shared third ontology in the module comment before the axiom. Modules of this specification import one another. Do not add classes to another specification's namespace.

Each later phase is one module, one A-box, one catalog, and one gate test. A normative production is encoded, or recorded with a rationale that names an expressivity limit.
