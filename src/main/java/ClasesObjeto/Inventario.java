package ClasesObjeto;

import java.util.List;

public class Inventario {
    
    private int idInsumo;
    private String nombreInsumo;
    private String marcaInsumo;
    private int stockInsumo;
    private List<Lote> lotes;
    private int precioInsumo;

    public int getIdInsumo() {
        return idInsumo;
    }

    public void setIdInsumo(int idInsumo) {
        this.idInsumo = idInsumo;
    }

    public String getNombreInsumo() {
        return nombreInsumo;
    }

    public void setNombreInsumo(String nombreInsumo) {
        this.nombreInsumo = nombreInsumo;
    }

    public String getMarcaInsumo() {
        return marcaInsumo;
    }

    public void setMarcaInsumo(String marcaInsumo) {
        this.marcaInsumo = marcaInsumo;
    }

    public int getStockInsumo() {
        return stockInsumo;
    }

    public void setStockInsumo(int stockInsumo) {
        this.stockInsumo = stockInsumo;
    }

    public int getPrecioInsumo() {
        return precioInsumo;
    }

    public void setPrecioInsumo(int precioInsumo) {
        this.precioInsumo = precioInsumo;
    }

    public List<Lote> getLotes() {
        return lotes;
    }

    public void setLotes(List<Lote> lotes) {
        this.lotes = lotes;
    }
    
}
