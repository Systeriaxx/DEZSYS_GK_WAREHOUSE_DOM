### 1. Dokumentation der 5 CRUD Operationen

**Create (Erstellen):**

```javascript
test> db.productData.insertOne({warehouseID: "1", productID: "99-999", productName: "Testprodukt", productCategory: "Test", productQuantity: 10})
{
    acknowledged: true,
        insertedId: ObjectId('6a280b67442f665c2d9df8a4')
}
```

**Read (Lesen mit Filter):**

```javascript
test> db.productData.find({productCategory: "Reinigung"})
    [
    {
        _id: ObjectId('6a280b117978fe7d096f43a5'),
        warehouseID: '1',
        productID: '01-221',
        productName: 'Waschmittel',
        productCategory: 'Reinigung',
        productQuantity: 45,
        _class: 'warehouse.model.ProductData'
    },
        {
            _id: ObjectId('6a280b117978fe7d096f43a6'),
            warehouseID: '1',
            productID: '01-222',
            productName: 'Glasreiniger',
            productCategory: 'Reinigung',
            productQuantity: 80,
            _class: 'warehouse.model.ProductData'
        },
        {
            _id: ObjectId('6a280b117978fe7d096f43a7'),
            warehouseID: '1',
            productID: '01-223',
            productName: 'Spuelmittel',
            productCategory: 'Reinigung',
            productQuantity: 120,
            _class: 'warehouse.model.ProductData'
        }
    ]
```

**Read All (Alles lesen):**

```javascript
test> db.productData.find()
    [
    {
        _id: ObjectId('6a280b117978fe7d096f43a1'),
        warehouseID: '1',
        productID: '00-111',
        productName: 'Apfelsaft',
        productCategory: 'Getraenk',
        productQuantity: 100,
        _class: 'warehouse.model.ProductData'
    },
        {
            _id: ObjectId('6a280b117978fe7d096f43a2'),
            warehouseID: '1',
            productID: '00-112',
            productName: 'Orangensaft',
            productCategory: 'Getraenk',
            productQuantity: 250,
            _class: 'warehouse.model.ProductData'
        },
        {
            _id: ObjectId('6a280b117978fe7d096f43a3'),
            warehouseID: '1',
            productID: '00-113',
            productName: 'Wasser',
            productCategory: 'Getraenk',
            productQuantity: 1000,
            _class: 'warehouse.model.ProductData'
        },
        {
            _id: ObjectId('6a280b117978fe7d096f43a4'),
            warehouseID: '1',
            productID: '00-114',
            productName: 'Cola',
            productCategory: 'Getraenk',
            productQuantity: 50,
            _class: 'warehouse.model.ProductData'
        },
        {
            _id: ObjectId('6a280b117978fe7d096f43a5'),
            warehouseID: '1',
            productID: '01-221',
            productName: 'Waschmittel',
            productCategory: 'Reinigung',
            productQuantity: 45,
            _class: 'warehouse.model.ProductData'
        },
        {
            _id: ObjectId('6a280b117978fe7d096f43a6'),
            warehouseID: '1',
            productID: '01-222',
            productName: 'Glasreiniger',
            productCategory: 'Reinigung',
            productQuantity: 80,
            _class: 'warehouse.model.ProductData'
        },
        {
            _id: ObjectId('6a280b117978fe7d096f43a7'),
            warehouseID: '1',
            productID: '01-223',
            productName: 'Spuelmittel',
            productCategory: 'Reinigung',
            productQuantity: 120,
            _class: 'warehouse.model.ProductData'
        },
        {
            _id: ObjectId('6a280b117978fe7d096f43a8'),
            warehouseID: '1',
            productID: '02-331',
            productName: 'Nudeln',
            productCategory: 'Lebensmittel',
            productQuantity: 500,
            _class: 'warehouse.model.ProductData'
        },
        {
            _id: ObjectId('6a280b117978fe7d096f43a9'),
            warehouseID: '1',
            productID: '02-332',
            productName: 'Reis',
            productCategory: 'Lebensmittel',
            productQuantity: 300,
            _class: 'warehouse.model.ProductData'
        },
        {
            _id: ObjectId('6a280b117978fe7d096f43aa'),
            warehouseID: '1',
            productID: '02-333',
            productName: 'Mehl',
            productCategory: 'Lebensmittel',
            productQuantity: 400,
            _class: 'warehouse.model.ProductData'
        },
        {
            _id: ObjectId('6a280b67442f665c2d9df8a4'),
            warehouseID: '1',
            productID: '99-999',
            productName: 'Testprodukt',
            productCategory: 'Test',
            productQuantity: 10
        }
    ]
```

