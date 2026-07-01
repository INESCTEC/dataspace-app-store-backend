# Graph Pattern Visualizer & JSON Payload Reference

This XML payload encodes Felxibility Activation Requests that pushed to flexibility aggregators under IEC 62325-2. 

---

## 📦 Graph Pattern

```json
<?xml version="1.0" encoding="utf-8"?>
<Activation_MarketDocument xmlns="urn:iec62325.351:tc57wg16:451-7:activationdocument:6:2">
    <mRID>BSP_PT_CEV001</mRID>
    <revisionNumber>1</revisionNumber>
    <type>A39</type> <!-- Scheduled Activation -->
    <process.processType>A47</process.processType> <!-- mFRR -->
    <sender_MarketParticipant.mRID codingScheme="A01">10X1001A1001A38Y</sender_MarketParticipant.mRID> 
    <sender_MarketParticipant.marketRole.type>A04</sender_MarketParticipant.marketRole.type> <!-- SO -->
    <receiver_MarketParticipant.mRID codingScheme="A10">9999909919920</receiver_MarketParticipant.mRID> 
    <receiver_MarketParticipant.marketRole.type>A46</receiver_MarketParticipant.marketRole.type> <!-- BSP -->
    <createdDateTime>2025-04-10T10:00Z</createdDateTime>
    <activation_Time_Period.timeInterval>
        <start>2025-04-12T07:00Z</start> <!-- UTC to WEST Local is 2025-04-12T08:00 -->
        <end>2025-04-12T07:15Z</end> <!-- UTC to WEST Local is 2025-04-12T08:15 -->
    </activation_Time_Period.timeInterval>
    <domain.mRID codingScheme="A01">10YPT-REN------W</domain.mRID>
    <subject_MarketParticipant.mRID codingScheme="A10">9999909919920</subject_MarketParticipant.mRID> 
    <subject_MarketParticipant.marketRole.type>A46</subject_MarketParticipant.marketRole.type> <!-- BSP -->
    <order_MarketDocument.mRID>BSP_PT_CEV001</order_MarketDocument.mRID>
    <order_MarketDocument.revisionNumber>1</order_MarketDocument.revisionNumber>
    <TimeSeries>
        <mRID>BSP_PT_CEV001</mRID>
        <resourceProvider_MarketParticipant.mRID codingScheme="A10">9999909919920</resourceProvider_MarketParticipant.mRID> <!-- Synthetic BSPID -->
        <businessType>A97</businessType> <!-- mFRR -->
        <acquiring_Domain.mRID codingScheme="A01">10YPT-REN------W</acquiring_Domain.mRID> 
        <connecting_Domain.mRID codingScheme="A01">10YPT-REN------W</connecting_Domain.mRID> 
        <measurement_Unit.name>MAW</measurement_Unit.name>
        <flowDirection.direction>A01</flowDirection.direction> <!-- up --> 
        <marketObjectStatus.status>A10</marketObjectStatus.status> <!-- Ordered -->
        <Period>
            <timeInterval>
                <start>2025-04-12T07:00Z</start>
                <end>2025-04-12T07:15Z</end>
            </timeInterval>
            <resolution>PT15M</resolution>
            <Point>
                <position>1</position>
                <quantity>5</quantity>
            </Point>
        </Period>
    </TimeSeries>
</Activation_MarketDocument>
```

---
### 💰 Acknowledgements and Funding

This work was conducted as part of the HEU Hedge.Iot project. This project has received funding from the European Union's Horizon Europe research and innovation programme under the Grant Agreement 101136216.

