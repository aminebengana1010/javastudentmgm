# EduPresence - Documentation Complete

## Projet de gestion des presences - S6 3IIR

---

## 1. ARCHITECTURE DU PROJET

### Structure des dossiers

```
projet_java_v1_simple/
├── src/
│   ├── model/          # Les classes (objets) : Etudiant, Classe, Cours, etc.
│   ├── dao/            # Acces a la base de donnees : lire, ecrire, supprimer
│   ├── ui/             # Les fenetres : LoginWindow, MainWindow, EtudiantWindow
│   └── Main.java       # Point d'entree (demarrage)
├── sql/
│   └── base_de_donnees.sql  # Le script SQL pour creer la DB
└── EduPresence_Simple.html  # Version web (HTML/JS)
```

### Schema relationnel (UML simplifie)

```
Professeur (1) ----< (plusieurs) Cours
Cours (1) ----< Seance
Classe (1) ----< Etudiant
Classe (1) ----< Cours
Seance (1) ----< Presence
Etudiant (1) ----< Presence
Etudiant (1) ----< Notification
```

---

## 2. LES MODELES (src/model/)

Ce sont les objets Java. Cada classe = una table en DB.

### Etudiant.java - L'etudiant (l'enfant diali)

```java
package model;  // Paket diali, kay regroupi les classes par theme
```
**Darija:** Hada howa le dossier diali lprofesseur kaydir des classes. Kayan `model`, `dao`, `ui`.

```java
public class Etudiant {  // Classe publique, KAYN public wla private
```
**Darija:** Hada kayna3mel objet "Etudiant". Kan 3ndna des attributs (donnees).

```java
    private int idEtudiant;      // L'ID unique dial l'etudiant (1, 2, 3...)
    private String nom;          // L'nom de famille
    private String prenom;        // Le prenom
    private String email;         // L'email dial l'etudiant
    private String codeEtudiant; // Code unique mel admin (ETU001, ETU002...)
    private int idClasse;        // L'ID dial la classe (reference)
```
**Darija:** Hado kayna3mel les colonnes dial la table Etudiant. `private` kayt3ni ghir lclasse itself kayt3rf bihom.

```java
    public Etudiant() {
    }  // Constructeur vide - par defaut Java khadam bih
```
**Darija:** Constructeur khawi. Kaykhdem bla parametres. Java khadam bih automaticement.

```java
    public Etudiant(int idEtudiant, String nom, String prenom,
                    String email, String codeEtudiant, int idClasse) {
```
**Darija:** Constructeur b7al dial C - kayakhod parametres w kay3awed lehmam lik.

```java
        this.idEtudiant = idEtudiant;
        this.nom = nom;
        // this.x kayt3ni "l'attribut x dial hada l'objet"
```
**Darija:** `this` kayt3ni lcolumn dial l'objet diali. Kay7alagh men `idEtudiant` parametre l`this.idEtudiant`.

```java
    public int getIdEtudiant() { return idEtudiant; }  // Getter - kayre3i lID
    public void setNom(String nom) { this.nom = nom; }  // Setter - kay setter lnom
```
**Darija:** Getters kayrj3ou les valeur, Setters kay7atou. Hada le principe "encapsulation" - kay5fou ldonnees.

```java
    @Override
    public String toString() {
        return codeEtudiant + " - " + prenom + " " + nom;
    }
```
**Darija:** Kayna3mel affichage dial l'etudiant fi ComboBox. Kan jbed 7aja, kayban lik "ETU001 - Salma Sabri".

---

### Classe.java - La classe (group dial lstudents)

```java
public class Classe {
    private int idClasse;     // ID unique dial la classe
    private String nom;       // Le nom (3IIRG1, GL-1A...)
    private String filiere;   // La filiere (Genie Logiciel...)
```
**Darija:** Hada howa lgroup. Kayan ID, nom diali, w filiere (spesyalite).

```java
    @Override
    public String toString() { return nom; }
```
**Darija:** Kan9adarou fel ComboBox, kayban ghir lnom dial la classe, bla ID.

---

### Cours.java - Le cours / matiere

```java
    private int idCours;
    private String nom;      // Algorithmique, Java, SQL...
    private String jour;     // Lundi, Mardi...
    private String heure;    // 08:00-10:00
    private int idClasse;   // Quelle classe ?
    private int idProfesseur; // Qui anime ?
```
**Darija:** Hada howa le cours. Kayb9a kayrbot bel classe wel professeur.

---

### Seance.java - Une seance (1 cours 1 jour)

