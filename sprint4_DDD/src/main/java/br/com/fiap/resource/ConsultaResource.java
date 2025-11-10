package br.com.fiap.resource;

import br.com.fiap.model.ConsultaModel;
import br.com.fiap.service.ConsultaService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet(name = "ConsultaResource", urlPatterns = {"/consultas"})
public class ConsultaResource extends HttpServlet {
    private ConsultaService service = new ConsultaService();
    private DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd"); // format for params

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        response.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = response.getWriter();
        if (idParam == null) {
            List<ConsultaModel> list = service.listar();
            for (ConsultaModel c : list) out.println(c.toString());
        } else {
            try {
                Long id = Long.parseLong(idParam);
                ConsultaModel c = service.buscarPorId(id);
                out.println(c.toString());
            } catch (Exception e) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                out.println("nao encontrado");
            }
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nome = request.getParameter("nome"); 
        String cpf = request.getParameter("cpf"); 
        String telefone = request.getParameter("telefone"); 
        String data = request.getParameter("data"); 
        String hora = request.getParameter("hora"); 
        String especialidade = request.getParameter("especialidade"); 
        ConsultaModel c = new ConsultaModel();
        c.setNome(nome);
        c.setCpf(cpf);
        c.setTelefone(telefone);
        if (data != null) c.setData(LocalDate.parse(data, df));
        if (hora != null) c.setHora(LocalTime.parse(hora));
        c.setEspecialidade(especialidade);
        try {
            ConsultaModel created = service.criar(c);
            response.setStatus(HttpServletResponse.SC_CREATED);
            response.setContentType("text/plain;charset=UTF-8");
            response.getWriter().println(created.toString());
        } catch (IllegalArgumentException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println(e.getMessage());
        } catch (IllegalStateException e) {
            response.setStatus(HttpServletResponse.SC_CONFLICT);
            response.getWriter().println(e.getMessage());
        }
    }

    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id"); 
        if (idParam == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("id obrigatorio");
            return;
        }
        try {
            Long id = Long.parseLong(idParam);
            String nome = request.getParameter("nome"); 
            String cpf = request.getParameter("cpf"); 
            String telefone = request.getParameter("telefone"); 
            String data = request.getParameter("data"); 
            String hora = request.getParameter("hora"); 
            String especialidade = request.getParameter("especialidade"); 
            ConsultaModel c = new ConsultaModel();
            c.setNome(nome);
            c.setCpf(cpf);
            c.setTelefone(telefone);
            if (data != null) c.setData(LocalDate.parse(data, df));
            if (hora != null) c.setHora(LocalTime.parse(hora));
            c.setEspecialidade(especialidade);
            ConsultaModel updated = service.atualizar(id, c);
            response.setContentType("text/plain;charset=UTF-8");
            response.getWriter().println(updated.toString());
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("id invalido");
        } catch (IllegalArgumentException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println(e.getMessage());
        } catch (IllegalStateException e) {
            response.setStatus(HttpServletResponse.SC_CONFLICT);
            response.getWriter().println(e.getMessage());
        } catch (RuntimeException e) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().println(e.getMessage());
        }
    }

    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id"); 
        if (idParam == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("id obrigatorio");
            return;
        }
        try {
            Long id = Long.parseLong(idParam);
            service.deletar(id);
            response.setStatus(HttpServletResponse.SC_NO_CONTENT);
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("id invalido");
        } catch (RuntimeException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().println("erro");
        }
    }
}
