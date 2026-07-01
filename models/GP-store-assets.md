# Graph Pattern Visualizer & JSON Payload Reference

This graph pattern concerns information being collected from terciary buildings. It includes information regarding the status of lighting and cold sotrage units.

---

## 📦 Graph Pattern

```json
?store <rdf:type><saref:Building> .
?store <ic-data:hasTopologicalAssociation> ?store_id .
?cooling <rdf:type><saref:Device> .
?cooling <ic-data:hasTopologicalAssociation> ?id .
?cooling <saref:hasTime> ?ts .
?ts <rdf:type><time:Instant> .
?ts <time:inXSDDateTimeStamp> ?timestamp .
?setpoint <om-2:hasValue> ?setpointval .
?setpointval <om-2:hasNumericalValue> ?setpoint_value .
?temperaura <om-2:hasValue> ?temperauraval .
?temperauraval <om-2:hasNumericalValue> ?temperaura_value .
?aberturamediaakv <om-2:hasValue> ?aberturamediaakvval .
?aberturamediaakvval <om-2:hasNumericalValue> ?aberturamediaakv_value .
?ventiladorativo <om-2:hasValue> ?ventiladorativoval .
?ventiladorativoval <om-2:hasNumericalValue> ?ventiladorativo_value .
?descongelaativo <om-2:hasValue> ?descongelaativoval .
?descongelaativoval <om-2:hasNumericalValue> ?descongelaativo_value .
?ecoboostativo <om-2:hasValue> ?ecoboostativoval .
?ecoboostativoval <om-2:hasNumericalValue> ?ecoboostativo_value .
?iluminacao <om-2:hasValue> ?iluminacaoval .
?iluminacaoval <om-2:hasNumericalValue> ?iluminacao_value .

```

---
### 💰 Acknowledgements and Funding

This work was conducted as part of the H2020 Interconnect project. This project has received funding from the European Union’s Horizon 2020 research and innovation programme under Grant agreement No 857237.

