# Graph Pattern Visualizer & JSON Payload Reference

This JSON payload encodes a service in Hedge.Iot that is present in the project's App Store. It includes information regarding the service, provider and other relevant metada. This encoding is offered to the dataspace to represent a service as an asset.

---

## 📦 Graph Pattern

```json
{
  "@context": "https://schema.org",
  "@type": ["WebApplication", "Service"],
  "@id": "https://example.com",
  "name": "EdgeConnect",
  "description": "The flexibility value-chain enabler, linking system operators, aggregators and prosumers.",
  "url": "https://edgeconnect.haslab-dataspace.pt/uix/#/uix/auth/login",
  "applicationCategory": "BusinessApplication",
  "operatingSystem": "All",
  "provider": {
    "@type": "INESCTEC",
    "name": "PTPilot",
    "url": "N/A"
  },
  "offers": {
    "@type": "Offer",
    "price": "0",
    "priceCurrency": "EUR",
    "priceValidUntil": "2027-12-31",
    "category": "Subscription",
    "url": " https://edgeconnect.haslab-dataspace.pt/uix/#/uix/auth/login"
  },
  "aggregateRating": {
    "@type": "AggregateRating",
    "ratingValue": "4.8",
    "reviewCount": "124"
  },
  "featureList": [
    "Flexibility bids",
    "Aggregator services for BSP Markets",
    "Settlement services"
  ]
}

```

---
### 💰 Acknowledgements and Funding

This work was conducted as part of the HEU Hedge.Iot project. This project has received funding from the European Union's Horizon Europe research and innovation programme under the Grant Agreement 101136216.

