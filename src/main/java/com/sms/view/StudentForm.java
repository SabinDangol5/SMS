package com.sms.view;

import com.sms.dto.Student;
import com.sms.service.StudentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class StudentForm {
    public void form() {
        StudentService studentService = new StudentService();
        JFrame f = new JFrame("ImageIcon frame");
        String[] columns = {"Id", "Name", "Address", "Gender", "hobbies", "courses"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        List<Student> allStudents = studentService.getAllStudents();
        for (Student student : allStudents) {
            model.addRow(new Object[]{student.getId(), student.getName(), student.getAddress(), student.getGender()});
        }
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);


        f.setSize(290, 500);
        f.setVisible(true);
        f.setLayout(new FlowLayout());


        ImageIcon i = new ImageIcon("D:\\background image.jpg");
        f.setIconImage(i.getImage());

        JLabel nameL = new JLabel("Name");
        JTextField nameF = new JTextField(20);

        JLabel addressL = new JLabel("Address");
        JTextField addressF = new JTextField(20);

        JLabel phoneL = new JLabel("Phone");
        JTextField phoneF = new JTextField(20);

        JLabel genderL = new JLabel("Gender");
        JRadioButton maleBtn = new JRadioButton("Male");
        JRadioButton femaleBtn = new JRadioButton("Female");


        ButtonGroup bg = new ButtonGroup();
        bg.add(maleBtn);
        bg.add(femaleBtn);


        JCheckBox reading = new JCheckBox("Reading");
        JCheckBox sports = new JCheckBox("Sports");
        JCheckBox music = new JCheckBox("Music");

        String courses[] = {
                "Computer Science",
                "Information Technology",
                "Business Studies",
                "Computer Engineering"
        };

        JComboBox<String> courseBox =
                new JComboBox<>(courses);


        TextArea t = new TextArea(5, 30);

        JButton submitBtn = new JButton("Submit");


        f.add(nameL);
        f.add(nameF);
        f.add(addressL);
        f.add(addressF);

        f.add(genderL);
        f.add(maleBtn);
        f.add(femaleBtn);

        f.add(new JLabel("Hobbies"));

        f.add(reading);
        f.add(sports);
        f.add(music);


        f.add(new JLabel("Course"));
        f.add(courseBox);
        f.add(t);

        f.add(submitBtn);
        f.add(scroll);

        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String resName = nameF.getText();
                String resAddress = addressF.getText();
                String resPhone = phoneF.getText();

                String gender = "";
                if (maleBtn.isSelected()) {
                    gender = "Male";
                } else if (femaleBtn.isSelected()) {
                    gender = "Female";
                }

                String hobbies = "";
                if (reading.isSelected()) {
                    hobbies += "Reading ";
                }
                if (sports.isSelected()) {
                    hobbies += "Sports ";
                }
                if (music.isSelected()) {
                    hobbies += "Music ";
                }


                String course = (String) courseBox.getSelectedItem();


                Student studObj = new Student();
                studObj.setName(resName);
                studObj.setAddress(resAddress);
                studObj.setCourses(course);
                studObj.setGender(gender);
                studObj.setHobbies(hobbies);

//                displayStudent(studObj);
                studentService.save(studObj);
                model.setRowCount(0);
                List<Student> allStudents = studentService.getAllStudents();
                for (Student student : allStudents) {
                    model.addRow(new Object[]{student.getId(), student.getName(), student.getAddress(), student.getGender()});
                }
            }


            public void displayStudent(Student s) {
                String message = "Name: " + s.getName() +
                        "\nAddress: " + s.getAddress() +
                        "\nGender: " + s.getGender() +
                        "\nHobbies: " + s.getHobbies() +
                        "\nCourse: " + s.getCourses();

                JOptionPane.showMessageDialog(null, message);
            }

        });
    }
}
