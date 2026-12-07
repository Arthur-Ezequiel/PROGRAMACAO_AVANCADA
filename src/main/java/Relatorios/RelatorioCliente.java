/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Relatorios;

import DAO.ClienteDAO;
import Model.ModelCliente;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.JasperExportManager;

/**
 *
 * @author Artur
 */
public class RelatorioCliente {

    public void gerarRelatorio() {

        try {
            ClienteDAO dao = new ClienteDAO();

            List<ModelCliente> clientes = dao.listarTodos();

            if (clientes.isEmpty()) {
                System.out.println("Não existem clientes cadastrados.");
                return;
            }

            InputStream arquivo = getClass().getResourceAsStream(
                    "/relatorios/RelatorioClientes.jrxml"
            );

            if (arquivo == null) {
                throw new RuntimeException(
                        "Arquivo RelatorioClientes.jrxml não encontrado."
                );
            }

            var relatorio = JasperCompileManager.compileReport(arquivo);

            JRBeanCollectionDataSource fonteDados
                    = new JRBeanCollectionDataSource(clientes);

            Map<String, Object> parametros = new HashMap<>();

            JasperPrint impressao = JasperFillManager.fillReport(
                    relatorio,
                    parametros,
                    fonteDados
            );

            JasperExportManager.exportReportToPdfFile(
                    impressao,
                    "RelatorioClientes.pdf"
            );

            System.out.println("Relatório gerado com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro ao gerar relatório.");
            e.printStackTrace();
        }
    }

}
