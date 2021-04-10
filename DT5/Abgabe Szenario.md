**Praktikum 5, Aufgabe 7, Szenario: «Erfassung eines Fluges, Hin- und Rückreise»**

Bei diesem Szenario wird ein Hin- und Rückflug von einer Person gebucht. In diesem Prozess werden Sitzplätze für die Verfügbarkeit reserviert.

Verwendung von ANSI Standard READ UNCOMMTED

Wird ein Sitz / Flug reserviert, ist dies sofort allen anderen Usern ersichtlich. Es können viele User gleichzeitig ohne Verzögerungen Sitze und Flüge reservieren.

Da hier aber die Gefahr eines Lost Update besteht muss hier ein zusätzlicher Mechanismus hinzugefügt werden, damit konkurrierende Transaktionen nicht den gleichen Sitz / Flug reservieren können.

Nach einer bestimmten Zeit ohne Buchung/Interaktion muss ein Rollback durchgeführt werden, damit die Sitze und Flüge wieder freigegeben werden.