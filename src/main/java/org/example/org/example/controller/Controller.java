package org.example.controller;

import org.example.dao.*;
import org.example.gui.Dashboard;
import org.example.model.*;
import org.example.service.Service;
import org.example.service.RoomCollectionManager;
import org.example.service.PaymentStrategyFactory;
import org.example.service.PaymentProcessor;

import javax.swing.*;
import java.sql.*;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.util.*;

public class Controller {
    private final Dashboard view;
    private final RoomDAO roomDAO=new RoomDAO();
    private final GuestDAO guestDAO=new GuestDAO();
    private final BookingDAO bookingDAO=new BookingDAO();
    private final ServiceDAO serviceDAO=new ServiceDAO();
    private final EmployeeDAO employeeDAO=new EmployeeDAO();
    private final PaymentDAO paymentDAO=new PaymentDAO();

    public Controller(Dashboard view){this.view=view;}


    public void load(String page) {
        Thread worker = new Thread(() -> {
            try {
                List<Object[]> rows = loadRows(page);
                SwingUtilities.invokeLater(() -> view.setRows(page, rows));
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> error(e));
            }
        }, "hotel-" + page.toLowerCase() + "-loader");
        worker.setDaemon(true);
        worker.start();
    }

    private List<Object[]> loadRows(String page) throws SQLException {
        switch (page) {
            case "Rooms" -> {
                RoomCollectionManager collection = new RoomCollectionManager();
                collection.replaceAll(roomDAO.getAllRooms());
                List<Object[]> rows = new ArrayList<>();
                for (Room r : collection.getAll()) {
                    rows.add(new Object[]{r.getRoomId(), r.getRoomNumber(), r.getTypeName(),
                            r.getStatusName(), r.getPricePerNight()});
                }
                return rows;
            }
            case "Clients" -> {
                List<Object[]> rows = new ArrayList<>();
                for (Guest g : guestDAO.getAllGuests())
                    rows.add(new Object[]{g.getGuestId(), g.getFullName(), g.getPhone(), g.getEmail()});
                return rows;
            }
            case "Bookings" -> {
                List<Object[]> rows = new ArrayList<>();
                for (Booking b : bookingDAO.getAllBookings())
                    rows.add(new Object[]{b.getBookingId(), b.getGuestName(), b.getRoomNumber(),
                            b.getCheckIn(), b.getCheckOut(), b.getTotalPrice()});
                return rows;
            }
            case "Services" -> {
                List<Object[]> rows = new ArrayList<>();
                for (Service service : serviceDAO.getAllServices())
                    rows.add(new Object[]{service.getServiceId(), service.getServiceName(), service.getPrice()});
                return rows;
            }
            case "Employees" -> { return employeeDAO.getAll(); }
            case "Payments" -> { return paymentDAO.getAll(); }
            case "Dashboard" -> { return dashboardSummary(); }
            default -> { return new ArrayList<>(); }
        }
    }

    private List<Object[]> dashboardSummary() throws SQLException {
        List<Object[]> rows = new ArrayList<>();
        String sql = "SELECT section_name, total_count FROM v_hotel_statistics ORDER BY sort_order";
        try (Connection connection = org.example.database.DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                rows.add(new Object[]{result.getString("section_name"), result.getInt("total_count")});
            }
        }
        return rows;
    }

    public void add(String page){
        try {
            switch(page){
                case "Rooms" -> {
                    JTextField number=f("Room number"), type=f("Room type ID"), status=f("Status ID");
                    if(form("Add room",new String[]{"Room number","Room type ID","Status ID"},new JTextField[]{number,type,status}))
                        roomDAO.addRoom(Integer.parseInt(number.getText()),Integer.parseInt(type.getText()),Integer.parseInt(status.getText()));
                }
                case "Clients" -> {
                    JTextField name=f("Full name"),phone=f("Phone"),email=f("Email");
                    if(form("Add client",new String[]{"Full name","Phone","Email"},new JTextField[]{name,phone,email}))
                        guestDAO.addGuest(name.getText().trim(),phone.getText().trim(),email.getText().trim());
                }
                case "Bookings" -> {
                    JTextField guest=f("Guest ID"),room=f("Room ID"),in=f("Check-in YYYY-MM-DD"),out=f("Check-out YYYY-MM-DD"),price=f("Total price");
                    if(form("Add booking",new String[]{"Guest ID","Room ID","Check-in YYYY-MM-DD","Check-out YYYY-MM-DD","Total price"},new JTextField[]{guest,room,in,out,price}))
                        bookingDAO.addBooking(Integer.parseInt(guest.getText()),Integer.parseInt(room.getText()),LocalDate.parse(in.getText().trim()),LocalDate.parse(out.getText().trim()),Double.parseDouble(price.getText()));
                }
                case "Services" -> {
                    JTextField name=f("Service name"),price=f("Price");
                    if(form("Add service",new String[]{"Service name","Price"},new JTextField[]{name,price}))
                        serviceDAO.addService(name.getText().trim(),Double.parseDouble(price.getText()));
                }
                case "Employees" -> {
                    JTextField name=f("Full name"),position=f("Position"),phone=f("Phone"),salary=f("Salary");
                    if(form("Add employee",new String[]{"Full name","Position","Phone","Salary"},new JTextField[]{name,position,phone,salary}))
                        employeeDAO.add(name.getText().trim(),position.getText().trim(),phone.getText().trim(),Double.parseDouble(salary.getText()));
                }
                case "Payments" -> {
                    JTextField booking=f("Booking ID (optional)"),amount=f("Amount"),method=f("Payment method"),date=f("Date YYYY-MM-DD");
                    if(form("Add payment",new String[]{"Booking ID (optional)","Amount","Payment method","Date YYYY-MM-DD"},new JTextField[]{booking,amount,method,date}))
                        paymentDAO.add(booking.getText().isBlank()?null:Integer.valueOf(booking.getText().trim()),
                                Double.parseDouble(amount.getText()),
                                new PaymentProcessor(PaymentStrategyFactory.create(method.getText())).getPaymentMethod(),
                                java.sql.Date.valueOf(LocalDate.parse(date.getText().trim())));
                }
            }
            load(page);
        }catch(Exception e){error(e);}
    }

    public void edit(String page){
        int id=view.getSelectedId(page);Object[] row=view.getSelectedRow(page);
        if(id<0||row==null){JOptionPane.showMessageDialog(view,"Алдымен кестеден жазбаны таңдаңыз.");return;}
        try{
            switch(page){
                case "Rooms" -> {
                    Map<Integer,String> statuses=roomDAO.getAllStatuses();List<Integer> ids=new ArrayList<>();
                    JComboBox<String> cb=new JComboBox<>();for(var entry:statuses.entrySet()){ids.add(entry.getKey());cb.addItem(entry.getValue());}
                    cb.setSelectedItem(row[3]);
                    if(JOptionPane.showConfirmDialog(view,cb,"Change room status",JOptionPane.OK_CANCEL_OPTION)==JOptionPane.OK_OPTION)
                        roomDAO.updateRoomStatus(id,ids.get(cb.getSelectedIndex()));
                }
                case "Clients" -> {String phone=JOptionPane.showInputDialog(view,"New phone:",row[2]);if(phone!=null)guestDAO.updateGuestPhone(id,phone.trim());}
                case "Bookings" -> {String value=JOptionPane.showInputDialog(view,"New total price:",row[5]);if(value!=null)bookingDAO.updateBookingPrice(id,Double.parseDouble(value));}
                case "Services" -> {String value=JOptionPane.showInputDialog(view,"New price:",row[2]);if(value!=null)serviceDAO.updateServicePrice(id,Double.parseDouble(value));}
                case "Employees" -> {
                    JTextField name=new JTextField(row[1].toString()),pos=new JTextField(row[2].toString()),phone=new JTextField(String.valueOf(row[3])),salary=new JTextField(row[4].toString());
                    if(form("Edit employee",new String[]{"Full name","Position","Phone","Salary"},new JTextField[]{name,pos,phone,salary}))
                        employeeDAO.update(id,name.getText().trim(),pos.getText().trim(),phone.getText().trim(),Double.parseDouble(salary.getText()));
                }
                case "Payments" -> {
                    JTextField booking=new JTextField(row[1]==null?"":row[1].toString()),amount=new JTextField(row[4].toString()),method=new JTextField(row[5].toString()),date=new JTextField(row[6].toString());
                    if(form("Edit payment",new String[]{"Booking ID (optional)","Amount","Payment method","Date YYYY-MM-DD"},new JTextField[]{booking,amount,method,date}))
                        paymentDAO.update(id,booking.getText().isBlank()?null:Integer.valueOf(booking.getText().trim()),
                                Double.parseDouble(amount.getText()),
                                new PaymentProcessor(PaymentStrategyFactory.create(method.getText())).getPaymentMethod(),
                                java.sql.Date.valueOf(LocalDate.parse(date.getText().trim())));
                }
            }
            load(page);
        }catch(Exception e){error(e);}
    }

    public void delete(String page){
        int id=view.getSelectedId(page);
        if(id<0){JOptionPane.showMessageDialog(view,"Алдымен кестеден жазбаны таңдаңыз.");return;}
        if(JOptionPane.showConfirmDialog(view,"Таңдалған жазбаны жоясыз ба?","Растау",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;
        try{
            switch(page){
                case "Rooms" -> roomDAO.deleteRoom(id);
                case "Clients" -> guestDAO.deleteGuest(id);
                case "Bookings" -> bookingDAO.deleteBooking(id);
                case "Services" -> serviceDAO.deleteService(id);
                case "Employees" -> employeeDAO.delete(id);
                case "Payments" -> paymentDAO.delete(id);
            }
            load(page);
        }catch(Exception e){error(e);}
    }

    private JTextField f(String label){return new JTextField();}
    private boolean form(String title,String[] labels,JTextField[] fields){
        JPanel panel=new JPanel(new GridLayout(labels.length,2,8,8));
        for(int i=0;i<labels.length;i++){panel.add(new JLabel(labels[i]));panel.add(fields[i]);}
        return JOptionPane.showConfirmDialog(view,panel,title,JOptionPane.OK_CANCEL_OPTION)==JOptionPane.OK_OPTION;
    }
    private void error(Exception e){JOptionPane.showMessageDialog(view,e.getMessage(),"Қате",JOptionPane.ERROR_MESSAGE);}
}
