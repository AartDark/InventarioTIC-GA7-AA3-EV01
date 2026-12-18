package co.edu.sena.inventario;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;
@RestController
@RequestMapping("/api/equipos")
public class EquipoController {
    private final EquipoRepository repository;
    public EquipoController(EquipoRepository repository) { this.repository = repository; }
    // Consulta y búsqueda por placa.
    @GetMapping public List<Equipo> listar(@RequestParam(defaultValue="") String placa) {
        return repository.findByPlacaContainingIgnoreCaseOrderByPlacaAsc(placa);
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Equipo crear(@Valid @RequestBody Equipo equipo) {
        equipo.id=null; return guardar(equipo);
    }
    @PutMapping("/{id}") public Equipo actualizar(@PathVariable Long id,@Valid @RequestBody Equipo equipo) {
        verificar(id); equipo.id=id; return guardar(equipo);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable Long id) {
        verificar(id); repository.deleteById(id);
    }
    private void verificar(Long id) { if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Equipo inexistente"); }
    // Evita placas duplicadas mediante restricción de base de datos.
    private Equipo guardar(Equipo equipo) {
        equipo.placa=equipo.placa.trim().toUpperCase(java.util.Locale.ROOT);
        try { return repository.saveAndFlush(equipo); }
        catch(DataIntegrityViolationException ex) { throw new ResponseStatusException(HttpStatus.CONFLICT,"Placa duplicada"); }
    }
}