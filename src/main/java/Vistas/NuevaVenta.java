/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Vistas;
import ClasesObjeto.*;
import datos.ProductoCategoriaDAO;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
/**
 *
 * @author Ander
 */
public class NuevaVenta extends javax.swing.JFrame {

    static List<VentaMesa> ventaEnMesa;
    private int idMesa;
    private List<JPanel> paneles = new ArrayList<>();
    JPanel cargaProduc = new JPanel();
    private Venta venta;
    private static JLabel selectCategoria;
    static List<ProductoCategoria> ProductoCategoria; 
    
    /**
     * Creates new form NuevaVenta
     */
    public NuevaVenta() {
        initComponents();
        this.setLocationRelativeTo(null); 
//        VerificarVentaMesa();
        desplegarCategorias();
    }
    
    //devuelve una lista las mesas y sus ventas relacionadas
    public static List<VentaMesa> getVentaEnMesa() {
        return ventaEnMesa;
    }
    
    //obtiene una lista con las mesas y sus ventas asociadas
    public static void setVentaEnMesa(List<VentaMesa> ventaEnMesa) {
        NuevaVenta.ventaEnMesa = ventaEnMesa;
    }

    //devuelve el id de una mesa
    public int getIdMesa() {
        return idMesa;
    }
    
    //obtiene el id de una mesa, para relacionar una venta
    public void setIdMesa(int idMesa) {
        this.idMesa = idMesa;
    }
    
    //
    public void obtenerCategoria(){
        ProductoCategoriaDAO prDao = new ProductoCategoriaDAO();
    }
    
    //metodo que permite identificar si hay una venta ya cargada a una mesa
    public void VerificarVentaMesa(){
        //se crea un for para recorrer la lista de mesas con sus ventas
        for (VentaMesa ventaMesa : ventaEnMesa) {
            //se crea una condicion que me permite capturar la mesa a la cual se cargara una nueva venta
            if (this.idMesa == ventaMesa.getMesa().getIdMesa()) {
                //se verifica que no tenga ninguna venta cargada, de ser asi se muestran los productos que ya 
                //estan previamente cargados
                if (ventaMesa.getVenta() != null) {
                    // si la condicion se cumple entonces se muestran los productos ya cargados antes en el panel
                    cargarProductosPanel(ventaMesa.getVenta().getProductos());
                }
            }
        }
    }
    
    //metodo que permite cargar productos al panel de productos
    public void cargarProductosPanel(List<Producto> productos){
//        
        
        //se crea un nuevo panel
        JPanel cargaProducto = new JPanel();
        // se le asigna un color al panel ya creado
        cargaProducto.setBackground(new Color(240,229,218));
        //se carga un boxlayout al panel para que este se acomple a todo el espacio permitido
        cargaProducto.setLayout(new BoxLayout(cargaProducto, BoxLayout.Y_AXIS));
        
        //creamos un for que me permita iterar los porductos que ya estan asociados a una mesa
        for (int i = 0; i < 1; i++) {
            //se crea un nuevo panel para el producto a cargar en el panel de productos de venta
            JPanel panelProducto = new JPanel();
            //se dan las dimensiones al panel del producto 
            panelProducto.setPreferredSize(new Dimension(290, 60));
            panelProducto.setMaximumSize(new Dimension(290, 60));
            //se asigna un color al panel
            panelProducto.setBackground(new Color(210,213,207));
            //se llama el metodo Lproducto que devuelve un label el cual se adiere al panel producto
            panelProducto.add(LProducto());
            //se adiere el panel producto al panel cargar producto
            cargaProducto.add(panelProducto);
            //Se
            cargaProducto.add(Box.createVerticalStrut(10));
        }

        bloqueMesas.add(cargaProducto);      
    }
    
