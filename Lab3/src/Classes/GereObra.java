package Classes;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Gereobra {
    private List<Obra> obras;
    
    public Gereobra() {
        this.obras = new ArrayList<>();
    }
  
    public void registarObra(Obra obra) {
        obras.add(obra);
        System.out.println("Obra registada com sucesso: " + obra.getTitulo());
    }
    
 
    public void imprimirTodas() {
        if (obras.isEmpty()) {
            System.out.println("Não existem obras registadas.");
            return;
        }
        
        System.out.println("=== TODAS AS OBRAS ===");
        for (int i = 0; i < obras.size(); i++) {
            System.out.println((i + 1) + ". " + obras.get(i));
        }
    }
    
   
    public List<Obra> pesquisarPorTitulo(String titulo) {
        List<Obra> resultados = new ArrayList<>();
        for (Obra obra : obras) {
            if (obra.getTitulo().equalsIgnoreCase(titulo)) {
                resultados.add(obra);
            }
        }
        return resultados;
    }
    
 
    public List<PinturaOleo> listarOleosPorTela(String tipoTela) {
        List<PinturaOleo> resultados = new ArrayList<>();
        for (Obra obra : obras) {
            if (obra instanceof PinturaOleo) {
                PinturaOleo oleo = (PinturaOleo) obra;
                if (oleo.getTipotela().equalsIgnoreCase(tipoTela)) {
                    resultados.add(oleo);
                }
            }
        }
        return resultados;
    }
    
   
    public void ImprimirAgrupadasPorTipo() {
        if (obras.isEmpty()) {
            System.out.println("Não existem obras registadas.");
            return;
        }
        
        // Separar obras por tipo
        List<Obra> obrasGerais = new ArrayList<>();
        List<Pintura> pinturas = new ArrayList<>();
        List<Escultura> esculturas = new ArrayList<>();
        List<PinturaOleo> oleos = new ArrayList<>();
        
        for (Obra obra : obras) {
            if (obra instanceof PinturaOleo) {
                oleos.add((PinturaOleo) obra);
            } else if (obra instanceof Pintura) {
                pinturas.add((Pintura) obra);
            } else if (obra instanceof Escultura) {
                esculturas.add((Escultura) obra);
            } else {
                obrasGerais.add(obra);
            }
        }
        
        // Imprimir por categorias
        System.out.println("=== OBRAS AGRUPADAS POR TIPO ===");
        
        if (!obrasGerais.isEmpty()) {
            System.out.println("\n--- Obras Gerais ---");
            obrasGerais.forEach(System.out::println);
        }
        
        if (!pinturas.isEmpty()) {
            System.out.println("\n--- Pinturas ---");
            pinturas.forEach(System.out::println);
        }
        
        if (!esculturas.isEmpty()) {
            System.out.println("\n--- Esculturas ---");
            esculturas.forEach(System.out::println);
        }
        
        if (!oleos.isEmpty()) {
            System.out.println("\n--- Pinturas a Óleo ---");
            oleos.forEach(System.out::println);
        }
    }
    
}
