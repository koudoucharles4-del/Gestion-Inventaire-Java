import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * PROJET : Système de Gestion d'Inventaire
 * CANDIDAT : KOUDOU Jean Charles Michael
 * DESCRIPTION : Application Java Swing pour la gestion de stock.
 */

// 1. Classe Modèle pour les données
class Produit {
    private String nom;
    private int quantite;
    private double prix;

    public Produit(String nom, int quantite, double prix) {
        this.nom = nom;
        this.quantite = quantite;
        this.prix = prix;
    }

    public String getNom() { return nom; }
    public int getQuantite() { return quantite; }
    public double getPrix() { return prix; }
    public double getValeurTotale() { return quantite * prix; }
}

// 2. Classe Principale (Interface et Logique)
public class GestionInventaire extends JFrame {
    private JTextField txtNom, txtQuantite, txtPrix;
    private DefaultTableModel tableModel;
    private JTable table;
    private ArrayList<Produit> listeProduits;

    public GestionInventaire() {
        // Configuration de la fenêtre
        setTitle("Gestion de Stock - KOUDOU Jean Charles");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 245, 245));
        
        listeProduits = new ArrayList<>();

        // --- SECTION NORD : FORMULAIRE ---
        JPanel panelSaisie = new JPanel(new GridLayout(4, 2, 10, 10));
        panelSaisie.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelSaisie.setBackground(Color.WHITE);

        panelSaisie.add(new JLabel("Nom du Produit :"));
        txtNom = new JTextField();
        panelSaisie.add(txtNom);

        panelSaisie.add(new JLabel("Quantité en Stock :"));
        txtQuantite = new JTextField();
        panelSaisie.add(txtQuantite);

        panelSaisie.add(new JLabel("Prix Unitaire (CFA) :"));
        txtPrix = new JTextField();
        panelSaisie.add(txtPrix);

        JButton btnAjouter = new JButton("Ajouter au Stock");
        btnAjouter.setBackground(new Color(0, 150, 136)); // Couleur professionnelle
        btnAjouter.setForeground(Color.WHITE);
        btnAjouter.setFocusPainted(false);
        panelSaisie.add(btnAjouter);

        // --- SECTION CENTRE : TABLEAU ---
        String[] colonnes = {"Désignation", "Quantité", "Prix Unit.", "Valeur Totale"};
        tableModel = new DefaultTableModel(colonnes, 0);
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.getTableHeader().setBackground(new Color(33, 33, 33));
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("État actuel du Stock"));

        // --- LOGIQUE DU BOUTON ---
        btnAjouter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actionAjouter();
            }
        });

        // Mise en page globale
        setLayout(new BorderLayout());
        add(panelSaisie, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Footer avec total général
        JLabel lblFooter = new JLabel("Application développée pour Yelen Assurance", JLabel.CENTER);
        lblFooter.setFont(new Font("Arial", Font.ITALIC, 10));
        add(lblFooter, BorderLayout.SOUTH);
    }

    private void actionAjouter() {
        try {
            String nom = txtNom.getText().trim();
            String strQte = txtQuantite.getText().trim();
            String strPrix = txtPrix.getText().trim();

            if (nom.isEmpty() || strQte.isEmpty() || strPrix.isEmpty()) {
                throw new Exception("Tous les champs sont obligatoires.");
            }

            int qte = Integer.parseInt(strQte);
            double prix = Double.parseDouble(strPrix);

            // Création de l'objet métier
            Produit p = new Produit(nom, qte, prix);
            listeProduits.add(p);

            // Mise à jour visuelle du tableau
            tableModel.addRow(new Object[]{
                p.getNom(), 
                p.getQuantite(), 
                p.getPrix() + " CFA", 
                p.getValeurTotale() + " CFA"
            });

            // Nettoyage des champs
            txtNom.setText("");
            txtQuantite.setText("");
            txtPrix.setText("");
            txtNom.requestFocus();

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Erreur : La quantité et le prix doivent être des nombres.", "Erreur Saisie", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Champs vides", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Lancement du programme
    public static void main(String[] args) {
        // Look and Feel système pour une meilleure apparence
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        
        SwingUtilities.invokeLater(() -> {
            new GestionInventaire().setVisible(true);
        });
    }
}