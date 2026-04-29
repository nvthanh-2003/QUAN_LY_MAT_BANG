package org.example.quan_ly_mat_bang.Controller;

import org.example.quan_ly_mat_bang.DAO.MatBangDAO;
import org.example.quan_ly_mat_bang.Model.MatBang;
import org.example.quan_ly_mat_bang.Service.MatBangService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/matbang")
public class MatBangServlet extends HttpServlet {
    private MatBangService service = new MatBangService();
    private MatBangDAO dao = new MatBangDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "list":
                List<MatBang> listMatBang = dao.getAll();
                request.setAttribute("list", listMatBang);
                request.getRequestDispatcher("list.jsp").forward(request, response);
                break;
            case "search":
                String loai = request.getParameter("loaiMatBang");
                String tang = request.getParameter("tang");
                String gia = request.getParameter("gia");
                List<MatBang> resultList = dao.search(loai, tang, gia);
                request.setAttribute("list", resultList);
                request.getRequestDispatcher("list.jsp").forward(request, response);
                break;
            case "add_form":
                request.getRequestDispatcher("add.jsp").forward(request, response);
                break;
            case "delete":
                try {
                    dao.delete(request.getParameter("id"));
                } catch (Exception e) { e.printStackTrace(); }
                response.sendRedirect("matbang?action=list");
                break;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        if ("add".equals(action)) {
            try {
                String maMB = request.getParameter("maMatBang");
                double dienTich = Double.parseDouble(request.getParameter("dienTich"));
                String trangThai = request.getParameter("trangThai");
                int tang = Integer.parseInt(request.getParameter("tang"));
                String loaiMB = request.getParameter("loaiMatBang");
                double giaChoThue = Double.parseDouble(request.getParameter("giaChoThue"));

                LocalDate ngayBatDau = LocalDate.parse(request.getParameter("ngayBatDau"));
                LocalDate ngayKetThuc = LocalDate.parse(request.getParameter("ngayKetThuc"));
                String moTa = request.getParameter("moTaChiTiet");

                MatBang newMB = new MatBang(maMB, dienTich, trangThai, tang, loaiMB, giaChoThue, ngayBatDau, ngayKetThuc, moTa);

                String result = service.save(newMB);

                if ("success".equals(result)) {
                    response.sendRedirect("matbang?action=list");
                } else {
                    request.setAttribute("error", result);
                    request.setAttribute("oldData", newMB);
                    request.getRequestDispatcher("add.jsp").forward(request, response);
                }
            } catch (Exception e) {
                request.setAttribute("error", "Dữ liệu nhập vào không hợp lệ!");
                request.getRequestDispatcher("add.jsp").forward(request, response);
            }
        }
    }
}