package co.edu.sena.inventario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface EquipoRepository extends JpaRepository<Equipo,Long> {
    List<Equipo> findByPlacaContainingIgnoreCaseOrderByPlacaAsc(String placa);
}