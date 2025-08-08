import br.com.anna.hotel.*;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Cliente cliente1 = new Cliente();
        cliente1.setNome("Maria");
        cliente1.setCpf("111.111.111-11");
        cliente1.setTelefone("11 11111-1111");

        Cliente cliente2 = new Cliente();
        cliente2.setNome("Jose");
        cliente2.setCpf("222.222.222-22");
        cliente2.setTelefone("22 22222-2222");

        QuartoSimples quartoSimples1 = new QuartoSimples();
        quartoSimples1.setTipo("Simples");
        quartoSimples1.setPreco(200.00f);
        quartoSimples1.setNumero(1);
        quartoSimples1.setDescricao("Apenas uma cama de solteiro");
        quartoSimples1.setStatus(false);

        QuartoSuite quartoSuite2 = new QuartoSuite();
        quartoSuite2.setTipo("Suíte");
        quartoSuite2.setPreco(300.00f);
        quartoSuite2.setNumero(2);
        quartoSuite2.setDescricao("Cama de casal com ar-concionado e vista para o mar");
        quartoSuite2.setStatus(false);

        QuartoLuxo quartoLuxo3 = new QuartoLuxo();
        quartoLuxo3.setTipo("Luxo");
        quartoLuxo3.setPreco(500.00f);
        quartoLuxo3.setNumero(3);
        quartoLuxo3.setDescricao("Contém hidromassagem, comida e bebida all inclusive ");
        quartoLuxo3.setStatus(false);

        Hotel hotelLux = new Hotel();
        hotelLux.adicionarQuarto(quartoSimples1);
        hotelLux.adicionarQuarto(quartoSuite2);
        hotelLux.adicionarQuarto(quartoLuxo3);


        Reserva reserva1 = new Reserva();
        reserva1.setCliente(cliente1);
        reserva1.setQuarto(quartoSimples1);
        reserva1.setDataCheckIn(LocalDate.now());
        reserva1.setDataCheckOut(LocalDate.now().plusDays(1));

        Reserva reserva2= new Reserva();
        reserva2.setCliente(cliente2);
        reserva2.setQuarto(quartoLuxo3);
        reserva2.setDataCheckIn(LocalDate.now());
        reserva2.setDataCheckOut(LocalDate.now().plusDays(1));

        System.out.println("Opções de quartos:");
        hotelLux.listarQuartos();

        System.out.println("     ");

        hotelLux.fazerReserva(reserva1);
        System.out.println(reserva1.getQuarto());
        System.out.println("Cliente: " + cliente1.getNome() + " CPF: " + cliente1.getCpf() + " Telefone: "+ cliente1.getTelefone());

        System.out.println("-------------------------------------");

        hotelLux.fazerReserva(reserva2);
        System.out.println(reserva2.getQuarto());
        System.out.println("Cliente: " + cliente2.getNome()+ " CPF: " + cliente2.getCpf() + " Telefone: "+ cliente2.getTelefone());

        System.out.println("     ");

        hotelLux.listarReservas();


    }
}