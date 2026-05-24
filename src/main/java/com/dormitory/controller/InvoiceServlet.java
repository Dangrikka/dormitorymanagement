package com.dormitory.controller;

import com.dormitory.dao.InvoiceDAO;
import com.dormitory.dao.RoomDAO;
import com.dormitory.dao.StudentDAO;
import com.dormitory.model.Invoice;
import com.dormitory.model.Room;
import com.dormitory.model.Student;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

/**
 * Servlet xử lý CRUD hóa đơn và thanh toán
 */
public class InvoiceServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private InvoiceDAO invoiceDAO;
    private StudentDAO studentDAO;
    private RoomDAO roomDAO;

    @Override
    public void init() throws ServletException {
        invoiceDAO = new InvoiceDAO();
        studentDAO = new StudentDAO();
        roomDAO = new RoomDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add":
                showAddForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteInvoice(request, response);
                break;
            case "pay":
                markAsPaid(request, response);
                break;
            default:
                listInvoices(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add":
                addInvoice(request, response);
                break;
            case "edit":
                updateInvoice(request, response);
                break;
            default:
                listInvoices(request, response);
                break;
        }
    }

    /**
     * Danh sách hóa đơn
     */
    private void listInvoices(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Invoice> invoices = invoiceDAO.getAll();
        request.setAttribute("invoices", invoices);
        request.getRequestDispatcher("/views/invoice/list.jsp").forward(request, response);
    }

    /**
     * Form thêm hóa đơn
     */
    private void showAddForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Student> students = studentDAO.getAll();
        List<Room> rooms = roomDAO.getAll();

        request.setAttribute("students", students);
        request.setAttribute("rooms", rooms);
        request.setAttribute("formAction", "add");
        request.getRequestDispatcher("/views/invoice/form.jsp").forward(request, response);
    }

    /**
     * Form sửa hóa đơn
     */
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Invoice invoice = invoiceDAO.getById(id);

        if (invoice == null) {
            request.getSession().setAttribute("error", "Không tìm thấy hóa đơn!");
            response.sendRedirect(request.getContextPath() + "/invoices");
            return;
        }

        List<Student> students = studentDAO.getAll();
        List<Room> rooms = roomDAO.getAll();

        request.setAttribute("invoice", invoice);
        request.setAttribute("students", students);
        request.setAttribute("rooms", rooms);
        request.setAttribute("formAction", "edit");
        request.getRequestDispatcher("/views/invoice/form.jsp").forward(request, response);
    }

    /**
     * Thêm hóa đơn mới
     */
    private void addInvoice(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Invoice invoice = new Invoice();
        invoice.setStudentId(request.getParameter("studentId"));
        invoice.setRoomId(request.getParameter("roomId"));
        invoice.setRoomFee(new BigDecimal(request.getParameter("roomFee")));
        invoice.setElectricFee(new BigDecimal(request.getParameter("electricFee")));
        invoice.setWaterFee(new BigDecimal(request.getParameter("waterFee")));
        invoice.setPaymentStatus(request.getParameter("paymentStatus"));
        invoice.setInvoiceDate(Date.valueOf(request.getParameter("invoiceDate")));
        invoice.setDueDate(Date.valueOf(request.getParameter("dueDate")));

        boolean success = invoiceDAO.insert(invoice);

        if (success) {
            request.getSession().setAttribute("message", "Thêm hóa đơn thành công!");
        } else {
            request.getSession().setAttribute("error", "Thêm hóa đơn thất bại!");
        }

        response.sendRedirect(request.getContextPath() + "/invoices");
    }

    /**
     * Cập nhật hóa đơn
     */
    private void updateInvoice(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Invoice invoice = new Invoice();
        invoice.setId(Integer.parseInt(request.getParameter("invoiceId")));
        invoice.setStudentId(request.getParameter("studentId"));
        invoice.setRoomId(request.getParameter("roomId"));
        invoice.setRoomFee(new BigDecimal(request.getParameter("roomFee")));
        invoice.setElectricFee(new BigDecimal(request.getParameter("electricFee")));
        invoice.setWaterFee(new BigDecimal(request.getParameter("waterFee")));
        invoice.setPaymentStatus(request.getParameter("paymentStatus"));
        invoice.setInvoiceDate(Date.valueOf(request.getParameter("invoiceDate")));
        invoice.setDueDate(Date.valueOf(request.getParameter("dueDate")));

        boolean success = invoiceDAO.update(invoice);

        if (success) {
            request.getSession().setAttribute("message", "Cập nhật hóa đơn thành công!");
        } else {
            request.getSession().setAttribute("error", "Cập nhật hóa đơn thất bại!");
        }

        response.sendRedirect(request.getContextPath() + "/invoices");
    }

    /**
     * Xóa hóa đơn
     */
    private void deleteInvoice(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));

        boolean success = invoiceDAO.delete(id);

        if (success) {
            request.getSession().setAttribute("message", "Xóa hóa đơn thành công!");
        } else {
            request.getSession().setAttribute("error", "Xóa hóa đơn thất bại!");
        }

        response.sendRedirect(request.getContextPath() + "/invoices");
    }

    /**
     * Thanh toán hóa đơn
     */
    private void markAsPaid(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));

        boolean success = invoiceDAO.markAsPaid(id);

        if (success) {
            request.getSession().setAttribute("message", "Thanh toán thành công!");
        } else {
            request.getSession().setAttribute("error", "Thanh toán thất bại!");
        }

        response.sendRedirect(request.getContextPath() + "/invoices");
    }
}
