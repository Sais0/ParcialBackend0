package com.mycompany.parcialbackend0.modelo;

// Se crea la clase para representar los datos de una reserva
public class Reserva {
    private int id;
    private String nombre;
    private String fecha;
    private String espacio;
    private int duracion;

    // Constructor para llenar los datos
    public Reserva(int id, String nombre, String fecha, String espacio, int duracion) {
        this.id = id;
        this.nombre = nombre;
        this.fecha = fecha;
        this.espacio = espacio;
        this.duracion = duracion;
    }

    // Metodos para obtener los datos
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getFecha() { return fecha; }
    public String getEspacio() { return espacio; }
    public int getDuracion() { return duracion; }
}