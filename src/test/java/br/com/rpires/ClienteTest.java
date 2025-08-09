package br.com.rpires;

import br.com.rpires.dao.ClienteDaoMock;
import br.com.rpires.dao.IClienteDAO;
import br.com.rpires.domain.Cliente;
import br.com.rpires.exceptions.TipoChaveNaoEncontradaException;
import br.com.rpires.services.ClienteService;
import br.com.rpires.services.IClienteService;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class ClienteTest {

    private IClienteService clienteService;

    private Cliente cliente;

    public ClienteTest() {
        IClienteDAO dao = new ClienteDaoMock();
        clienteService = new ClienteService(dao);
    }

    @Before
    public void init () throws TipoChaveNaoEncontradaException {
        cliente  = new Cliente();
        cliente.setCpf(1234567890L);
        cliente.setNome("Rodrigo");
        cliente.setCidade("São Paulo");
        cliente.setEnd("End");
        cliente.setEstado("SP");
        cliente.setNumero(10);
        cliente.setTel(11999999999L);

        clienteService.salvar(cliente);
    }

    @Test
    public void pesquisarClinte() {

        Cliente clienteConsultado = clienteService.buscarPorCPF(cliente.getCpf());

        Assert.assertNotNull(clienteConsultado);
    }
}
