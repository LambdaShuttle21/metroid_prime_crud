package com.example.gamecharacters.model;


public class EntidadGalactica {
    private int id;
    private String nombre;
    private String especie;       // Humano, Chozo, Metroid, etc.
    private String rol;           // Cazarrecompensas, enemigo, aliado
    private int nivelPeligro;     // Nivel de amenaza (1–10)
    private int energiaVital;     // Vida o energía

    public EntidadGalactica(String nombre, String especie, String rol, int nivelPeligro, int energiaVital) {
        this.nombre = nombre;
        this.especie = especie;
        this.rol = rol;
        this.nivelPeligro = nivelPeligro;
        this.energiaVital = energiaVital;
    }

    public EntidadGalactica(int id, String nombre, String especie, String rol, int nivelPeligro, int energiaVital) {
        this(nombre, especie, rol, nivelPeligro, energiaVital);
        this.id = id;
    }

    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public String getRol() { return rol; }
    public int getNivelPeligro() { return nivelPeligro; }
    public int getEnergiaVital() { return energiaVital; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEspecie(String especie) { this.especie = especie; }
    public void setRol(String rol) { this.rol = rol; }
    public void setNivelPeligro(int nivelPeligro) { this.nivelPeligro = nivelPeligro; }
    public void setEnergiaVital(int energiaVital) { this.energiaVital = energiaVital; }

    @Override
    public String toString() {
        return String.format("👾 %s [%s] - Rol: %s | Peligro: %d | Energía: %d",
                nombre, especie, rol, nivelPeligro, energiaVital);
    }
}