    public  JLabel LProducto(){        
        
        JLabel labelProducto = new JLabel();
        labelProducto.setPreferredSize(new Dimension(294,60));
        labelProducto.setHorizontalAlignment(SwingConstants.CENTER);
        labelProducto.setVerticalAlignment(SwingConstants.TOP);
        labelProducto.setText("prducto ");
            
        
        return labelProducto;
    }
    
    public  JLabel LCategoria(String categoria){        
        
        JLabel labelProducto = new JLabel();
        labelProducto.setPreferredSize(new Dimension(294,60));
        labelProducto.setHorizontalAlignment(SwingConstants.CENTER);
        labelProducto.setVerticalAlignment(SwingConstants.TOP);
        labelProducto.setText("prducto ");
        
        MouseAdapter mouseAdapter = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectCategoria = (JLabel) e.getSource();    
                desplegarProductosCategoria();
            }
        };
            
        
        return labelProducto;
    }
    
    public void desplegarCategorias(){
        
        JPanel cargaProducto = new JPanel();
        cargaProducto.setBackground(new Color(240,229,218));
        cargaProducto.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints(); 
         
        gbc.gridy = GridBagConstraints.RELATIVE; 
        gbc.anchor = GridBagConstraints.NORTHWEST; 
        gbc.fill = GridBagConstraints.HORIZONTAL; 
        gbc.weightx = 1.0;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        for (int i = 0; i < 1; i++) {
            for (int j = 0; j < 5; j++) {
                JPanel panelProducto = new JPanel();
                panelProducto.setPreferredSize(new Dimension(100, 100));
                panelProducto.setMaximumSize(new Dimension(100, 100));
                panelProducto.setBackground(new Color(210,213,207));
                gbc.gridx = j;
                gbc.gridy = i;
                panelProducto.add(LCategoria(" "));

                cargaProducto.add(panelProducto, gbc);                
            }
        }
        
        gbc.weighty = 1.0;
        cargaProducto.add(Box.createVerticalGlue(), gbc);

        bloqueCategorias.add(cargaProducto);
    }
    
    public void desplegarProductosCategoria(){
        bloqueCategorias.removeAll();
    }
    
    public void guardarProductosVenta(){
        
        
        
    }
    
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgMesas1 = new javax.swing.JPanel();
        panelPrincipal1 = new javax.swing.JPanel();
        UserIcon1 = new javax.swing.JLabel();
        Logo1 = new javax.swing.JLabel();
        userName1 = new javax.swing.JLabel();
        btnMesasPanel1 = new javax.swing.JPanel();
        txtMesasPanel1 = new javax.swing.JLabel();
        btnVentasPanel = new javax.swing.JPanel();
        txtVentasPanel = new javax.swing.JLabel();
        btnUsuariosPanel = new javax.swing.JPanel();
        txtUsuariosPanel = new javax.swing.JLabel();
        btnInventarioPanel = new javax.swing.JPanel();
        txtInventarioPanel = new javax.swing.JLabel();
        btnProductosPanel = new javax.swing.JPanel();
        txtProductosPanel = new javax.swing.JLabel();
        btnEmpleadosPanel = new javax.swing.JPanel();
        txtEmpleadosPanel = new javax.swing.JLabel();
        btnPagar = new javax.swing.JPanel();
        txtPagar = new javax.swing.JLabel();
        btnAbrir = new javax.swing.JPanel();
        txtAbrir = new javax.swing.JLabel();
        bloqueMesas = new java.awt.ScrollPane();
        bloqueCategorias = new java.awt.ScrollPane();
        btnAtras = new javax.swing.JPanel();
        iconAtras = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1015, 611));
        setMinimumSize(new java.awt.Dimension(1015, 611));
        setSize(new java.awt.Dimension(1000, 611));

        bgMesas1.setBackground(new java.awt.Color(240, 229, 218));

        panelPrincipal1.setBackground(new java.awt.Color(210, 213, 207));

        UserIcon1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/avatar.png"))); // NOI18N

        Logo1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Logo mini.png"))); // NOI18N

        userName1.setFont(new java.awt.Font("Myanmar Text", 0, 14)); // NOI18N
        userName1.setForeground(new java.awt.Color(99, 53, 17));
        userName1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        btnMesasPanel1.setBackground(new java.awt.Color(210, 213, 207));

        txtMesasPanel1.setBackground(new java.awt.Color(99, 53, 17));
        txtMesasPanel1.setForeground(new java.awt.Color(99, 53, 17));
        txtMesasPanel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtMesasPanel1.setText("Mesas");
        txtMesasPanel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtMesasPanel1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                txtMesasPanel1MouseExited(evt);
            }
        });

        javax.swing.GroupLayout btnMesasPanel1Layout = new javax.swing.GroupLayout(btnMesasPanel1);
        btnMesasPanel1.setLayout(btnMesasPanel1Layout);
        btnMesasPanel1Layout.setHorizontalGroup(
            btnMesasPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnMesasPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtMesasPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 101, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnMesasPanel1Layout.setVerticalGroup(
            btnMesasPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btnMesasPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtMesasPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnVentasPanel.setBackground(new java.awt.Color(163, 166, 161));

        txtVentasPanel.setForeground(new java.awt.Color(99, 53, 17));
        txtVentasPanel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtVentasPanel.setText("Ventas");
        txtVentasPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtVentasPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                txtVentasPanelMouseExited(evt);
            }
        });

        javax.swing.GroupLayout btnVentasPanelLayout = new javax.swing.GroupLayout(btnVentasPanel);
        btnVentasPanel.setLayout(btnVentasPanelLayout);
        btnVentasPanelLayout.setHorizontalGroup(
            btnVentasPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnVentasPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtVentasPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 88, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnVentasPanelLayout.setVerticalGroup(
            btnVentasPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnVentasPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtVentasPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnUsuariosPanel.setBackground(new java.awt.Color(210, 213, 207));

        txtUsuariosPanel.setForeground(new java.awt.Color(99, 53, 17));
        txtUsuariosPanel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtUsuariosPanel.setText("Usuarios");
        txtUsuariosPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtUsuariosPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                txtUsuariosPanelMouseExited(evt);
            }
        });

        javax.swing.GroupLayout btnUsuariosPanelLayout = new javax.swing.GroupLayout(btnUsuariosPanel);
        btnUsuariosPanel.setLayout(btnUsuariosPanelLayout);
        btnUsuariosPanelLayout.setHorizontalGroup(
            btnUsuariosPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnUsuariosPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtUsuariosPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 88, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnUsuariosPanelLayout.setVerticalGroup(
            btnUsuariosPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnUsuariosPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtUsuariosPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnInventarioPanel.setBackground(new java.awt.Color(210, 213, 207));

        txtInventarioPanel.setForeground(new java.awt.Color(99, 53, 17));
        txtInventarioPanel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtInventarioPanel.setText("Inventario");
        txtInventarioPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtInventarioPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                txtInventarioPanelMouseExited(evt);
            }
        });

        javax.swing.GroupLayout btnInventarioPanelLayout = new javax.swing.GroupLayout(btnInventarioPanel);
        btnInventarioPanel.setLayout(btnInventarioPanelLayout);
        btnInventarioPanelLayout.setHorizontalGroup(
            btnInventarioPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnInventarioPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtInventarioPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 88, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnInventarioPanelLayout.setVerticalGroup(
            btnInventarioPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btnInventarioPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtInventarioPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnProductosPanel.setBackground(new java.awt.Color(210, 213, 207));

        txtProductosPanel.setForeground(new java.awt.Color(99, 53, 17));
        txtProductosPanel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtProductosPanel.setText("Productos");
        txtProductosPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtProductosPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                txtProductosPanelMouseExited(evt);
            }
        });

        javax.swing.GroupLayout btnProductosPanelLayout = new javax.swing.GroupLayout(btnProductosPanel);
        btnProductosPanel.setLayout(btnProductosPanelLayout);
        btnProductosPanelLayout.setHorizontalGroup(
            btnProductosPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnProductosPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtProductosPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 88, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnProductosPanelLayout.setVerticalGroup(
            btnProductosPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btnProductosPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtProductosPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnEmpleadosPanel.setBackground(new java.awt.Color(210, 213, 207));

        txtEmpleadosPanel.setForeground(new java.awt.Color(99, 53, 17));
        txtEmpleadosPanel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtEmpleadosPanel.setText("Empleados");
        txtEmpleadosPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtEmpleadosPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                txtEmpleadosPanelMouseExited(evt);
            }
        });

        javax.swing.GroupLayout btnEmpleadosPanelLayout = new javax.swing.GroupLayout(btnEmpleadosPanel);
        btnEmpleadosPanel.setLayout(btnEmpleadosPanelLayout);
        btnEmpleadosPanelLayout.setHorizontalGroup(
            btnEmpleadosPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnEmpleadosPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtEmpleadosPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 88, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnEmpleadosPanelLayout.setVerticalGroup(
            btnEmpleadosPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btnEmpleadosPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtEmpleadosPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout panelPrincipal1Layout = new javax.swing.GroupLayout(panelPrincipal1);
        panelPrincipal1.setLayout(panelPrincipal1Layout);
        panelPrincipal1Layout.setHorizontalGroup(
            panelPrincipal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelPrincipal1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Logo1)
                .addGap(66, 66, 66)
                .addComponent(btnMesasPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnVentasPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnUsuariosPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnInventarioPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnProductosPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnEmpleadosPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userName1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(UserIcon1)
                .addContainerGap())
        );
        panelPrincipal1Layout.setVerticalGroup(
            panelPrincipal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(UserIcon1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(userName1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(panelPrincipal1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelPrincipal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnMesasPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Logo1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                    .addComponent(btnUsuariosPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnInventarioPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnVentasPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnEmpleadosPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnProductosPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        btnPagar.setBackground(new java.awt.Color(121, 159, 202));

        txtPagar.setFont(new java.awt.Font("Myanmar Text", 0, 14)); // NOI18N
        txtPagar.setForeground(new java.awt.Color(99, 53, 17));
        txtPagar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtPagar.setText("Pagar");
        txtPagar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtPagarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                txtPagarMouseExited(evt);
            }
        });

        javax.swing.GroupLayout btnPagarLayout = new javax.swing.GroupLayout(btnPagar);
        btnPagar.setLayout(btnPagarLayout);
        btnPagarLayout.setHorizontalGroup(
            btnPagarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btnPagarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtPagar, javax.swing.GroupLayout.DEFAULT_SIZE, 101, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnPagarLayout.setVerticalGroup(
            btnPagarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnPagarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtPagar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnAbrir.setBackground(new java.awt.Color(121, 159, 202));

        txtAbrir.setFont(new java.awt.Font("Myanmar Text", 0, 14)); // NOI18N
        txtAbrir.setForeground(new java.awt.Color(99, 53, 17));
        txtAbrir.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtAbrir.setText("Guardar");
        txtAbrir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtAbrirMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtAbrirMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                txtAbrirMouseExited(evt);
            }
        });

        javax.swing.GroupLayout btnAbrirLayout = new javax.swing.GroupLayout(btnAbrir);
        btnAbrir.setLayout(btnAbrirLayout);
        btnAbrirLayout.setHorizontalGroup(
            btnAbrirLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnAbrirLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtAbrir, javax.swing.GroupLayout.DEFAULT_SIZE, 101, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnAbrirLayout.setVerticalGroup(
            btnAbrirLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnAbrirLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtAbrir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnAtras.setBackground(new java.awt.Color(240, 229, 218));

        iconAtras.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Flecha.png"))); // NOI18N
        iconAtras.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                iconAtrasMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                iconAtrasMouseExited(evt);
            }
        });

        javax.swing.GroupLayout btnAtrasLayout = new javax.swing.GroupLayout(btnAtras);
        btnAtras.setLayout(btnAtrasLayout);
        btnAtrasLayout.setHorizontalGroup(
            btnAtrasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(iconAtras)
        );
        btnAtrasLayout.setVerticalGroup(
            btnAtrasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(iconAtras)
        );

        javax.swing.GroupLayout bgMesas1Layout = new javax.swing.GroupLayout(bgMesas1);
        bgMesas1.setLayout(bgMesas1Layout);
        bgMesas1Layout.setHorizontalGroup(
            bgMesas1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelPrincipal1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(bgMesas1Layout.createSequentialGroup()
                .addGroup(bgMesas1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bgMesas1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(btnAbrir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnPagar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37))
                    .addGroup(bgMesas1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(bloqueMesas, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 23, Short.MAX_VALUE)))
                .addGroup(bgMesas1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(bloqueCategorias, javax.swing.GroupLayout.PREFERRED_SIZE, 662, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAtras, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        bgMesas1Layout.setVerticalGroup(
            bgMesas1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgMesas1Layout.createSequentialGroup()
                .addComponent(panelPrincipal1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(bgMesas1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(bgMesas1Layout.createSequentialGroup()
                        .addComponent(bloqueMesas, javax.swing.GroupLayout.PREFERRED_SIZE, 471, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(bgMesas1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnAbrir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnPagar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, bgMesas1Layout.createSequentialGroup()
                        .addComponent(btnAtras, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(bloqueCategorias, javax.swing.GroupLayout.PREFERRED_SIZE, 467, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bgMesas1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bgMesas1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtMesasPanel1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtMesasPanel1MouseEntered
        btnMesasPanel1.setBackground(new Color(193, 196, 190));
    }//GEN-LAST:event_txtMesasPanel1MouseEntered

    private void txtMesasPanel1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtMesasPanel1MouseExited
        btnMesasPanel1.setBackground(new Color(210, 213, 207));
    }//GEN-LAST:event_txtMesasPanel1MouseExited

    private void txtVentasPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtVentasPanelMouseEntered
        btnVentasPanel.setBackground(new Color(193, 196, 190));
    }//GEN-LAST:event_txtVentasPanelMouseEntered

    private void txtVentasPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtVentasPanelMouseExited
        btnVentasPanel.setBackground(new Color(163, 166, 161));
    }//GEN-LAST:event_txtVentasPanelMouseExited

    private void txtUsuariosPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtUsuariosPanelMouseEntered
        btnUsuariosPanel.setBackground(new Color(193, 196, 190));
    }//GEN-LAST:event_txtUsuariosPanelMouseEntered

    private void txtUsuariosPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtUsuariosPanelMouseExited
        btnUsuariosPanel.setBackground(new Color(210, 213, 207));
    }//GEN-LAST:event_txtUsuariosPanelMouseExited

    private void txtInventarioPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtInventarioPanelMouseEntered
        btnInventarioPanel.setBackground(new Color(193, 196, 190));
    }//GEN-LAST:event_txtInventarioPanelMouseEntered

    private void txtInventarioPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtInventarioPanelMouseExited
        btnInventarioPanel.setBackground(new Color(210, 213, 207));
    }//GEN-LAST:event_txtInventarioPanelMouseExited

    private void txtPagarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtPagarMouseEntered
        btnPagar.setBackground(new Color(182, 193, 210));
    }//GEN-LAST:event_txtPagarMouseEntered

    private void txtPagarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtPagarMouseExited
        btnPagar.setBackground(new Color(121, 159, 202));
    }//GEN-LAST:event_txtPagarMouseExited

    private void txtAbrirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtAbrirMouseClicked
        
//        cargaProduc.setBackground(new Color(240,229,218));
//        cargaProduc.setLayout(new BoxLayout(cargaProduc, BoxLayout.Y_AXIS));
//        
//        
//        JPanel panelProducto = new JPanel();
//        panelProducto.setPreferredSize(new Dimension(290, 60));
//        panelProducto.setMaximumSize(new Dimension(290, 60));
//        panelProducto.setBackground(new Color(210,213,207));
//        panelProducto.add(LProducto());
//        
//            
//        cargaProduc.add(panelProducto);
//        cargaProduc.add(Box.createVerticalStrut(10));
//        bloqueMesas.add(cargaProduc);  
        
        for (VentaMesa ventaMesa : ventaEnMesa) {
            if (ventaMesa.getMesa().getIdMesa() == this.idMesa) {
                ventaMesa.setVenta(venta);
            }
        }        
        
    }//GEN-LAST:event_txtAbrirMouseClicked

    private void txtAbrirMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtAbrirMouseEntered
        btnAbrir.setBackground(new Color(182, 193, 210));
    }//GEN-LAST:event_txtAbrirMouseEntered

    private void txtAbrirMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtAbrirMouseExited
        btnAbrir.setBackground(new Color(121, 159, 202));
    }//GEN-LAST:event_txtAbrirMouseExited

    private void iconAtrasMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_iconAtrasMouseEntered
        btnAtras.setBackground(new Color(255,243,232));
    }//GEN-LAST:event_iconAtrasMouseEntered

    private void iconAtrasMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_iconAtrasMouseExited
        btnAtras.setBackground(new Color(240,229,218));
    }//GEN-LAST:event_iconAtrasMouseExited

    private void txtEmpleadosPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtEmpleadosPanelMouseEntered
        btnEmpleadosPanel.setBackground(new Color(193, 196, 190));
    }//GEN-LAST:event_txtEmpleadosPanelMouseEntered

    private void txtEmpleadosPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtEmpleadosPanelMouseExited
        btnEmpleadosPanel.setBackground(new Color(210, 213, 207));
    }//GEN-LAST:event_txtEmpleadosPanelMouseExited

    private void txtProductosPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtProductosPanelMouseEntered
        btnProductosPanel.setBackground(new Color(193, 196, 190));
    }//GEN-LAST:event_txtProductosPanelMouseEntered

    private void txtProductosPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtProductosPanelMouseExited
        btnProductosPanel.setBackground(new Color(210, 213, 207));
    }//GEN-LAST:event_txtProductosPanelMouseExited

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(NuevaVenta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(NuevaVenta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(NuevaVenta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(NuevaVenta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new NuevaVenta().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Logo1;
    private javax.swing.JLabel UserIcon1;
    private javax.swing.JPanel bgMesas1;
    private java.awt.ScrollPane bloqueCategorias;
    private java.awt.ScrollPane bloqueMesas;
    private javax.swing.JPanel btnAbrir;
    private javax.swing.JPanel btnAtras;
    private javax.swing.JPanel btnEmpleadosPanel;
    private javax.swing.JPanel btnInventarioPanel;
    private javax.swing.JPanel btnMesasPanel1;
    private javax.swing.JPanel btnPagar;
    private javax.swing.JPanel btnProductosPanel;
    private javax.swing.JPanel btnUsuariosPanel;
    private javax.swing.JPanel btnVentasPanel;
    private javax.swing.JLabel iconAtras;
    private javax.swing.JPanel panelPrincipal1;
    private javax.swing.JLabel txtAbrir;
    private javax.swing.JLabel txtEmpleadosPanel;
    private javax.swing.JLabel txtInventarioPanel;
    private javax.swing.JLabel txtMesasPanel1;
    private javax.swing.JLabel txtPagar;
    private javax.swing.JLabel txtProductosPanel;
    private javax.swing.JLabel txtUsuariosPanel;
    private javax.swing.JLabel txtVentasPanel;
    private javax.swing.JLabel userName1;
    // End of variables declaration//GEN-END:variables
}