```java
    private int idSeance;
    private int idCours;      // Quel cours ?
    private String dateSeance; // Quelle date ? (2026-05-01)
```
**Darija:** Seance howa lmoment dial le cours. Yawm jdid = seance jdida.

---

### Presence.java - L'appel (presence dial l'etudiant)

```java
    private int idPresence;
    private int idEtudiant;  // Qui ?
    private int idSeance;    // Quand ? (quelle seance)
    private String statut;   // Present / Absent / Retard / Justifie
```
**Darija:** Hada kayrkjbou l'appel. Kayan chi wahed, kanemchiw, retar, wila justificatif.

---

### Notification.java - Message lil etudiant

```java
    private int idNotification;
    private int idEtudiant;  // Lil man ?
    private String message;   // Kaysmilchi kay3ref
```
**Darija:** Kan9adro nsifto notification l etudiant (m3ak chi absence, retar...).

---

### Professeur.java - L'professeur

```java
    private int idProfesseur;
    private String nom;
    private String prenom;
    private String email;        // Pour login
    private String motDePasse;   // Pour login
    private boolean admin;       // Admin wla prof normal
```
**Darija:** Lprofesseur kay9dar ilogin. Admin kayan3emmel kolchi, prof normal ghir des choses limitrophes.

---

## 3. LES DAO (src/dao/)

DAO = Data Access Object. Kayan tkhal9 bihom kay parler m3a la base de donnees.

### EtudiantDAO.java - Gestion etudiants

```java
private static List<Etudiant> etudiants = new ArrayList<>();
```
**Darija:** Hada list static - kayb9a fi lmemoire m3a lprogramme. Ma3andou chi DB connection pour l'instant.

```java
public List<Etudiant> getAllEtudiants() {
    return new ArrayList<>(etudiants);  // kayrj3 kolchi
}
```
**Darija:** Kan9adro tous les etudiants. Kayan3emmelkopie dyal ArrayList.

```java
public void addEtudiant(Etudiant etudiant) {
    etudiant.setIdEtudiant(nextId++);  // ID automatique
    etudiants.add(etudiant);           // Ajouter lalist
}
```
**Darija:** Kan3emmel ajouter etudiant jdid. Kay3oti ID automatique (1, 2, 3...).

---

### ClasseDAO.java - Gestion classes

```java
static {
    // Initialiser les classes 3IIRG1 a 3IIRG10
    for (int i = 1; i <= 10; i++) {
        classes.add(new Classe(nextId++, "3IIRG" + i, "Genie Informatique"));
    }
}
```
**Darija:** Kan khala9 automatiquement 10 classes (3IIRG1 l3ad 3IIRG10) kan9abloh.

```java
public void deleteClasse(int idClasse) {
    classes.removeIf(c -> c.getIdClasse() == idClasse);
}
```
**Darija:** Lambda expression fi Java. Kay9es les classes kaysupprimer hado.

---

### CoursDAO.java - Gestion cours/matieres

```java
public List<Cours> getAllCours() {
    // Connexion SQL Server
    Connection conn = DriverManager.getConnection(
        "jdbc:sqlserver://localhost:1433;databaseName=GestionPresence;",
        "sa", "your_password"
    );
```
**Darija:** Hada kay9esb m3a SQL Server. JDBC howa le driver SQL Server pour Java.

```java
    PreparedStatement ps = conn.prepareStatement("SELECT * FROM Cours");
    ResultSet rs = ps.executeQuery();
    while (rs.next()) {  // Kan jbed ligne barka
        Cours c = new Cours();
        c.setIdCours(rs.getInt("idCours"));
        c.setNom(rs.getString("nom"));
        // ...
        list.add(c);
    }
```
**Darija:** `PreparedStatement` kayprotege mel SQL injection. `ResultSet` howa les resultats dial la requete.

```java
public void addCours(Cours cours) {
    PreparedStatement ps = conn.prepareStatement(
        "INSERT INTO Cours (nom, jour, heure, idClasse, idProfesseur) VALUES (?, ?, ?, ?, ?)"
    );
```
**Darija:** Les `?` kayna3milou protection - kayt3tina flexibilite.

---

### PresenceDAO.java - L'appel

```java
public void addPresence(int idEtudiant, int idSeance, String statut) {
    // Backend connection disabled - do nothing
}
```
**Darija:** Pour l'instant ma3andou chi connexion. Walakin lstructure kayna.

---

### SeanceDAO.java - Les seances

