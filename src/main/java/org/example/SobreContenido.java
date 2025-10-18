package org.example;

public class SobreContenido {
    String ciclo;
    int idSobre;
    boolean estaCompleto;
    int idAlumno;


    public SobreContenido(String ciclo, boolean estaCompleto, int idSobre, int idAlumno) {
        this.ciclo = ciclo;
        this.estaCompleto = estaCompleto;
        this.idSobre = idSobre;
        this.idAlumno = idAlumno;
    }

    public String getCiclo() {
        return ciclo;
    }

    public void setCiclo(String ciclo) {
        this.ciclo = ciclo;
    }

    public int getIdSobre() {
        return idSobre;
    }

    public void setIdSobre(int idSobre) {
        this.idSobre = idSobre;
    }

    public boolean isEstaCompleto() {
        return estaCompleto;
    }

    public void setEstaCompleto(boolean estaCompleto) {
        this.estaCompleto = estaCompleto;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
    }


    @Override
    public String toString() {
        return "SobreContenido{" +
                "ciclo='" + ciclo + '\'' +
                ", idSobre=" + idSobre +
                ", estaCompleto=" + estaCompleto +
                ", idAlumno=" + idAlumno +
                '}';
    }
}
