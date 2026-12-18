package co.edu.sena.inventario;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
// Entidad persistente del inventario institucional.
@Entity
public class Equipo {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
    @NotBlank @Size(max=50) @Column(unique=true,nullable=false) public String placa;
    @NotBlank @Size(max=100) public String nombre;
    @NotBlank @Size(max=100) public String dependencia;
    @NotBlank @Pattern(regexp="Operativo|En mantenimiento|Fuera de servicio") public String estado;
}