```java
public List<Seance> getAllSeances() {
    return new ArrayList<>();  // Liste vide pour l'instant
}
```
**Darija:** Ghir mock - ma3andou DB.

---

### ProfesseurDAO.java - Login

```java
public Professeur login(String email, String motDePasse) {
    // Backend disabled - return dummy data
    return new Professeur(1, "TestProfesseur", email, email, motDePasse, false);
}
```
**Darija:** Kayrj3 prof bidoun verif. Pour test.

---

### NotificationDAO.java - Notifications

```java
public List<Notification> getNotificationsByEtudiant(int idEtudiant) {
    return new ArrayList<>();
}
```
**Darija:** Liste vide pour l'instant.

---

## 4. LES FENETRES (src/ui/)

### LoginWindow.java - La page de connexion

```java
public class LoginWindow extends JFrame {  // Extend = hirita
```
**Darija:** JFrame howa la fenetre Swing. Kan hirito kayna3milou `add()` w `setVisible()`.

```java
    setTitle("Connexion");
    setSize(360, 220);              // Lariker dial la fenetre (largeur, 3ard)
    setLocationRelativeTo(null);    // Kaydirha fi lestikbal
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
```
**Darija:** Configuration dial la fenetre. EXIT_ON_CLOSE kay5fi lprogramme kan nsermi la fenetre.

```java
    JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
```
**Darija:** GridLayout kay9asem la fenetre lgrid 3 lignes, 2 colonnes, 10px gap.

```java
    emailField = new JTextField();           // Champ texte dial l'email
    passwordField = new JPasswordField();    // Champ masque dial lmDP
```
**Darija:** TextField katan3emlou ecrire, PasswordField kay5fi lmDP bstars ***.

```java
    loginButton.addActionListener(event -> login());
```
**Darija:** ActionListener kaynsma3 click 3la lbouton. Lambda expression fi Java 8.

```java
    private void login() {
        String email = emailField.getText().trim();
        String motDePasse = new String(passwordField.getPassword()).trim();
```
**Darija:** `trim()` kaynsupprimer lespaces avant w ba3d. `getPassword()` kayrj3 array char, kayan3emmilou String.

```java
        dispose();                        // Kaynsermi la fenetre dial login
        new MainWindow(professeur).setVisible(true);  // Kay5al9 la fenetre principale
    }
```
**Darija:** `dispose()` kaynsermi w kay7rbe lmemoire. `setVisible(true)` kaywal9i la fenetre.

```java
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginWindow().setVisible(true));
    }
```
**Darija:** `invokeLater` kay9esb l GUI fi thread speciale (Event Dispatch Thread). Ijeb lGUI t charger b tartib.

---

### MainWindow.java - Le dashboard principal

```java
public class MainWindow extends JFrame {
    private JTabbedPane tabs = new JTabbedPane();
    tabs.add("Etudiants", buildEtudiantsPanel());
    tabs.add("Classes",   buildClassesPanel());
    tabs.add("Presences", buildPresencesPanel());
    tabs.add("Cours",     buildCoursPanel());
    tabs.add("Rapports",  buildRapportsPanel());
```
**Darija:** JTabbedPane kayna3mel onglets. Kayan5tar l Wilderness. Tab par tab.

```java
    // ONGLET ETUDIANTS - buildEtudiantsPanel()
    etudiantModel = new DefaultTableModel(
        new String[]{"Code", "Nom", "Prenom", "Email", "Classe"}, 0
    );
    JTable table = new JTable(etudiantModel);
```
**Darija:** DefaultTableModel howa le model dial la table. Kay2abel les donnes b kolom (titre) w 0 lignes initial.

```java
    JPanel form = new JPanel(new GridLayout(6, 2, 10, 10));
    nomField = new JTextField();
    // ...
    JButton addButton = new JButton("Ajouter etudiant");
    addButton.addActionListener(event -> ajouterEtudiant());
```
**Darija:** Formulaire dial ajout etudiant. Grid 6 lignes (nom, prenom, email, code, classe, bouton).

```java
    // ONGLET COURS - buildCoursPanel()
    coursModel = new DefaultTableModel(
        new String[]{"ID", "Nom", "Jour", "Heure", "Classe"}, 0
    );
```
**Darija:** Tableau dial cours - aykon fih tous les matieres.

```java
    // CHARGER DONNEES
    chargerEtudiants();    // Kay2ra tous les etudiants mlish DB
    chargerClasses();      // Kay2ra toutes les classes
    chargerCoursTable();   // Kay2ra tous les cours
    chargerPresences();    // Kay2ra tous les presences
```
**Darija:** Hado les methodes kay2bou les donnees mn lDAO w kayrj3ouhom lil GUI.

