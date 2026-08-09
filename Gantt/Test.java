import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class ProyectoTest {
    private Tarea a, b, c, d, e, f, g;
    private Proyecto p1, p2;


    @BeforeEach
    void setUp() {
        a = new Tarea("A", 3);
        b = new Tarea("B", 2);
        c = new Tarea("C", 6);
        d = new Tarea("D", 3);
        e = new Tarea("E", 4);
        f = new Tarea("F", 1);
        g = new Tarea("G", 2);


        b.addDependencia(a);
        c.addDependencia(b);
        f.addDependencia(d);
        f.addDependencia(e);
        g.addDependencia(c);
        g.addDependencia(f);


        p1 = new Proyecto(List.of(a, b, c));
        p2 = new Proyecto(List.of(d, e, f));
    }
   
    @Test
    void testES(){
        assertEquals(0, a.getES());
        assertEquals(3, b.getES());
        assertEquals(5, c.getES());
    }


    @Test
    void testEsMultiplePredescesor(){
        assertEquals(4, f.getES());
    }


    @Test
    void testLS(){
        assertEquals(1, d.getLS());
        assertEquals(0, e.getLS());
        assertEquals(4, f.getLS());
    }


    @Test
    void testRutaCritica(){
        List<Tarea> criticas = p1.getRutaCritica();
        assertEquals(List.of(a, b, c), criticas);
    }


   




    // junto p1 (a,b,c) y p2 (d,e,f) en
    // un tercer proyecto uniendo ambas ramas en G.
    //
    //   a(3) -> b(2) -> c(6) \
    //                          -> g(2)
    //   d(3) \                /
    //          -> f(1) ------/
    //   e(4) /
    //
    // ES(g) = max(ES(c)+dur(c), ES(f)+dur(f)) = max(5+6, 4+1) = max(11,5) = 11
    // Duración total del proyecto = 11+2 = 13
    // Ruta crítica: a -> b -> c -> g (holgura 0); la rama d/e/f tiene holgura
    @Test
    void testTopologiaComplejaConJoin(){
        Proyecto p3 = new Proyecto(List.of(a, b, c, d, e, f, g));
 
        assertEquals(11, g.getES());
        assertEquals(11, g.getLS()); // g es la última tarea, ES = LS
        assertEquals(List.of(a, b, c, g), p3.getRutaCritica());
 
        // la rama d-e-f no es crítica: tiene holgura
        assertTrue(f.getLS() > f.getES());
    }




    // usando las mismas tareas a, b, c,
    // les agrego una dependencia que cierra el ciclo y verifico
    // que el Proyecto no se puede construir.
    @Test
    void testDependenciaCiclica(){
        a.addDependencia(c); // ahora: a -> b -> c -> a (ciclo)
 
        assertThrows(DependenciaCiclicaException.class, () -> {
            new Proyecto(List.of(a, b, c));
        });
    }




    // Cargar proyecto desde CSV
    @Test  
    void testCSVToGantt(){
      String csv = "taskid,task_name,task_duration,task_ancestor\n1,A,3,\n2,B,2,1\n3,C,6,2";
      Proyecto p = Proyecto.cargarCSV(csv);
      assertEquals(List.of(a, b, c), p.getTareas());
      assertEquals(List.of(a, b, c), p.getRutaCritica());
      assertEquals(0, a.getES());
      assertEquals(3, b.getES());
      assertEquals(5, c.getES());
      assertEquals(0, a.getLS());
      assertEquals(3, b.getLS());
      assertEquals(5, c.getLS());
   }  


    // en el CSV, la tarea C (ancestro de B)
    // aparece DESPUÉS de B. El parser debe crear un proxy para el
    // ancestro "3" al leer la fila de B, y resolverlo a la tarea
    // real una vez que procesa la fila de C.
    @Test
    void testCSVConProxyDePredecesora(){
        String csv = "taskid,task_name,task_duration,task_ancestor\n1,A,3,\n2,B,2,3\n3,C,6,1";
        Proyecto p = Proyecto.cargarCSV(csv);
 
        Tarea tareaB = p.getTareas().stream()
                .filter(t -> t.getNombre().equals("B"))
                .findFirst()
                .orElseThrow();
 
        assertEquals(1, tareaB.getDependencias().size());
        assertEquals("C", tareaB.getDependencias().get(0).getNombre());
    }
}