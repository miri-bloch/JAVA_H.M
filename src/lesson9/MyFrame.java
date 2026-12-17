package lesson9;

import javax.swing.*;

public class MyFrame extends JFrame {
    private JPanel AcadEducation;
    private JLabel title;
    private JTextField firstNameText;
    private JTextField lastNameText;
    private JTextField idText;
    private JSpinner salaryText;
    private JLabel salary;
    private JComboBox<Specialty> specificialityText;
    private JLabel specificiality;
    private JLabel Education;
    private JCheckBox checkBox1;
    private JButton saveButton;
    private JButton Menu;

    public MyFrame() {
        setContentPane(AcadEducation);
        setTitle("Fill in the worker information");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        salaryText.setModel(new SpinnerNumberModel(3000, 3000, 10000, 1000));
        specificialityText.setModel(new DefaultComboBoxModel<>(Specialty.values()));
        saveButton.addActionListener(e -> save());
        pack();
        setSize(400,400);
        setVisible(true);
        setLocationRelativeTo(null);


    }
    private void save() {
        String id = idText.getText();
        boolean edu = checkBox1.isSelected();
        Specialty spec = (Specialty) specificialityText.getSelectedItem();
        int salaryValue = (Integer) salaryText.getValue();
        String last = lastNameText.getText();
        String first = firstNameText.getText();

        worker w = new worker(id, edu, spec, salaryValue, last, first);
        WorkerManager.getInstance().addWorker(w);
    }
}