```java
    private void ajouterEtudiant() {
        if (nomField.getText().trim().isEmpty() || ...) {
            JOptionPane.showMessageDialog(this, "Remplis les champs importants.");
            return;
        }
    }
```
**Darija:** Validation - kan chi champ khawi, kaywarni b pop-up w may9darch ajouter.

```java
        Classe classe = (Classe) classeBox.getSelectedItem();
        Etudiant etudiant = new Etudiant();
        etudiant.setNom(nomField.getText().trim());
        etudiant.setCodeEtudiant(codeField.getText().trim());
```
**Darija:** `getSelectedItem()` kayrj3 l objet dial Classe. Cast `(Classe)` kayt3ni nhotou f type Classe.

```java
        etudiantDAO.addEtudiant(etudiant);  // Ajouter ldakhl lDAO
        chargerEtudiants();                   // Rafrachir la table
        viderFormulaireEtudiant();           // Nsawwab lformulaire
    }
```
**Darija:** Apres ajout, kaynraj3 le tableau bil donne jdida.

```java
    private void ajouterCours() {
        // Kan 7tah l7war dial SQL insert
        coursDAO.addCours(cours);
        chargerCoursTable();
        JOptionPane.showMessageDialog(this, "Matiere ajoutee.");
    }
```
**Darija:** Meme principe b Cours.

---

### EtudiantWindow.java - Espace etudiant

```java
    NotificationDAO notificationDAO = new NotificationDAO();
    List<Notification> notifications =
        notificationDAO.getNotificationsByEtudiant(etudiant.getIdEtudiant());
```
**Darija:** Hada lfentr dial etudiant - kayn9dar ichof les notifications dialo.

---

## 5. LA BASE DE DONNEES (sql/base_de_donnees.sql)

### Creer la DB

```sql
IF DB_ID('SuiviPresenceSimple') IS NULL
BEGIN
    CREATE DATABASE SuiviPresenceSimple;
END
GO
```
**Darija:** Kan khala9 labase "SuiviPresenceSimple" kan machi kayna.

### Les tables

```sql
CREATE TABLE Etudiant (
    id_etudiant INT IDENTITY(1,1) PRIMARY KEY,
    -- IDENTITY(1,1) = automatique 1, 2, 3...
    nom NVARCHAR(100) NOT NULL,
    -- NVARCHAR = texte unicode, NOT NULL = khalsy
    code_etudiant NVARCHAR(50) NOT NULL UNIQUE,
    -- UNIQUE = maykunar chi code twice
    id_classe INT NOT NULL,
    FOREIGN KEY (id_classe) REFERENCES Classe(id_classe)
    -- Clé etrangere : kaysol les etudiants bel classes
);
```
**Darija:** Chaque table kayan PK (Primary Key) diala, w FK (Foreign Key) kayrbot les tables ba3d b3d.

### Les donnees initiales

```sql
INSERT INTO Professeur (nom, prenom, email, mot_de_passe, est_admin)
VALUES ('Systeme', 'Admin', 'admin@emsi.ma', 'admin123', 1);
-- Login par defaut: admin@emsi.ma / admin123

INSERT INTO Etudiant (nom, prenom, email, code_etudiant, id_classe)
VALUES ('Sabri', 'Salma', 's.sabri@etudiant.ma', 'ETU001', 1);
-- Etudian 1 fi Classe 1 (GL-1A)
```

---

## 6. LA VERSION WEB (EduPresence_Simple.html)

### Structure HTML

```html
<body>
    <aside class="sidebar">        <!-- Le menu dial gauche -->
    <main class="main">            <!-- Le contenu principal -->
```
**Darija:** Layout sidebar + main. CSS Flexbox.

```html
    <section id="page-etudiants" class="page">
        <div class="toolbar">
            <input id="searchStudentInput" type="text">
            <select id="classFilterSelect">...</select>
            <button id="addStudentBtn" class="btn green">+ Nouvel etudiant</button>
        </div>
```
**Darija:** Toolbar dial ltab etudiants. Recherche, filtre par classe, bouton ajout.

### Les donnees JS

```javascript
const students = [
    { id: 1, code: "ETU001", name: "Salma Sabri", classe: "GL-1A" },
    // ...
];
```
**Darija:** Array d'objets etudiants. Kayan kolchi local fi navigateur.

