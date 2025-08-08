package br.com.anna.hotel;


import java.util.ArrayList;

public class Hotel {
    private ArrayList<Quarto> listaDeQuartos;
    private ArrayList<Reserva> listaDeReservas;


    public Hotel() {
        this.listaDeQuartos = new ArrayList<>();
        this.listaDeReservas = new ArrayList<>();
    }

    public void adicionarQuarto(Quarto quarto) {
        listaDeQuartos.add(quarto);
    }

    public void listarQuartos() {
        for (Quarto quarto : listaDeQuartos) {
            System.out.println(quarto.getNumero() +"  " + quarto.getTipo());
        }
    }

    public void fazerReserva(Reserva reserva) {
        Quarto quarto = reserva.getQuarto();

        if (!quarto.isStatus()) {
            listaDeReservas.add(reserva);
            quarto.setStatus(true);
            System.out.println("Reserva confirmada para o quarto " + quarto.getNumero());
        } else {
            System.out.println("Erro: Quarto " + quarto.getNumero() + " já está reservado.");
        }
    }

    public void listarReservas() {
        for (Reserva reserva : listaDeReservas) {
            System.out.println(" Clientes com reserva : " + reserva.getCliente().getNome());
        }
    }

    public ArrayList<Quarto> getListaDeQuartos() {
        return listaDeQuartos;
    }

    public void setListaDeQuartos(ArrayList<Quarto> listaDeQuartos) {
        this.listaDeQuartos = listaDeQuartos;
    }

    public ArrayList<Reserva> getListaDeReservas() {
        return listaDeReservas;
    }

    public void setListaDeReservas(ArrayList<Reserva> listaDeReservas) {
        this.listaDeReservas = listaDeReservas;
    }
}