**Update (Aktualisieren):**

```javascript
test> db.productData.updateOne({productID: "99-999"}, {$set: {productQuantity: 50}})
{
    acknowledged: true,
        insertedId: null,
    matchedCount: 1,
    modifiedCount: 1,
    upsertedCount: 0
}
```

**Delete (Löschen):**

```javascript
test> db.productData.deleteOne({productID: "99-999"})
{ acknowledged: true, deletedCount: 1 }
```

---

Hier ist der restliche Teil für deine Dokumentation (kompakt und direkt zum Kopieren):

### 2. Beantwortung der Protokollfragen (Angabe 1.6)

* **4 Vorteile NoSQL gegenüber RDBMS:**
1. Horizontale Skalierbarkeit (einfaches Hinzufügen von Servern).
2. Flexibles Schema (Datenstrukturen können sich leicht ändern).
3. Hohe Performance bei sehr großen Datenmengen (Big Data).
4. Ideal für unstrukturierte/semi-strukturierte Daten (z. B. JSON).


* **4 Nachteile NoSQL gegenüber RDBMS:**
1. Fehlende Standardisierung (jede DB hat eigene Befehle, kein Standard-SQL).
2. Meist keine strikten ACID-Garantien (oft nur "Eventual Consistency").
3. Komplexe Joins über mehrere Sammlungen (Tabellen) sind schwierig.
4. Geringeres Ökosystem an etablierten Tools im Vergleich zu klassischen SQL-DBs.


* **Schwierigkeiten bei der Zusammenführung der Daten:**
* Netzwerkausfälle/Latenzen bei der Datenübertragung aus dezentralen Standorten.
* Konfliktauflösung (Was passiert bei gleichzeitigen Änderungen am selben Datensatz?).
* Unterschiedliche Datenstrukturen oder fehlende Felder in den Dokumenten.


* **Arten von NoSQL Datenbanken & Vertreter:**
1. **Document-oriented:** MongoDB
2. **Key-Value Store:** Redis
3. **Column-family Store:** Apache Cassandra
4. **Graph Database:** Neo4j


* **CAP Theorem (CA, CP, AP):**
* **C** (Consistency): Alle Clients sehen stets dieselben Daten.
* **A** (Availability): Das System antwortet immer auf Anfragen.
* **P** (Partition Tolerance): Das System arbeitet trotz Netzwerkunterbrechungen weiter.
* *CA:* Konsistent und verfügbar (bricht bei Netzwerkfehlern ab).
* *CP:* Konsistent bei Netzwerkfehlern (sperrt Knoten, also nicht komplett verfügbar).
* *AP:* Hochverfügbar bei Netzwerkfehlern (Daten können kurzzeitig asynchron/veraltet sein).


* **Befehl: Lagerstand eines Produktes (alle Lagerstandorte):**
```javascript
db.productData.aggregate([ { $match: { productID: "01-221" } }, { $group: { _id: "$productID", totalQuantity: { $sum: "$productQuantity" } } } ])
```


* **Befehl: Lagerstand eines Produktes (bestimmter Lagerstandort):**
```javascript
db.productData.find({ productID: "01-221", warehouseID: "1" }, { productQuantity: 1, _id: 0 })
```