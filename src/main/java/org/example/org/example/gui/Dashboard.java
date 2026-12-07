package org.example.gui;

import org.example.controller.Controller;
import javax.swing.*;
import java.awt.*;
import java.util.*;

public class Dashboard extends JFrame {
    private final Controller controller;
    private final JPanel pages = new JPanel(new CardLayout());
    private final Map<String,ModulePanel> panels = new LinkedHashMap<>();
    private String currentPage="Dashboard";

    public Dashboard() {
        super("Hotel Management System");
        controller=new Controller(this);
        setSize(1250,820);setMinimumSize(new Dimension(950,650));
        setDefaultCloseOperation(EXIT_ON_CLOSE);setLocationRelativeTo(null);
        buildUI();
        showPage("Dashboard");
    }

    private void buildUI(){
        JPanel root=new JPanel(new BorderLayout());AppStyle.stylePanel(root);
        JPanel sidebar=new JPanel();sidebar.setPreferredSize(new Dimension(210,0));
        sidebar.setBackground(AppStyle.SIDEBAR);sidebar.setLayout(new BoxLayout(sidebar,BoxLayout.Y_AXIS));
        JLabel logo=new JLabel("  HOTEL MANAGER");logo.setForeground(Color.WHITE);
        logo.setFont(AppStyle.BRAND);
        logo.setForeground(new Color(222, 190, 139));
        logo.setBorder(BorderFactory.createEmptyBorder(26, 14, 27, 8));
        sidebar.add(logo);
        JPanel accentLine = new JPanel();
        accentLine.setBackground(AppStyle.ACCENT);
        accentLine.setMaximumSize(new Dimension(Integer.MAX_VALUE, 2));
        accentLine.setPreferredSize(new Dimension(190, 2));
        sidebar.add(accentLine);
        sidebar.add(Box.createVerticalStrut(12));

        String[] menu={"Dashboard","Rooms","Clients","Bookings","Employees","Services","Payments","Components"};
        for(String name:menu){
            JButton b=new JButton(name);AppStyle.styleSidebarButton(b);
            sidebar.add(b);b.addActionListener(e->showPage(name));
        }

        addModule("Dashboard",new String[]{"Section","Total"},true);
        addModule("Rooms",new String[]{"ID","Room Number","Room Type","Status","Price per Night"},true);
        addModule("Clients",new String[]{"ID","Full Name","Phone","Email"},true);
        addModule("Bookings",new String[]{"ID","Guest","Room","Check-in","Check-out","Total Price"},true);
        addModule("Employees",new String[]{"ID","Full Name","Position","Phone","Salary"},true);
        addModule("Services",new String[]{"ID","Service Name","Price"},true);
        addModule("Payments",new String[]{"ID","Booking ID","Guest","Room","Amount","Method","Date"},true);
        pages.add(new ComponentsPanel(),"Components");

        root.add(sidebar,BorderLayout.WEST);root.add(pages,BorderLayout.CENTER);setContentPane(root);
    }

    private void addModule(String name,String[] columns,boolean actions){
        ModulePanel panel=new ModulePanel(name,columns,
                ()->controller.add(name),()->controller.edit(name),
                ()->controller.delete(name),()->controller.load(name));
        panels.put(name,panel);pages.add(panel,name);
    }

    public void showPage(String name){
        currentPage=name;((CardLayout)pages.getLayout()).show(pages,name);
        if(!name.equals("Components"))controller.load(name);
    }
    public void setRows(String page,java.util.List<Object[]> rows){
        ModulePanel panel=panels.get(page);if(panel!=null)panel.setRows(rows);
    }
    public int getSelectedId(String page){
        ModulePanel p=panels.get(page);return p==null?-1:p.getSelectedId();
    }
    public Object[] getSelectedRow(String page){
        ModulePanel p=panels.get(page);return p==null?null:p.getSelectedRow();
    }
}