```javascript
let attendance = JSON.parse(localStorage.getItem("dashboard_simple_attendance")) || [
    { studentId: 1, date: "2026-04-20", status: "Present" },
    // ...
];
```
**Darija:** `localStorage` kayb9a kayhfd les donnes fi navigateur. `JSON.parse` kay7wel ltexte l objet.

### Les fonctions principales

```javascript
function showPage(pageName) {
    document.querySelectorAll(".menu-item").forEach(function(button) {
        button.classList.toggle("active", button.dataset.page === pageName);
    });
```
**Darija:** Kaynavigator bin les pages. Kay3mil `active` class lil bouton maktub.

```javascript
function renderStudents() {
    const searchValue = document.getElementById("searchStudentInput").value.toLowerCase();
    students.forEach(function(student) {
        if (!matchesSearch || !matchesClass) return;
        // Kayan add lil HTML
    });
}
```
**Darija:** Filtring - kayfiltrer les etudiants bin jbed w kayn'afficher ghir hado lli kaymatlo.

```javascript
function saveStatus(status) {
    attendance.push({ studentId: studentId, date: date, status: status });
    localStorage.setItem("dashboard_simple_attendance", JSON.stringify(attendance));
    renderAll();
}
```
**Darija:** Kay ajouter lpresence llarray w kayhfd fi localStorage.

### Les modales

```javascript
document.getElementById("addStudentBtn").addEventListener("click", function() {
    document.getElementById("modalAddStudent").classList.add("active");
});
```
**Darija:** Click 3la bouton = kaywal9i la modale. CSS `.modal.active { display: flex; }`.

```css
.modal {
    display: none;
    position: fixed;           /* Kayfghilha fi l Wilderness */
    top: 0; left: 0; right: 0; bottom: 0;
    background: rgba(0,0,0,0.4); /* Overlay sombre */
    justify-content: center;
    align-items: center;
}
```
**Darija:** Modale howa div fixe fi lestikbal. Kayjreb overlay w content fi lwerka.

### Les graphiques (Chart.js)

```javascript
donutChart = new Chart(document.getElementById("donutChart"), {
    type: "doughnut",  // Kayn affichage donut
    data: {
        labels: ["Absent", "Present", "Justifie", "Retard"],
        datasets: [{ data: [absentCount, presentCount, ...], ... }]
    },
    options: { cutout: "68%" }  /* Kaydir ltrou dial donut khafi */
});
```
**Darija:** Chart.js kayna3mel les graphiques. Doughnut = cercle m3eqqel.

---

## 7. FLUX DE L'APPLICATION

### Login

```
LoginWindow -> [email + mdp] -> login()
  -> new MainWindow(professeur)
  -> add(tabs) + chargerEtudiants() + chargerClasses() ...
  -> setVisible(true)
```

### Ajouter etudiant

```
Click "Ajouter etudiant"
  -> ajouterEtudiant()
  -> Validation (champs vides ?)
  -> new Etudiant() + setXxx()
  -> etudiantDAO.addEtudiant(etudiant)
  -> chargerEtudiants()
  -> viderFormulaireEtudiant()
  -> JOptionPane "Etudiant ajoute."
```

### Ajouter matiere

```
Click "Ajouter matiere"
  -> ajouterCours()
  -> Validation
  -> new Cours() + setXxx()
  -> coursDAO.addCours(cours)
  -> chargerCoursTable()
  -> vider formulaire
```

---

## 8. COMMANDES UTILES

### Compiler (ligne de commande)

```bash
cd projet_java_v1_simple
javac -d out -cp "lib/*" src/**/*.java
```

### Executer

```bash
java -cp out ui.LoginWindow
```

### Creer la DB SQL Server

```bash
sqlcmd -S localhost -U sa -P your_password -i sql/base_de_donnees.sql
```

###Ouvrir le dashboard web

```
Ouverlir EduPresence_Simple.html fel navigateur.
```

---

## 9. AMELIORATIONS A FAIRE

1. **Connexion DB** - Les DAO returned ghir mock data. Il faut ajouter la vraie connexion SQL Server.
2. **CRUD complet** - Ajouter UPDATE w DELETE pour les etudiants, cours, classes.
3. **Login reel** - Verifier email + mdp men la DB.
4. **API backend** - Pour la version HTML, ajouter un serveur Node/PHP pour persister.
5. **UML diagramme** - Generer le diagramme de classes avec StarUML wala PlantUML.
6. **Tests** - Ajouter JUnit tests pour les DAO.
