import java.time.LocalDate;

public class Jogo {
    //Atributos/Propiedades/Campos
    String titulo;
    String plataforma;
    LocalDate dataLamcamento;

    @Override
    public String toString() {
        return "Jogo{" +
                "titulo='" + titulo + '\'' +
                ", plataforma='" + plataforma + '\'' +
                ", dataLamcamento=" + dataLamcamento +
                '}';
    }
}