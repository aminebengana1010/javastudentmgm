package ui;

import dao.NotificationDAO;
import model.Etudiant;
import model.Notification;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.util.List;

public class EtudiantWindow extends JFrame {

    public EtudiantWindow(Etudiant etudiant) {
        setTitle("Espace etudiant");
        setSize(500, 400);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.append("Etudiant : " + etudiant.getPrenom() + " " + etudiant.getNom() + "\n");
        area.append("Code : " + etudiant.getCodeEtudiant() + "\n\n");
        area.append("Notifications : \n");

        NotificationDAO notificationDAO = new NotificationDAO();
        List<Notification> notifications = notificationDAO.getNotificationsByEtudiant(etudiant.getIdEtudiant());

        if (notifications.isEmpty()) {
            area.append("- Aucune notification\n");
        } else {
            for (Notification notification : notifications) {
                area.append("- " + notification.getMessage() + "\n");
            }
        }

        add(new JScrollPane(area));
    }
}
