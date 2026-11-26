# Clause map

Pin: Associating Style Sheets with XML documents Version 1.0 (Second Edition), W3C Recommendation 28 October 2010. File `references/REC-xml-stylesheet-20101028.html`. Namespace `https://hiltonroscoe.com/ns/gufo/xmlss#`, prefix `xmlss`.

The extractor's section ids are not the recommendation's clause numbers. Headings without ids take the previous `id`. Those ids are `dt-application` for section 3, `dt-parsing-result` for its productions heading, `dt-value` for section 4, `dt-xml-stylesheet` for its production heading, `PA-alternate` for appendix A, and `xslt` for appendix B. The HTML production tables did not match the extractor, so `ontology/extracted-manifest.txt` lists no productions. The leaves below use the recommendation's own numbers.

| Clause | Phase | Status | Term |
| --- | --- | --- | --- |
| 1 Introduction | P2 | recorded | examples only |
| 2 Conformance | P2 | encoded | `xmlss:XmlStylesheetLanguage`, `xmlss:ConformanceRule`, `xmlss:SoftwareModule`, `xmlss:XmlStylesheetProcessor`, `xmlss:ConsumingApplication`, `xmlss:ConformingDocument` |
| 3 Pseudo-attributes | P2 | encoded | `xmlss:PseudoAttribute`, `xmlss:PseudoAttributeName`, `xmlss:PseudoAttributeParseError` |
| 3-value | P2 | recorded | character replacement and quote stripping |
| 1a PseudoAtts | P2 | recorded | character match |
| prod-2 PseudoAtt | P2 | recorded | character match |
| prod-3 PseudoAttValue | P2 | recorded | character match |
| prod-4 PredefEntityRef | P2 | recorded | character match |
| 4 The xml-stylesheet processing instruction | P2 | encoded | `xmlss:StylesheetProcessingInstruction`, `xmlss:StyleSheet`, `xmlss:StylesheetAssociation`, `xmlss:hasHref` |
| prod-1 StyleSheetPI | P2 | encoded | `xmlss:StylesheetProcessingInstruction` |
| 4-order | P2 | recorded | external link order |
| 4-subset | P2 | recorded | unread external subset |
| 4-type | P2 | recorded | RFC 2616 media-type grammar |
| 4-media | P2 | recorded | Media Queries grammar |
| 4-charset | P2 | recorded | IANA preferred MIME name |
| 4-title | P2 | recorded | non-empty title text |
| A References | P2 | recorded | citation individuals |
| B Changes | P2 | recorded | non-normative history |

## Reference rows

RFC 3987, January 2005, matches `https://hiltonroscoe.com/ns/gufo/iri#`. T5. The spine imports it. The href is an `iri:IRI` individual. This ontology does not declare a second IRI class and does not subclass `iri:IRI`. `uri:URI` is a subclass of `iri:IRI` in that ontology. `iri:IRI` is not a subclass of `uri:URI`.

The XML bibliographic entry is November 2008 at `http://www.w3.org/TR/xml/`. It does not name the Fifth Edition or 26 November 2008. gUFO-XML models XML 1.0 Fifth Edition, 26 November 2008. T2. Citation in `ontology/citations.ttl`. `markup:alignsWith` in `ontology/alignment.ttl` for the host document and the processing instruction. Not an import and not a subclass. This ontology does not declare an element class.

XML Information Set, February 2004, at the undated latest-version IRI, is a citation. It is not a queue edge and not an import. Media Queries (April 2009), RFC 2616, RFC 2119, and the IANA charset registry (May 2007) are citations. RFC 2068 and XSLT 2.0 are non-normative citations. No template class is declared. The first edition of 29 June 1999 is a citation whose modeled edition is this Second Edition. Its errata amend that first edition.

## Particulars

The processing instruction is a functional complex. The style sheet is a different functional complex. The association is a relator that mediates the conforming document and the style sheet. The relator is not the instruction. The instruction is not a style sheet and not an XSLT template. A pseudo-attribute is an intrinsic mode of the instruction. The title is a quality whose literal uses `gufo:hasQualityValue`. Reporting a parsing result is an event. The processor is a software module, a kind of object, and the comment on that kind says no finer gUFO class applies.
