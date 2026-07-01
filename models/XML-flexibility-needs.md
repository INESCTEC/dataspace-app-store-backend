# Graph Pattern Visualizer & JSON Payload Reference

This XML payload encodes Felxibility needs that pushed to aggregators under IEC 62325-2. It includes information regarding the status of lighting and cold sotrage units.

---

## 📦 Graph Pattern

```json
<?xml version="1.0" encoding="utf-8"?>
<ReserveBid_MarketDocument xmlns="urn:iec62325.351:tc57wg16:451-7:reservebiddocument:7:1">
    <mRID>3e7a3402-6b72-4aee-b12c-70ca200a2e03 </mRID>
    <revisionNumber>1</revisionNumber>
    <type>A37</type> <!-- Reserve bid document -->
    <process.processType>A47</process.processType> <!-- mFRR -->
    <sender_MarketParticipant.mRID codingScheme="A01">10X1001A1001A450</sender_MarketParticipant.mRID>
    <sender_MarketParticipant.marketRole.type>A46</sender_MarketParticipant.marketRole.type> <!-- BSP -->
    <receiver_MarketParticipant.mRID codingScheme="A01">10X1001A1001A450</receiver_MarketParticipant.mRID>
    <receiver_MarketParticipant.marketRole.type>A04</receiver_MarketParticipant.marketRole.type> <!-- SO -->
    <createdDateTime>2025-10-16T10:00Z</createdDateTime>
    <reserveBid_Period.timeInterval>
        <start>2025-20-21T17:00Z</start> <!-- UTC to WEST Local is 2025-04-12T08:00 -->
        <end>2025-20-21T18:00Z</end> <!-- UTC to WEST Local is 2025-04-12T08:15 -->
    </reserveBid_Period.timeInterval>
    <domain.mRID codingScheme="A01">10YPT-REN------W</domain.mRID>
    <Bid_TimeSeries>
        <mRID>BSP_PT_CEV001</mRID>
        <businessType>B74</businessType> <!-- Offer -->
        <acquiring_Domain.mRID codingScheme="A01">10YPT-REN------W</acquiring_Domain.mRID>
        <connecting_Domain.mRID codingScheme="A01">10YPT-REN------W</connecting_Domain.mRID>
        <quantity_Measure_Unit.name>MAW</quantity_Measure_Unit.name>
        <currency_Unit.name>EUR</currency_Unit.name>
        <price_Measure_Unit.name>MWH</price_Measure_Unit.name>
        <flowDirection.direction>A01</flowDirection.direction> <!-- up -->
        <divisible>A02</divisible> <!-- Indivisible -->
        <Period>
            <timeInterval>
                <start>2025-20-21T17:00Z</start>
                <end>2025-20-21T18:00Z</end>
            </timeInterval>
            <resolution>PT60M</resolution>
            <Point>
                <position>1</position>
                <quantity.quantity>5</quantity.quantity>
                <energy_Price.amount>16</energy_Price.amount>
            </Point>
        </Period>
    </Bid_TimeSeries>
</ReserveBid_MarketDocument>

```

---
### 💰 Acknowledgements and Funding

This work was conducted as part of the HEU Hedge.Iot project. This project has received funding from the European Union's Horizon Europe research and innovation programme under the Grant Agreement 101136216.

