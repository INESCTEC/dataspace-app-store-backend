# Graph Pattern Visualizer & JSON Payload Reference

This XML payload encodes Felxibility bids that pushed to market operation under IEC 62325-2. It includes information regarding the status of lighting and cold sotrage units.

---

## 📦 Graph Pattern

```json
<?xml version="1.0" encoding="utf-8"?>
<ReserveBid_MarketDocument xmlns="urn:iec62325.351:tc57wg16:451-7:reservebiddocument:7:1">
    <mRID>245685c0-efd0-432d-9987-20b4726312ca</mRID>
    <revisionNumber>1</revisionNumber>
    <type>B21</type> <!-- Reserve Need Document -->
    <process.processType>A47</process.processType> <!-- mFRR -->
    <sender_MarketParticipant.mRID codingScheme="A01">10X1001A1001A450</sender_MarketParticipant.mRID>
    <sender_MarketParticipant.marketRole.type>A04</sender_MarketParticipant.marketRole.type> <!-- SO -->
    <receiver_MarketParticipant.mRID codingScheme="A01">10X1001A1001A450</receiver_MarketParticipant.mRID>
    <receiver_MarketParticipant.marketRole.type>A35</receiver_MarketParticipant.marketRole.type> <!-- MOL responsible -->
    <createdDateTime>2025-10-16T09:00Z</createdDateTime>
    <reserveBid_Period.timeInterval>
        <start>2025-10-20T23:00Z</start> <!-- UTC to WEST Local is 2025-04-14T00:00 -->
        <end>2025-10-21T23:00Z</end> <!-- UTC to WEST Local is 2025-04-15T00:00 -->
    </reserveBid_Period.timeInterval>
    <domain.mRID codingScheme="A01">10YPT-REN------W</domain.mRID>	
    <Bid_TimeSeries>
        <mRID>5503c8c0-5b9b-44d3-b61b-51ccc8300e3d</mRID>
        <businessType>B75</businessType> <!-- Need -->
        <acquiring_Domain.mRID codingScheme="A01">10YPT-REN------W</acquiring_Domain.mRID>
        <connecting_Domain.mRID codingScheme="A01">10YPT-REN------W</connecting_Domain.mRID>
        <quantity_Measure_Unit.name>MAW</quantity_Measure_Unit.name>
        <flowDirection.direction>A01</flowDirection.direction> <!-- up -->
        <Period>
            <timeInterval>
                <start>2025-10-20T23:00Z</start>
                <end>2025-10-21T23:00Z</end>
            </timeInterval>
            <resolution>PT15M</resolution>
            <Point>
                <position>1</position>
                <quantity.quantity>297</quantity.quantity>
            </Point>
            (...)
            <Point>
                <position>96</position>
                <quantity.quantity>67</quantity.quantity>
            </Point>
        </Period>
    </Bid_TimeSeries>
    <Bid_TimeSeries>
        <mRID>3e7a3402-6b72-4aee-b12c-70ca200a2e03</mRID>
        <businessType>B75</businessType> <!-- Need -->
        <acquiring_Domain.mRID codingScheme="A01">10YPT-REN------W</acquiring_Domain.mRID>
        <connecting_Domain.mRID codingScheme="A01">10YPT-REN------W</connecting_Domain.mRID>
        <quantity_Measure_Unit.name>MAW</quantity_Measure_Unit.name>
        <flowDirection.direction>A02</flowDirection.direction> <!-- down -->
        <Period>
            <timeInterval>
                <start>2025-10-20T23:00Z</start>
                <end>2025-10-21T23:00Z</end>
            </timeInterval>
            <resolution>PT15M</resolution>
            <Point>
                <position>1</position>
                <quantity.quantity>0</quantity.quantity>
            </Point>
            (...)
            <Point>
                <position>96</position>
                <quantity.quantity>0</quantity.quantity>
            </Point>
        </Period>
    </Bid_TimeSeries>
</ReserveBid_MarketDocument>

```

---
### 💰 Acknowledgements and Funding

This work was conducted as part of the HEU Hedge.Iot project. This project has received funding from the European Union's Horizon Europe research and innovation programme under the Grant Agreement 101136216.

