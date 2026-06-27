import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class GanttTest {
    private Tarea a = new Tarea("A", 3);
    private Tarea b = new Tarea("B", 2);
    private Tarea c = new Tarea("C", 6);
    private Tarea d = new Tarea("D", 3);
    private Tarea e = new Tarea("E", 4);
    private Tarea f = new Tarea("F", 1);
    
    b.addDependencia(a);
    c.addDependencia(b);

    f.addDependencia(d);
    f.addDependencia(e);
    
    private Proyecto p1 = new Proyecto(List.of(a, b, c)); 
    private Proyecto p2 = new Proyecto(List.of(d, e, f)); 
   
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
        assertEquals(List.of(e,f), rutaCritica);
    }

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
}