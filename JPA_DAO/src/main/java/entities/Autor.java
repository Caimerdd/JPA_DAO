package entities;
import jakarta.*;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


import java.time.LocalDate;


@Entity
@Table(name = "autores")
@Getter
@Setter
@NamedQueries({
        @NamedQuery(name = "autores.All", query = "select a from Autor a")

})

public class Autor
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name= "nombre autor", length = 60, nullable = false)
    private String nombre;
    @Column(name = "nacionalidad", length = 60, nullable = false)
    private String nacionalidad;

    private LocalDate fecha;
}
