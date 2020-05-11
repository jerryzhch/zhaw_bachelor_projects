
// references
:url-mockito: http://mockito.org
:url-mockito-doc: http://mockito.github.io/mockito/docs/current/org/mockito/Mockito.html
:url-argumentMatcher: https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/ArgumentMatchers.html
:url-gsonGitHub: https://github.com/google/gson
:url-studie-belohnung: https://www.dasgehirn.info/denken/motivation/schaltkreise-der-motivation
:url-guava: https://github.com/google/guava

= PM2 Projekt 2: TASK HUNTER

Entwicklerteam: Luca Tirabassi (tirabluc), Marc Egolf (egolfmar), Alessandro Buser (buserale), Jeremiah Agboola (agboojer)

== Einleitung

Ziele dieses Praktikums sind:

* Die Studierenden sind in der Lage ein Softwareprojekt mit vorgegebener Spezifikation im
Team fachlich und methodisch korrekt umzusetzen, die Abläufe einzuhalten, sowie
Werkzeuge konsequent einzusetzen.

* Sie arbeiten in einem Team aktiv und zielführend zusammen und übernehmen dabei
Verantwortung für die Erarbeitung des gemeinsamen Projektes wie auch für den
Lernfortschritt aller Teammitglieder.

== Projektidee:
Das Ziel unserer Applikation zur Aufgabenverwaltung, welche den Namen Task Hunter trägt, ist die eigenständige Verteilung von Aufgaben durch die Entwickler, sowie der Anreiz einer mehrstufigen Belohnung, wenn die Aufgabe abgeschlossen wird. 

Durch diese Art der Aufgabenverteilung können Entwickler, die ihre Fähigkeiten selbst am besten kennen, sich selbst Aufgaben zuweisen, welche in ihrem Kenntnis- bzw. Kompetenzbereich liegen. Für den Fall, dass eine Aufgabe nach einer gewissen Zeit noch nicht zugewiesen wurde, weil sie beispielsweise eine unbeliebte Tätigkeit enthält, können die Belohnungspunkte für die Aufgabe erhöht werden. Im Extremfall kann der Projektleiter, basierend auf den Kenntnissen, die aus dem Benutzerprofil der Entwickler hervorgehen, die Aufgabe zuweisen.

{url-studie-belohnung}[Studien] zeigen, dass Menschen motivierter und effektiver an Aufgaben arbeiten, wenn sie nach Abschluss umgehend eine Belohnung dafür erhalten. Lohnzahlungen sind beispielsweise langfristige Belohnungen und dadurch als Motivation für kurzfristige Aufgaben ungeeignet. Darum kommt das erwähnte Bonussystem von Task Hunter in Form von Punkten, welche später umgewandelt werden können, ins Spiel. In bestimmten Zeitperioden können die gesammelten Punkte vom Bonussystem je nach Firma in Vermögens- oder Sachwerte umgewandelt werden (Aktien, Kryptowährungen, Gutscheine etc.). Zudem sind die Entwickler auf einem Leaderboard geordnet nach der höchsten Punktzahl aufgeführt.

=== Tooling

* Installiertes JDK 11+
* Gradle 6.3
* {url-gsonGitHub}[Gson ab Version 2] (A Java serialization/deserialization library to convert Java Objects into JSON and back)
* {url-guava}[Google Guava] (Google core libraries for Java)
* {url-mockito}[Mockito] ab Version 2 -> {url-mockito-doc}[Javadoc]
* JUnit 5

=== Branching-Modell

Die Entwickler erstellen erstellen für jeden Beitrag (Feature, Bugfix, etc.) ein Issue und weissen ihn den zuständigen Entwickler/dem zuständigem Entwickler und dem Projekt zu. Lokal wird mittels git flow feature start <Branchname> in GitBash im Root Folder einen Branch erstellt, der auf dem neusten Stand des develop-Branches basiert. Der <Branchname> setzt sich folgendermassen zusammen: "<Issue-Nummer>"+"-"+"kurzer und prägnanter Beschrieb, was dieser Branch liefert". Vor dem <Branchname> wird von git flow "feature/" hinzufügt. 

Alle Commit Messages sind am Ende mit der Issue-Nummer zu versehen. Online wird zudem die Issue Karte auf dem Kan Ban Board nach "In Progress" befördert. Nachdem die Funktionaliät im errichteten "Feature-Branch" implementiert wurde, werden in ihn lokal nochmals die Updates aus dem develop-Branch übernommen, um allfällige Merge Konflikte zu lösen. Anschliessend wird gepusht und ein Pull Request eröffnet und bei Bedarf ein Entwicklerkollege als Reviewer einbezogen. Ist der Merge erfolgreich verlaufen, ist die Issue Karte auf "Done" zu verschieben, der Issue zu schliessen und der gemergte Feature-Branch im Remote und lokal zu löschen.

=== Applikation Set-up
Bei dem initialen starten der Applikation wird nach dem Klick auf den Login-Button ein neuer Administrator und eine neue Organisation erstellt, falls sich ein bisher unbekannter Benutzer mit einer unregistrierten Organisation anmeldet. Falls der Benutzer bereits existiert, wird geprüft ob der eingegebene Organisationsschlüssel, sowie das Passwort korrekt sind.

[GitHub Logo](documentation/images/login.png)

Um einen neuen Task zu erstellen, muss zuerst ein Projekt erstellt werden, welches wiederum einem bestehenden Projekt Manager zugewiesen werden muss, damit dieser das Projekt koordinieren kann. Der Administrator muss deshalb zuerst einen neuen Benutzer mit der Rolle "PROJECT_MANAGER" erstellen, damit er ihm anschliessend bei der Erstellung eines neuen Projekt, dieses gleich zuweisen kann.

Alle Benutzer können Tasks akzeptieren. Nachdem ein Task von einem Benutzer akzeptiert wurde, ist dieser Task bis zu seinem Abschluss nur noch für den Benutzer sichtbar, der ihn akzeptiert hat. Beim Abschluss eines Tasks werden die Punkte automatisch dem Benutzer überwiesen. Der Task kann danach nicht mehr geöffnet werden.

Ein Benutzer kann nur einer einzigen Organization angehören, falls eine Person in mehreren Organisationen arbeitet, muss in jeder dieser Organisationen ein dedizierter Benutzererstellt werden. Der Benutzername muss sich dabei unterscheiden, da dieser nicht innerhalb der Organisation, sondern global.

=== Architektur des Projektcodes (Klassendiagramm)

=== Projekt ausführen

. Mittels `gradle build` werden alle definierten Dependencies im build.gradle verlinkt.
. Mittels `gradle run` wird die Applikation gestartet. Das GUI mit dem Login erscheint auf dem Screen.

. Mittels `gradle test` werden alle Testsklassen im Testordner nacheinander aufgerufen und durchlaufen. Das Resultat wird am Ende in der Kommandezeile preisgegeben.

