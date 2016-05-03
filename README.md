# README #

Allgemeine Beschreibung vom Modul **Neoskop Magnolia Commons Module**.

# Abhängigkeiten

- [Magnolia CMS][1] >= 5.3.9

# Installation

Das Modul muss in der `pom.xml` des Magnolia-Projektes als Abhängigkeit hinzugefügt werden:

```xml
<dependency>
	<groupId>de.neoskop.magnolia</groupId>
	<artifactId>de.neoskop.magnolia</artifactId>
	<version>1.0.2</version>
</dependency>
```

# Veröffentlichung neuer Versionen

Um eine neue Version des Moduls auf [unserem Nexus][2] als Snapshot oder Release zu hinterlegen, muss in der Maven-Konfigurations-Datei - unter Unix-Systemen in der Datei `~/.m2/settings.xml` - folgender Server-Eintrag hinzugefügt werden:

```xml
<settings>
  <servers>
    <server>
      <id>neoskop.nexus.deployment</id>
      <username>deployment</username>
      <password>password</password>
    </server>
  </servers>
</settings>
```


Ein Snapshot kann mit dem Maven-Goal `deploy` auf den Nexus gespeichert werden.


Eine Release-Version des Moduls kann mit dem [Maven Release Plug-In][3] auf dem Nexus veröffentlicht werden. Dazu müssen die folgenden beiden Maven-Befehler abgesetzt werden:

```bash
mvn release:prepare
mvn release:perform
```

# Verwendung des Moduls

Das Modul stellt eine Utility-Sammlung für das Magnolia-CMS bereit. Zur Zeit sind folgende Funktionen implementiert:

- Setzen des Superuser-Passworts beim Starten des Magnolia-Systems: Das Magnolia mit dem System-Parameter **neoskop.magnolia.superuser.password=meinPasswort** starten 
- Entsperren des Superuser-Accounts beim Starten des Magnolia-Systems: Das Magnolia mit dem System-Parameter **neoskop.magnolia.superuser.unlock=true** starten
- Live-Vorschau-Action für die Pages-App

Mehr Informationen zur Benutzung

[1]: https://www.magnolia-cms.com
[2]: http://maven.neoskop.io
[3]: http://maven.apache.org/maven-release/maven-release-plugin/