/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Vistas;
import ClasesObjeto.*;
import datos.CategoriaDAO;
import datos.EmpleadoDAO;
import datos.ProductoCategoriaDAO;
import datos.ProductoDAO;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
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
    private static JLabel selectProducto;
    static List<Producto> ProductoCategoria; 
    private List<Categoria> categorias;
    private List<Producto> productos = new ArrayList<>();
    private int codigo = 0;
    private static Usuario usuario;
    
    /**
     * Creates new form NuevaVenta
     */
    public NuevaVenta() {
        initComponents();
        this.setLocationRelativeTo(null);
        obtenerCategorias();
        desplegarCategorias();
        setUserNameTxt();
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

    public static Usuario getUsuario() {
        return usuario;
    }

    public static void setUsuario(Usuario usuario) {
        NuevaVenta.usuario = usuario;
    }

    private void setUserNameTxt(){
        this.userName.setText(NuevaVenta.usuario.getUsuario());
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
                    productos = ventaMesa.getVenta().getProductos();
                    cargarProductosPanel(productos);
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
        for (Producto producto: productos) {
            //se crea un nuevo panel para el producto a cargar en el panel de productos de venta
            JPanel panelProducto = new JPanel();
            //se dan las dimensiones al panel del producto 
            panelProducto.setPreferredSize(new Dimension(290, 60));
            panelProducto.setMaximumSize(new Dimension(290, 60));
            //se asigna un color al panel
            panelProducto.setBackground(new Color(210,213,207));
            //se llama el metodo Lproducto que devuelve un label el cual se adiere al panel producto
            panelProducto.add(LProductoBloqueProductos(producto));
            //se adiere el panel producto al panel cargar producto
            cargaProducto.add(panelProducto);            
            cargaProducto.add(Box.createVerticalStrut(10));
        }
        //se carga el producto al bloque mesas
        bloqueMesas.add(cargaProducto);      
    }
    
    public JLabel LProductoBloqueProductos(Producto producto){
         //se crea una etiqueta
        JLabel labelProducto = new JLabel();
        //se asigna su tamaño
        labelProducto.setPreferredSize(new Dimension(294,60));
        //se asigna la posicion del texto
        labelProducto.setHorizontalAlignment(SwingConstants.LEFT);
        labelProducto.setVerticalAlignment(SwingConstants.TOP);
        //se asigna el texto
//        labelProducto.setText(producto.getNombreProducto() + "\n" + producto.getStrockProducto());
        labelProducto.setText(String.format(" %1s  %40s", producto.getNombreProducto(), producto.getStrockProducto()));
        labelProducto.putClientProperty("producto", producto.getIdProducto());
        //se crea una instacia de mouseAdapter al cual se sobrescribe el metodo mouseclicked  para capturar la mesa que se clikea
//        MouseAdapter mouseAdapter = new MouseAdapter() {
//            @Override
//            public void mouseClicked(MouseEvent e) {
//                selectProducto = (JLabel) e.getSource();
//                aderirProductos();
//                cargarProductosPanel(productos);
////              
//            }
//        };
//        //se carga el objeto mouseAdapter para que la etiqueta quede con el evento
//        labelProducto.addMouseListener(mouseAdapter);
            
        //se retorna la etiqueta del producto
        return labelProducto;
    }
    
    //metodo que permite asignar una etiquita a un producto
    public  JLabel LProducto(String producto, int idProducto){        
        //se crea una etiqueta
        JLabel labelProducto = new JLabel();
        //se asigna su tamaño
        labelProducto.setPreferredSize(new Dimension(294,60));
        //se asigna la posicion del texto
        labelProducto.setHorizontalAlignment(SwingConstants.CENTER);
        labelProducto.setVerticalAlignment(SwingConstants.TOP);
        //se asigna el texto
        labelProducto.setText(producto);
        labelProducto.putClientProperty("producto", idProducto);
        //se crea una instacia de mouseAdapter al cual se sobrescribe el metodo mouseclicked  para capturar la mesa que se clikea
        MouseAdapter mouseAdapter = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectProducto = (JLabel) e.getSource();
                aderirProductos();
                cargarProductosPanel(productos);
//              
            }
        };
        //se carga el objeto mouseAdapter para que la etiqueta quede con el evento
        labelProducto.addMouseListener(mouseAdapter);
            
        //se retorna la etiqueta del producto
        return labelProducto;
    }
    
    //metodo que permite crear la etiqueta para cada categoria
    public  JLabel LCategoria(String categoria, int idCategoria){        
        //se crea la etiqueta para cada categoria
        JLabel labelCategoria = new JLabel();
        //se asigna su tamaño
        labelCategoria.setPreferredSize(new Dimension(294,60));
        //se asigna la posicion del tecto dentro de la etiqueta
        labelCategoria.setHorizontalAlignment(SwingConstants.CENTER);
        labelCategoria.setVerticalAlignment(SwingConstants.TOP);
        //se carga el texto a la etiqueta
        labelCategoria.setText(categoria);
        //se le asigna un identificador unico a la etiqueta
        labelCategoria.putClientProperty("categoria", idCategoria);
        
        //se crea una instancia de mouseAdapter para crear un evento que escuchara cuando se de click en la etiqueta
        MouseAdapter mouseAdapter = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectCategoria = (JLabel) e.getSource();    
                bloqueCategorias.removeAll();
                obtenerProductosCategoria();
                desplegarProductosCategoria();
            }
        };
        //se carga el mouseAdapter a la etiqueta    
        labelCategoria.addMouseListener(mouseAdapter);
        //se retorna la etiqueta
        return labelCategoria;
    }
    
    //metodo que me permite obtener las categorias de la base de datos
    public void obtenerCategorias(){
        CategoriaDAO categoriaDao = new CategoriaDAO();
        this.categorias = categoriaDao.listarCategorias();
    }
    
    //metodo que permite  desplegar las categorias dentro del panel de categorias
    public void desplegarCategorias(){
        
        //se crea un panel que va a contener las categorias
        JPanel cargarCategoria = new JPanel();
        //se le asigna el color al panel de las categorias
        cargarCategoria.setBackground(new Color(240,229,218));       
        cargarCategoria.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints(); 
         
        //se asigna la posicion desde donde se van a empezar a cargar las categorias
        gbc.gridy = GridBagConstraints.RELATIVE; 
        gbc.anchor = GridBagConstraints.NORTHWEST; 
        gbc.fill = GridBagConstraints.HORIZONTAL; 
        gbc.weightx = 1.0;
        //se asigna un borde a cada categoria
        gbc.insets = new Insets(5, 5, 5, 5);
        
        //se crea un contador que me permitira mostrar todas las categorias de la base de datos
        int nCategoria = 1;
        //se crean dos for anidados para recorrer las filas y las columnas del panel de categorias
        for (int i = 0; i < 1; i++) {
            for (int j = 0; j < 5; j++) {
                //creamos una condicion que me permite revisar si ya se cargaron todas las categorias
                if (nCategoria <= this.categorias.size()) {
                    
                    //se crea un panel por categoria
                    JPanel panelCategoria = new JPanel();
                    //se asigna el tamaño al panel
                    panelCategoria.setPreferredSize(new Dimension(100, 100));                
                    panelCategoria.setMaximumSize(new Dimension(100, 100));
                    //se asigna el color al panel
                    panelCategoria.setBackground(new Color(210,213,207));
                    //se genera la posicion donde se cargara el panel
                    gbc.gridx = j;
                    gbc.gridy = i;
                    //se crea la etiqueta para la categoria y se carga en el panel de la categoria
                    panelCategoria.add(LCategoria(this.categorias.get(nCategoria - 1).getCategoria(), this.categorias.get(nCategoria - 1).getIdCategoria() ));

                    //se carga el panelcategoria al panel de categorias 
                    cargarCategoria.add(panelCategoria, gbc);                
                }
                else{
                    break;
                }
                //se incrementa la categoria
                nCategoria++;
            }
        }
        
        //se asigna el lugar de donde iniciara  el despliegue de las categorias
        gbc.weighty = 1.0;
        cargarCategoria.add(Box.createVerticalGlue(), gbc);
        
        //se carga el panel de las categorias para asignarle un scroll
        bloqueCategorias.add(cargarCategoria);
    }
        
    //metodo que permite obtener los productos de la categoria en la base de datos
    public void obtenerProductosCategoria(){
        ProductoDAO productoDao = new ProductoDAO();        
        ProductoCategoria = productoDao.productosPorCategoria((Integer) selectCategoria.getClientProperty("categoria"));        
    }
    
    public void desplegarProductosCategoria(){
        //se crea un panel que va a contener las categorias
        JPanel cargarProductos = new JPanel();
        //se le asigna el color al panel de las categorias
        cargarProductos.setBackground(new Color(240,229,218));       
        cargarProductos.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints(); 
         
        //se asigna la posicion desde donde se van a empezar a cargar las categorias
        gbc.gridy = GridBagConstraints.RELATIVE; 
        gbc.anchor = GridBagConstraints.NORTHWEST; 
        gbc.fill = GridBagConstraints.HORIZONTAL; 
        gbc.weightx = 1.0;
        //se asigna un borde a cada categoria
        gbc.insets = new Insets(5, 5, 5, 5);
        
        //se crea un contador que me permitira mostrar todas las categorias de la base de datos
        int nProducto = 1;
        
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                //creamos una condicion que me permite revisar si ya se cargaron todas las categorias
                if (nProducto <= ProductoCategoria.size()) {
                    
                    //se crea un panel por categoria
                    JPanel panelProducto = new JPanel();
                    //se asigna el tamaño al panel
                    panelProducto.setPreferredSize(new Dimension(100, 100));                
                    panelProducto.setMaximumSize(new Dimension(100, 100));
                    //se asigna el color al panel
                    panelProducto.setBackground(new Color(210,213,207));
                    //se genera la posicion donde se cargara el panel
                    gbc.gridx = j;
                    gbc.gridy = i;
                    //se crea la etiqueta para la categoria y se carga en el panel de la categoria
                    panelProducto.add(LProducto(ProductoCategoria.get(nProducto - 1).getNombreProducto(), ProductoCategoria.get(nProducto - 1).getIdProducto()));

                    //se carga el panelcategoria al panel de categorias 
                    cargarProductos.add(panelProducto, gbc);                
                }
                else{
                    break;
                }
                //se incrementa la categoria
                nProducto++;
            }
        }
        gbc.weighty = 1.0;
        cargarProductos.add(Box.createVerticalGlue(), gbc);

        bloqueCategorias.add(cargarProductos);
    }
    
    //metodo que permite ir cargando los productos seleccionados a la lista de productos
    public void aderirProductos(){
        Producto product;
        boolean bandera = true;
        
        for (Producto producto : productos) {
            if (producto.getIdProducto() == (Integer)selectProducto.getClientProperty("producto")) {
                producto.setStrockProducto(producto.getStrockProducto() + 1);
                bandera = false;
                break;
            }
        }       
                    
        if (bandera == true) {
            for (Producto producto : ProductoCategoria) {
                if (producto.getIdProducto() == (Integer)selectProducto.getClientProperty("producto")) {
                    product = new Producto();
                    product.setIdProducto(producto.getIdProducto());
                    product.setNombreProducto(producto.getNombreProducto());
                    product.setPrecioProducto(producto.getPrecioProducto());
                    product.setStrockProducto(1);
                    productos.add(product);
                }
            }
        }            
    
       
        
    }
    
    public void guardarProductosVenta(){
        Venta venta = new Venta();
        int total = 0;
        Empleado empleado = new Empleado();
        empleado.setCodigo(this.codigo);
        for (Producto producto : productos) {
            total += producto.getPrecioProducto() * producto.getStrockProducto();
        }
        venta.setProductos(productos);
        venta.setTotal(total);
        venta.setFecha(LocalDate.now());
        venta.setVendedor(empleado);
        
        for (VentaMesa ventaMesa : ventaEnMesa) {
            if (idMesa == ventaMesa.getMesa().getIdMesa()) {
                ventaMesa.setVenta(venta);
                break;
            }
        }
        
    }
    
    
    public void verificarCodigo(){
        this.setVisible(true);
        while (true) {
            String valor = JOptionPane.showInputDialog(null, "Ingrese su codigo de empleado");
            
            if (valor != null) {
                if (!valor.equals("")) {
                    try {
                        this.codigo = Integer.parseInt(valor);                        
                        EmpleadoDAO empeladoDao = new EmpleadoDAO();
                        if (empeladoDao.verificarEmpleado(this.codigo)) {
                            break;                              
                        }else{
                            JOptionPane.showMessageDialog(null, "El codigo de empleado no existe, verifica tu codigo");
                        }                    
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Ingrese un valor numerico");
                    }
                }
                else{
                    JOptionPane.showMessageDialog(null, "Por favor ingrese un codigo");
                }
            }
            else{
                Mesas mesa = new Mesas();
                this.setVisible(false);
                mesa.setVisible(true);
                break;
            }
            
        }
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
        userName = new javax.swing.JLabel();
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
        Logo1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Logo1MouseClicked(evt);
            }
        });

        userName.setFont(new java.awt.Font("Myanmar Text", 0, 14)); // NOI18N
        userName.setForeground(new java.awt.Color(99, 53, 17));
        userName.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        btnMesasPanel1.setBackground(new java.awt.Color(210, 213, 207));

        txtMesasPanel1.setBackground(new java.awt.Color(99, 53, 17));
        txtMesasPanel1.setForeground(new java.awt.Color(99, 53, 17));
        txtMesasPanel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtMesasPanel1.setText("Mesas");
        txtMesasPanel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtMesasPanel1MouseClicked(evt);
            }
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
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtUsuariosPanelMouseClicked(evt);
            }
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
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtProductosPanelMouseClicked(evt);
            }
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
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtEmpleadosPanelMouseClicked(evt);
            }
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
                .addComponent(userName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(UserIcon1)
                .addContainerGap())
        );
        panelPrincipal1Layout.setVerticalGroup(
            panelPrincipal1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(UserIcon1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(userName, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                iconAtrasMouseClicked(evt);
            }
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
        guardarProductosVenta();
        Mesas mesa = new Mesas();
        mesa.setVisible(true);        
        this.setVisible(false);        
        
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

    private void iconAtrasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_iconAtrasMouseClicked
        bloqueCategorias.removeAll();
        desplegarCategorias();
    }//GEN-LAST:event_iconAtrasMouseClicked

    private void txtMesasPanel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtMesasPanel1MouseClicked
        Mesas mesas = new Mesas();
        mesas.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_txtMesasPanel1MouseClicked

    private void txtUsuariosPanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtUsuariosPanelMouseClicked
        Usuarios usuarios = new Usuarios();
        usuarios.setVisible(true);
        this.setVisible(false);  
    }//GEN-LAST:event_txtUsuariosPanelMouseClicked

    private void txtProductosPanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtProductosPanelMouseClicked
        Productos productos = new Productos();
        productos.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_txtProductosPanelMouseClicked

    private void txtEmpleadosPanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtEmpleadosPanelMouseClicked
        Empleados empleados = new Empleados();
        empleados.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_txtEmpleadosPanelMouseClicked

    private void Logo1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Logo1MouseClicked
        Menu menu = new Menu();
        menu.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_Logo1MouseClicked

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
    private javax.swing.JLabel userName;
    // End of variables declaration//GEN-END:variables
}
