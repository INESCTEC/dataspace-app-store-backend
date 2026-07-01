# Graph Pattern Visualizer & JSON Payload Reference

This graph pattern concerns information being collected from terciary buildings. It includes meetering information on meeters installed in one specific store.

---

## 📦 Graph Pattern

```json
?store <rdf:type><saref:Building> .
?store <ic-data:hasTopologicalAssociation> ?Store_id .
?meter <rdf:type><saref:Device> .
?meter <ic-data:hasTopologicalAssociation> ?id .
?meter <saref:hasTime> ?ts .
?ts <rdf:type><time:Instant> .
?ts <time:inXSDDateTimeStamp> ?timestamp .
?ea <om-2:hasValue> ?eaval .
?eaval <om-2:hasNumericalValue> ?Ea_value .
?v1 <om-2:hasValue> ?v1val .
?v1val <om-2:hasNumericalValue> ?V1_value .
?v2 <om-2:hasValue> ?v2val .
?v2val <om-2:hasNumericalValue> ?V2_value .
?v3 <om-2:hasValue> ?v3val .
?v3val <om-2:hasNumericalValue> ?V3_value .
?i1 <om-2:hasValue> ?i1val .
?i1val <om-2:hasNumericalValue> ?I1_value .
?i2 <om-2:hasValue> ?i2val .
?i2val <om-2:hasNumericalValue> ?I2_value .
?i3 <om-2:hasValue> ?i3val .
?i3val <om-2:hasNumericalValue> ?I3_value .

```

---
### 💰 Acknowledgements and Funding

This work was conducted as part of the H2020 Interconnect project. This project has received funding from the European Union’s Horizon 2020 research and innovation programme under Grant agreement No 857237.

