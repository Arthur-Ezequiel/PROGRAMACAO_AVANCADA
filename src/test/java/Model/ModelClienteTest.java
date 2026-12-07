/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Artur
 */
public class ModelClienteTest {

    @Test
    void construtorDevePreencherTodosOsAtributos() {

        ModelCliente cliente = new ModelCliente(
                10,
                "Ana",
                "99999-0000",
                "Prefere contato por telefone"
        );
        
        assertEquals(10, cliente.getCodCliente());
        assertEquals("Ana", cliente.getNome());
        assertEquals("99999-0000", cliente.getContato());
        assertEquals("Prefere contato por telefone", cliente.getObservacao());
    }

    @Test
    void settersDevemAlterarOsAtributos() {

        ModelCliente cliente = new ModelCliente();

        cliente.setCodCliente(20);
        cliente.setNome("Carlos");
        cliente.setContato("98888-0000");
        cliente.setObservacao("Cliente frequente");

        assertEquals(20, cliente.getCodCliente());
        assertEquals("Carlos", cliente.getNome());
        assertEquals("98888-0000", cliente.getContato());
        assertEquals("Cliente frequente", cliente.getObservacao());
    }

    @Test
    void toStringDeveRetornarOsDadosDoCliente() {

        ModelCliente cliente = new ModelCliente(
                5,
                "Mariana",
                "97777-0000",
                "Sem observações"
        );

        String resultado = cliente.toString();

        assertEquals(
                "Código: 5 | Nome: Mariana | Contato: 97777-0000 | Observação: Sem observações",
                resultado
        );

    }
}
