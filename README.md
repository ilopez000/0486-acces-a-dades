# MP0486 Accés a dades · DAM2 · PratFP

Exemples de classe del mòdul **0486 Accés a dades** (CFGS DAM, 2n curs).
Tots formen part del projecte **GameVault**, un gestor de catàleg de videojocs que
canvia de manera de guardar les dades a cada bloc del curs.

## Com fer-ho servir

1. Clona el repositori:
   ```
   git clone https://github.com/ilopez000/0486-acces-a-dades.git
   ```
2. Obre la carpeta amb **IntelliJ IDEA** (és un projecte Maven, Java 21).
3. Obre la classe que vulguis i prem el triangle verd ▶ al costat del `main`.

La carpeta `dades/` ha de quedar a l'arrel del projecte, al costat del `pom.xml`:
els exemples hi treballen amb rutes relatives.

## Exemples per sessió

Cada sessió té el seu paquet dins de `src/main/java/cat/pratfp/gamevault/`.

| Sessió | Paquet | Tema | Classes |
|---|---|---|---|
| 2 | `sessio2` | Path i Files: explora el sistema de fitxers | `Ex1Rutes` · `Ex2Informacio` · `Ex3CreaCarpetes` · `Ex4CopiaMouEsborra` · `Ex5Recorre` · `Ex6ResumEscriptori` |
| 5 | `sessio5` | Fluxos, CSV amb OpenCSV i accés aleatori | `Ex1FluxosDeText` · `Ex2FluxosDeBytes` · `Ex3LlegeixCsvBrut` · `Ex4EscriuCsv` · `Ex5AccesAleatori` · `Ex6SequencialVsAleatori` |
| 6 | `sessio6` | Serialització d'objectes i JSON amb Jackson | `Biblioteca` · `Ex1Serialitza` · `Ex2VersioIncompatible` · `Ex3FiltreDeserialitzacio` · `Ex4JsonAmbJackson` · `Ex5JsonSenseModel` |
| 11-12 | `sql/` | Instal·lació de MariaDB i DBeaver · repàs de SQL | `00_usuari_dam2.sql` · `01_gamevault_proves.sql` · `02_institut.sql` |
| 13 | `sessio13` | Consultar i modificar MariaDB des de Java amb JDBC | `BaseDeDades` · `Ex1ProvaConnexio` · `Ex2LlistaJocs` · `Ex3JocsPerGenere` · `Ex4Valoracions` · `Ex5AltaJugador` · `Ex6RebaixaPreus` · `Ex7EsborraJugador` · `Ex8SqliteEncastat` |
| Recurs | `javapasapas` | Consultes SQL des de Java, pas a pas (13 passos, de connectar fins a un DAO) | `Connexio` · `Ex01Connecta` · `Ex02QuantsJocs` · `Ex03LlistaTitols` · `Ex04FitxaJocs` · `Ex05JocsPerGenere` · `Ex06PerillInjeccio` · `Ex07JocsPerPlataforma` · `Versio` · `Ex08DeFilesAObjectes` · `Ex09InformeCsv` · `Ex10ConsultaQualsevol` · `Ex11AltaCanviBaixa` · `Ex12CompraAmbTransaccio` · `JocDao` · `Ex13Cercador` |
| Repàs | `cacaerrors` | Caça d'errors JDBC: deu programes amb un error cadascun (troba'l i arregla'l) | `Connexio` · `Cas01Connecta` · `Cas02LlistaEstudis` · `Cas03JocsRpg` · `Cas04FitxaJoc` · `Cas05QuantsJocs` · `Cas06PreuVersio` · `Cas07AnysEstudis` · `Cas08CercaGenere` · `Cas09JocsDunEstudi` · `Cas10CompraFallida` |
| Transaccions | `transaccions` + `sql/03_procediments_gamevault.sql` | Transaccions (commit, rollback, savepoint, aïllament), procediments emmagatzemats amb CallableStatement i pool de connexions | `Connexio` · `T1CompraOTotORes` · `T2ComandaAmbSavepoint` · `T3NivellsAillament` · `P1ProcedimentAmbResultat` · `P2ParametresDeSortida` · `P3CompraAmbProcediment` · `P4Funcio` · `H1PoolDeConnexions` |
| DAO | `dao` | El patró DAO pas a pas: de tot barrejat al `main` a una interfície amb dues implementacions | `Connexio` · `Pas1SenseDao` · `Joc` · `DaoException` · `JocDao` · `JocDaoJdbc` · `Pas2LlegirAmbDao` · `Pas3EscriureAmbDao` · `JocDaoMemoria` · `Pas4CanviarImplementacio` · repte: `Estudi` · `EstudiDao` · `EstudiDaoJdbc` · `Pas5RepteEstudis` |
| ORM | `hibernate` | Primer ORM amb Hibernate: la taula `estudi` convertida en objectes, sense escriure SQL | `Estudi` · `Orm` · `Pas1Llegir` · `Pas2Crear` · `Pas3ModificarIEsborrar` |
| Recepta ORM | `receptaorm` | La recepta per passar d'un DAO amb JDBC a un DAO amb Hibernate: el mateix programa, abans i després | `abans` (`Connexio` · `Joc` · `JocDao` · `JocDaoJdbc` · `DaoException` · `Programa`) · `despres` (`Orm` · `Joc` · `JocDao` · `JocDaoHibernate` · `DaoException` · `Programa`) · repte: `repte` (jugadors) |
| De Hibernate a SQL | `hibernatesql` | 20 exercicis per endevinar quin SQL envia Hibernate i comprovar-ho a la consola (acompanyen la web [De Hibernate a SQL](https://0486-hibernate-a-sql.ignaciolopez000.workers.dev)) | `Estudi` · `Joc` · `Jugador` · `Ressenya` · `Orm` · `Consola` · `ReiniciaDades` · `Exercici01` a `Exercici20` |

## Estructura

```
0486-acces-a-dades/
├── pom.xml
├── dades/
│   └── catalog.csv        ← dades de partida del catàleg
├── sql/                   ← scripts de les bases de dades de proves i dels procediments
└── src/main/
    ├── java/cat/pratfp/gamevault/
    │   ├── model/         ← el record Joc, compartit per totes les sessions
    │   ├── sessio2/       ← un paquet per sessió
    │   ├── sessio5/
    │   ├── sessio6/
    │   ├── sessio13/
    │   ├── javapasapas/   ← recurs «Consultes SQL des de Java, pas a pas»
    │   ├── cacaerrors/    ← caça d'errors JDBC (programes amb errors a propòsit)
    │   ├── transaccions/  ← transaccions i procediments emmagatzemats
    │   ├── dao/           ← el patró DAO pas a pas
    │   ├── hibernate/     ← primer ORM amb Hibernate
    │   ├── receptaorm/    ← recepta: de JDBC a Hibernate (abans, despres i repte)
    │   └── hibernatesql/  ← 20 exercicis «De Hibernate a SQL»
    └── resources/
        └── db.properties.example   ← copia'l com a db.properties
```

## Bases de dades de proves (sessions 11 a 13)

1. Amb MariaDB instal·lat, executa com a **root** `sql/00_usuari_dam2.sql` (crea l'usuari `dam2`).
2. Executa `sql/01_gamevault_proves.sql` i `sql/02_institut.sql`. Es poden tornar a executar
   sempre que vulguis deixar les dades com al principi.
3. Per als exemples de Java de la sessió 13, copia `src/main/resources/db.properties.example`
   com a `db.properties` i posa-hi la contrasenya de `dam2`. Aquest fitxer **no es puja mai**:
   és al `.gitignore`.
4. Els exemples del paquet `javapasapas` no fan servir `db.properties`: per simplicitat,
   la connexió (usuari `dam2`) és a la classe `Connexio`. Els passos 11 i 12 modifiquen dades;
   per tornar a l'estat inicial, executa de nou `sql/01_gamevault_proves.sql`.

Les carpetes `dades/import`, `dades/export` i `dades/backup`, i els fitxers `.ser`, `.log` i
`.dat`, els creen els exemples en executar-se i no es pugen al repositori.

Les dependències (OpenCSV, Jackson, Hibernate i els drivers JDBC de MariaDB i SQLite) es declaren al
`pom.xml`; IntelliJ les baixa sol la primera vegada que obres el projecte.

---
Docent: Ignasi López Aylagas · PratFP

## Caça d'errors i transaccions

- **`cacaerrors`**: cada programa té un error a propòsit. Abans de començar, torna a executar
  `sql/01_gamevault_proves.sql`: els casos 6 i 10 depenen de l'estoc.
- **`transaccions`**: abans dels exemples P1 a P4, executa `sql/03_procediments_gamevault.sql`
  (després de `01_gamevault_proves.sql`). Crea els procediments `jocs_per_genere`, `total_gastat`
  i `registra_compra` i la funció `preu_amb_iva`. Els exemples que compren o canvien preus
  modifiquen les dades: torna a executar els dos scripts per deixar-les com al principi.

## El patró DAO pas a pas (paquet `dao`)

Executa'ls en ordre amb `gamevault_proves` carregada (`sql/01_gamevault_proves.sql`):

1. **`Pas1SenseDao`**: el problema. El `main` ho fa tot i el codi que llegeix un joc surt repetit.
2. **`Pas2LlegirAmbDao`**: les mateixes consultes demanades al DAO (`JocDao` + `JocDaoJdbc`).
3. **`Pas3EscriureAmbDao`**: alta, canvi i baixa. El joc de prova s'esborra al final, i un error
   de la base de dades arriba com a `DaoException`.
4. **`Pas4CanviarImplementacio`**: el mateix mètode funciona amb `JocDaoMemoria` i amb `JocDaoJdbc`.
5. **Repte `Pas5RepteEstudis`**: implementa els quatre `TODO` d'`EstudiDaoJdbc`. Fins que no els
   facis, el programa acaba amb `UnsupportedOperationException`.

## Primer ORM amb Hibernate (paquet `hibernate`)

Fa servir la taula `estudi` de `gamevault_proves` i l'usuari `dam2` (els mateixos de la sessió 13).
No cal crear res a la base de dades: només cal que `sql/01_gamevault_proves.sql` estigui carregat.

- **`Estudi`**: l'entitat. Les anotacions diuen a Hibernate a quina taula i a quines columnes va cada atribut.
- **`Orm`**: configura Hibernate (URL, usuari i contrasenya) i obre sessions. És l'equivalent de `Connexio`.

Executa'ls en ordre. A la consola, les línies `Hibernate:` mostren el SQL que Hibernate escriu per nosaltres.

1. **`Pas1Llegir`**: un estudi per la clau (`find`), tots els estudis i un filtre amb HQL.
2. **`Pas2Crear`**: guarda «PratFP Studios» amb `persist` (l'`id` passa de `null` a un número).
3. **`Pas3ModificarIEsborrar`**: canvia el país amb un `set` (sense cridar cap mètode d'actualitzar) i després l'esborra amb `remove`.

El nom d'un estudi és únic: si executes `Pas2Crear` dues vegades seguides, la segona falla.
Executa `Pas3ModificarIEsborrar` per esborrar-lo i torna a començar.

## Recepta: de JDBC a Hibernate (paquet `receptaorm`)

El mateix programa escrit dues vegades. A `abans` el DAO fa servir JDBC; a `despres`, Hibernate.
La interfície `JocDao` i el cos del `Programa` són idèntics: el que canvia és **com** es desen les dades.
Fa servir la taula `joc` de `gamevault_proves` (només cal que `sql/01_gamevault_proves.sql` estigui carregat).

1. Executa **`abans.Programa`** i guarda't la sortida.
2. Executa **`despres.Programa`**: la sortida ha de ser la mateixa, amb unes línies `Hibernate:`
   que mostren el SQL que Hibernate escriu per nosaltres.
3. Compara les dues carpetes (a IntelliJ: selecciona els dos fitxers, botó dret › *Compare Files*, o `Ctrl+D`).

La recepta, pas a pas:

| Pas | Què fas | Fitxer |
|---|---|---|
| 1 | Afegeix `hibernate-core` al `pom.xml` (el driver de MariaDB ja hi era) | `pom.xml` |
| 2 | Converteix la classe del model en **entitat**: `@Entity`, `@Table`, `@Id` + `@GeneratedValue`, `@Column` quan el nom de la columna no és el de l'atribut, i un constructor buit. Treu el `setId` | `Joc` |
| 3 | Canvia `Connexio` per `Orm`: una `SessionFactory` i `addAnnotatedClass(Joc.class)` | `Orm` |
| 4 | La interfície del DAO **no es toca** | `JocDao` |
| 5 | Escriu el DAO nou mètode a mètode: el `SELECT` passa a `find` o HQL, l'`INSERT` a `persist`, l'`UPDATE` a `merge` i el `DELETE` a `remove`, amb una transacció a cada escriptura. Desapareixen `aJoc`, `llegeixLlista` i `omple` | `JocDaoHibernate` |
| 6 | Al programa, canvia la línia que obre la connexió i la que crea el DAO. Tanca `Orm` al final | `Programa` |

**Repte** (`receptaorm.repte`): `ProgramaJugadors` funciona amb JDBC sobre la taula `jugador`.
Aplica-hi la recepta: segueix els `TODO PAS 2`, `TODO PAS 3`, `TODO PAS 5` i `TODO PAS 6`.
Quan acabis, la sortida ha de ser la mateixa que amb JDBC.

## De Hibernate a SQL: 20 exercicis (paquet `hibernatesql`)

Són els exercicis de la web **[De Hibernate a SQL](https://0486-hibernate-a-sql.ignaciolopez000.workers.dev)**,
a punt per executar. La teoria, les pistes i el lloc per escriure les respostes són a la web.

### Abans de començar

- Si ja tenies el repositori clonat, actualitza'l amb `git pull` (a IntelliJ: *Git › Pull*).
- Cal MariaDB en marxa, amb l'usuari `dam2` i la base de dades `gamevault_proves` (si no els tens,
  executa com a root `sql/00_usuari_dam2.sql` i `sql/01_gamevault_proves.sql`).
- Executa **`ReiniciaDades`**: deixa les dades com al principi. Ha d'escriure
  `Base de dades a punt: 24 jocs, 12 jugadors i 40 ressenyes.`

### Com es fa cada exercici

1. Obre la classe (`Exercici01`, `Exercici02`…) i llegeix l'enunciat, al comentari de dalt.
2. **Abans d'executar res**, escriu quin SQL creus que enviarà Hibernate.
3. Prem el triangle verd ▶ i compara la teva resposta amb el que surt a la consola:
   - les línies `Hibernate:` són l'SQL que s'envia a la base de dades;
   - les línies `>>>` són el resultat;
   - les línies `---` diuen per on va el programa, per saber **en quin moment** surt cada sentència.

| Exercicis | Què has de fer |
|---|---|
| 1 a 8, 10, 11, 14, 15, 19 i 20 | Endevinar l'SQL |
| 9 i 12 | Escriure tu l'HQL: segueix el `TODO`. Fins que no ho facis, surten 0 resultats |
| 13, 16, 17 i 18 | Dir quantes sentències s'envien, quines i quan |

### A tenir en compte

- Els exercicis **15 a 19 modifiquen dades**. Executa `ReiniciaDades` abans de repetir-los i abans de
  tornar als anteriors: si no, els resultats canvien (i el 15 i el 18 fallen la segona vegada).
- `ReiniciaDades` esborra `gamevault_proves` i la torna a crear. Si hi tenies els procediments de
  `sql/03_procediments_gamevault.sql`, els hauràs de tornar a crear.
- Prova de canviar el codi: un altre id, un altre gènere, treure el `commit`… És la millor manera d'entendre-ho.
