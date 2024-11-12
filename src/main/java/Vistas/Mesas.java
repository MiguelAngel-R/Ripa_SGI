
package Vistas;
import ClasesObjeto.*;
import datos.MesaDAO;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import java.util.List;
/**
 *
 * @author Ander
 */
public class Mesas extends javax.swing.JFrame {

    private static JLabel selecmesa;
    private static Usuario usuario;
    static List<VentaMesa> ventaEnMesa;
    private static JPanel panelSeleccionado = null;
    
    /**
     * Creates new form Mesass
     */
    public Mesas() {
        initComponents();
        this.setLocationRelativeTo(null);
        verificarVentaMesa(); 
        setUserNameText();
    }
    
    //metodo get que permite obtener el usuario que tiene la sesion iniciada
    public static Usuario getUsuario() {
        return usuario;
    }

    //metodo set que permite guardar el usuario que inicio sesion
    public static void setUsuario(Usuario usuario) {
        Mesas.usuario = usuario;
    }
    
    //metodo que permite cargar el nombre de usuario a la interfas
    public void setUserNameText() {
        this.userName.setText(this.usuario.getUsuario());
    }
    
    //metodo que permite cargar las mesas en el panel de las mesas
    public void cargarMesas(){           
        //se crea un panel que va a contener las mesas
        JPanel cargaMesas = new JPanel();
        //se asigna un color al panel
        cargaMesas.setBackground(new Color(240,229,218));
        //Se asigna un latyout que permita manipular el espacio y la posicion de los componentes que se agregaran
        cargaMesas.setLayout(new GridBagLayout());
        
        //se crea un objeto GridBagConstraints que permita manipular las posiciones de los componentes dentro del panel de mesa
        GridBagConstraints gbc = new GridBagConstraints();
        //se asigna un borde a cada mesa que se agregara al panel de mesa
        gbc.insets = new Insets(5, 5, 5, 5);
        
        //se crea un contador para manipular correctamente los objetos de la mesa
        int nmesa = 1;
        //se crea dos for anidados para manejar las filas y las colmunas dentro del panel de mesas
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                //se verifica que el tamaño de la lista de mesas sea mayor o igual a el contador de mesas para mostrar el numero de mesas correcto
                if (nmesa <= ventaEnMesa.size()) {
                    //se crea un panel el cual actuara como una mesa
                    JPanel panelMesa = new JPanel();
                    //se asigna el tamaño al panel mesa
                    panelMesa.setPreferredSize(new Dimension(114,96));   
                    //se verifica que la mesa no tenga una venta cargada    
                    if (ventaEnMesa.get(nmesa - 1).getVenta() == null) {
                        //se asigna el color de la mesa cuando esta vacia
                        panelMesa.setBackground(new Color(210,213,207));                        
                    }
                    else{
                        //sino esta vacia se pone en color verde
                        panelMesa.setBackground(new Color(0,167,71));
                    }
                    
                    //se carga a la mesa un label por medio del metodo LMesa
                    panelMesa.add(LMesa(nmesa, panelMesa));                
                    
                    //se asigna la posicion a la mesa dentro del panel mesas
                    gbc.gridx = j; 
                    gbc.gridy = i;
                    //se carga al panel mesas la mesa con su posicion
                    cargaMesas.add(panelMesa,gbc);                   
                    //se incrementa el contador para la siguiente mesa
                    nmesa += 1;                               
                }
            }
        }
        //se carga el panel de mesas al bloque mesas, para agregarle un scroll   
        bloqueMesas.add(cargaMesas);      

        
    }
    
    //metodo que permite crear las etiquetas para cada mesa
    private JLabel LMesa(int nmesa, JPanel panelMesa){
        //se crea una etiqueta para una mesa
        JLabel labelmesa = new JLabel();
        //se agregan las dimensiones de la etiqueta
        labelmesa.setPreferredSize(new Dimension(114,96));
        //se asigna la posicion del texto dentro de la etiqueta
        labelmesa.setHorizontalAlignment(SwingConstants.CENTER);
        labelmesa.setVerticalAlignment(SwingConstants.TOP);
        //se asigna el texto en la etiqueta
        labelmesa.setText("mesa " + nmesa);
        //se asina un identificador el cual me permitira saber el numero de la mesa
        labelmesa.putClientProperty("mesa", nmesa);
        
        //se crea una instacia de mouseAdapter al cual se sobrescribe el metodo mouseclicked  para capturar la mesa que se clikea
        MouseAdapter mouseAdapter = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selecmesa = (JLabel) e.getSource();
                seleccionarPanel(panelMesa);                
//                String valor = (String) selecmesa.getClientProperty("mesa");
//                System.out.println("Panel seleccionado: " + valor);
            }
        };
        //se carga el objeto mouseAdapter para que la etiqueta quede con el evento
        labelmesa.addMouseListener(mouseAdapter);
        
        //se retorna la etiqueta
        return labelmesa;
    }
    
    private static void seleccionarPanel(JPanel panel) {        

        if (panelSeleccionado != null) {
            panelSeleccionado.setBorder(null);
        }        
        
        panelSeleccionado = panel;
        panelSeleccionado.setBorder(BorderFactory.createLineBorder(new Color(182,193,210), 5));        
    }
    
    //metodo que me permite traer las mesas de la base de datos
    public final void llenarVentaEnMesa(){
        //se crea un objeto de mesaDao
        MesaDAO mesaDao = new MesaDAO();  
//        Venta venta = new Venta();
        //se crea una instancia de la clase VentaMesa
        VentaMesa ventaMesa;
        //se inicializa la lista VentaEnMesa para agregar los objetos de ventaMesa
        this.ventaEnMesa = new ArrayList<>();
        //se crea un for que me permite iterar las mesas traidas de la base de datos
        for (Mesa mesa : mesaDao.listarEstados()) {
            //se inicializa un nuevo objeto de ventamesa
            ventaMesa = new VentaMesa();
            //se guarda la mesa traida de la base de datos al objeto ventaMesa
            ventaMesa.setMesa(mesa);
            //se carga la ventaMesa a la lista de ventaMesas
            this.ventaEnMesa.add(ventaMesa);            
        }
//        ventaEnMesa.get(3).setVenta(venta);
        //se llama el metodo cargarMesas para mostrar las mesas de la base de datos
        cargarMesas();
    }
    
    //metodo que me permite revisar si la lista de ventaEnMesa esta vacia
    public void verificarVentaMesa(){
        //se crea una condicion que veifica si la lista es null 
        if (this.ventaEnMesa == null) {
            //si es null se llama el metodo que llena la lista de ventaEnMesa
            llenarVentaEnMesa();
        }    
        else{
            //si la lista no esta vacia se llama el metodo que despliega las mesas en el panel de mesas
            cargarMesas();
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

        bgMesas = new javax.swing.JPanel();
        panelPrincipal = new javax.swing.JPanel();
        UserIcon = new javax.swing.JLabel();
        Logo = new javax.swing.JLabel();
        userName = new javax.swing.JLabel();
        btnMesasPanel = new javax.swing.JPanel();
        txtMesasPanel = new javax.swing.JLabel();
        btnVentasPanel = new javax.swing.JPanel();
        txtVentasPanel = new javax.swing.JLabel();
        btnUsuariosPanel = new javax.swing.JPanel();
        txtUsuariosPanel = new javax.swing.JLabel();
        btnInventarioPanel = new javax.swing.JPanel();
        txtInventarioPanel = new javax.swing.JLabel();
        btnEmpleadosPanel = new javax.swing.JPanel();
        txtEmpleadosPanel = new javax.swing.JLabel();
        btnProductosPanel = new javax.swing.JPanel();
        txtProductosPanel = new javax.swing.JLabel();
        btnNuevaVenta = new javax.swing.JPanel();
        txtNuevaVenta = new javax.swing.JLabel();
        btnPagar = new javax.swing.JPanel();
        txtPagar = new javax.swing.JLabel();
        btnAbrir = new javax.swing.JPanel();
        txtAbrir = new javax.swing.JLabel();
        bloqueMesas = new java.awt.ScrollPane();
        btnNuevaMesa = new javax.swing.JPanel();
        txtNuevaVenta1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        bgMesas.setBackground(new java.awt.Color(240, 229, 218));

        panelPrincipal.setBackground(new java.awt.Color(210, 213, 207));

        UserIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/avatar.png"))); // NOI18N

        Logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Logo mini.png"))); // NOI18N
        Logo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogoMouseClicked(evt);
            }
        });

        userName.setFont(new java.awt.Font("Myanmar Text", 0, 14)); // NOI18N
        userName.setForeground(new java.awt.Color(99, 53, 17));
        userName.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        btnMesasPanel.setBackground(new java.awt.Color(163, 166, 161));

        txtMesasPanel.setBackground(new java.awt.Color(99, 53, 17));
        txtMesasPanel.setForeground(new java.awt.Color(99, 53, 17));
        txtMesasPanel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtMesasPanel.setText("Mesas");
        txtMesasPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtMesasPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                txtMesasPanelMouseExited(evt);
            }
        });

        javax.swing.GroupLayout btnMesasPanelLayout = new javax.swing.GroupLayout(btnMesasPanel);
        btnMesasPanel.setLayout(btnMesasPanelLayout);
        btnMesasPanelLayout.setHorizontalGroup(
            btnMesasPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnMesasPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtMesasPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 101, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnMesasPanelLayout.setVerticalGroup(
            btnMesasPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btnMesasPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtMesasPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnVentasPanel.setBackground(new java.awt.Color(210, 213, 207));

        txtVentasPanel.setForeground(new java.awt.Color(99, 53, 17));
        txtVentasPanel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtVentasPanel.setText("Ventas");
        txtVentasPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtVentasPanelMouseClicked(evt);
            }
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

        javax.swing.GroupLayout panelPrincipalLayout = new javax.swing.GroupLayout(panelPrincipal);
        panelPrincipal.setLayout(panelPrincipalLayout);
        panelPrincipalLayout.setHorizontalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Logo)
                .addGap(65, 65, 65)
                .addComponent(btnMesasPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addComponent(userName, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(UserIcon)
                .addContainerGap())
        );
        panelPrincipalLayout.setVerticalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(UserIcon, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(userName, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(panelPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnMesasPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Logo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                    .addComponent(btnUsuariosPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnInventarioPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnVentasPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnEmpleadosPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnProductosPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        btnNuevaVenta.setBackground(new java.awt.Color(121, 159, 202));

        txtNuevaVenta.setFont(new java.awt.Font("Myanmar Text", 0, 14)); // NOI18N
        txtNuevaVenta.setForeground(new java.awt.Color(99, 53, 17));
        txtNuevaVenta.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtNuevaVenta.setText("Nueva Venta");
        txtNuevaVenta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtNuevaVentaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                txtNuevaVentaMouseExited(evt);
            }
        });

        javax.swing.GroupLayout btnNuevaVentaLayout = new javax.swing.GroupLayout(btnNuevaVenta);
        btnNuevaVenta.setLayout(btnNuevaVentaLayout);
        btnNuevaVentaLayout.setHorizontalGroup(
            btnNuevaVentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnNuevaVentaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtNuevaVenta, javax.swing.GroupLayout.DEFAULT_SIZE, 101, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnNuevaVentaLayout.setVerticalGroup(
            btnNuevaVentaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnNuevaVentaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtNuevaVenta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnPagar.setBackground(new java.awt.Color(121, 159, 202));

        txtPagar.setFont(new java.awt.Font("Myanmar Text", 0, 14)); // NOI18N
        txtPagar.setForeground(new java.awt.Color(99, 53, 17));
        txtPagar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtPagar.setText("Pagar");
        txtPagar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtPagarMouseClicked(evt);
            }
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
            .addGroup(btnPagarLayout.createSequentialGroup()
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
        txtAbrir.setText("Abrir");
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

        btnNuevaMesa.setBackground(new java.awt.Color(121, 159, 202));

        txtNuevaVenta1.setFont(new java.awt.Font("Myanmar Text", 0, 14)); // NOI18N
        txtNuevaVenta1.setForeground(new java.awt.Color(99, 53, 17));
        txtNuevaVenta1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtNuevaVenta1.setText("Nueva Mesa");
        txtNuevaVenta1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtNuevaVenta1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtNuevaVenta1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                txtNuevaVenta1MouseExited(evt);
            }
        });

        javax.swing.GroupLayout btnNuevaMesaLayout = new javax.swing.GroupLayout(btnNuevaMesa);
        btnNuevaMesa.setLayout(btnNuevaMesaLayout);
        btnNuevaMesaLayout.setHorizontalGroup(
            btnNuevaMesaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnNuevaMesaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtNuevaVenta1, javax.swing.GroupLayout.DEFAULT_SIZE, 101, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnNuevaMesaLayout.setVerticalGroup(
            btnNuevaMesaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnNuevaMesaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtNuevaVenta1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout bgMesasLayout = new javax.swing.GroupLayout(bgMesas);
        bgMesas.setLayout(bgMesasLayout);
        bgMesasLayout.setHorizontalGroup(
            bgMesasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(bgMesasLayout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addComponent(btnNuevaVenta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnNuevaMesa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnAbrir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnPagar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48))
            .addComponent(bloqueMesas, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        bgMesasLayout.setVerticalGroup(
            bgMesasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgMesasLayout.createSequentialGroup()
                .addComponent(panelPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(bloqueMesas, javax.swing.GroupLayout.PREFERRED_SIZE, 411, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(bgMesasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAbrir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPagar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNuevaVenta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNuevaMesa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bgMesas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bgMesas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtMesasPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtMesasPanelMouseEntered
        btnMesasPanel.setBackground(new Color(193, 196, 190));
    }//GEN-LAST:event_txtMesasPanelMouseEntered

    private void txtMesasPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtMesasPanelMouseExited
        btnMesasPanel.setBackground(new Color(163, 166, 161));
    }//GEN-LAST:event_txtMesasPanelMouseExited

    private void txtVentasPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtVentasPanelMouseEntered
        btnVentasPanel.setBackground(new Color(193, 196, 190));
    }//GEN-LAST:event_txtVentasPanelMouseEntered

    private void txtVentasPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtVentasPanelMouseExited
        btnVentasPanel.setBackground(new Color(210, 213, 207));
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

    private void txtNuevaVentaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNuevaVentaMouseEntered
        btnNuevaVenta.setBackground(new Color(182, 193, 210));
    }//GEN-LAST:event_txtNuevaVentaMouseEntered

    private void txtNuevaVentaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNuevaVentaMouseExited
        btnNuevaVenta.setBackground(new Color(121, 159, 202));
    }//GEN-LAST:event_txtNuevaVentaMouseExited

    private void txtAbrirMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtAbrirMouseEntered
        btnAbrir.setBackground(new Color(182, 193, 210));
    }//GEN-LAST:event_txtAbrirMouseEntered

    private void txtAbrirMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtAbrirMouseExited
        btnAbrir.setBackground(new Color(121, 159, 202));
    }//GEN-LAST:event_txtAbrirMouseExited

    private void txtPagarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtPagarMouseEntered
        btnPagar.setBackground(new Color(182, 193, 210));
    }//GEN-LAST:event_txtPagarMouseEntered

    private void txtPagarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtPagarMouseExited
        btnPagar.setBackground(new Color(121, 159, 202));
    }//GEN-LAST:event_txtPagarMouseExited

    private void txtAbrirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtAbrirMouseClicked
        System.out.println("mesa #" + selecmesa.getClientProperty("mesa"));  
        NuevaVenta.setUsuario(usuario);
        NuevaVenta nuevaVenta = new NuevaVenta();
        nuevaVenta.setIdMesa((Integer) selecmesa.getClientProperty("mesa"));
        NuevaVenta.setVentaEnMesa(ventaEnMesa);
        nuevaVenta.VerificarVentaMesa();
//        nuevaVenta.setVisible(true);
        this.setVisible(false);
        nuevaVenta.verificarCodigo();
        
    }//GEN-LAST:event_txtAbrirMouseClicked

    private void txtNuevaVenta1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNuevaVenta1MouseEntered
        btnNuevaMesa.setBackground(new Color(182, 193, 210));
    }//GEN-LAST:event_txtNuevaVenta1MouseEntered

    private void txtNuevaVenta1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNuevaVenta1MouseExited
        btnNuevaMesa.setBackground(new Color(121, 159, 202));
    }//GEN-LAST:event_txtNuevaVenta1MouseExited

    private void txtNuevaVenta1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNuevaVenta1MouseClicked
        Mesa mesa = new Mesa();
        MesaDAO mesaDao = new MesaDAO();
        mesa.setEstado(true);
        mesaDao.isertarMesa(mesa);        
    }//GEN-LAST:event_txtNuevaVenta1MouseClicked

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

    private void txtPagarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtPagarMouseClicked
        for (VentaMesa ventaMesa : ventaEnMesa) {
            if (ventaMesa.getMesa().getIdMesa() == (Integer) selecmesa.getClientProperty("mesa")) {
                if (ventaMesa.getVenta() != null) {
                    Pagos pagos = new Pagos();
                    pagos.setVentaMesa(ventaMesa);
                    Pagos.setVentaEnMesa(ventaEnMesa);
                    pagos.mostrarVenta();
                    pagos.setVisible(true);
                    this.setVisible(false);
                    break;
                }
                else{
                    JOptionPane.showMessageDialog(null, "La mesa no tiene ninguna venta cargada");
                    break;
                }
            }
        }
    }//GEN-LAST:event_txtPagarMouseClicked

    private void txtVentasPanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtVentasPanelMouseClicked
        
    }//GEN-LAST:event_txtVentasPanelMouseClicked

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

    private void LogoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoMouseClicked
        Menu menu = new Menu();
        menu.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_LogoMouseClicked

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
            java.util.logging.Logger.getLogger(Mesas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Mesas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Mesas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Mesas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Mesas().setVisible(true);
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Logo;
    private javax.swing.JLabel UserIcon;
    private javax.swing.JPanel bgMesas;
    private java.awt.ScrollPane bloqueMesas;
    private javax.swing.JPanel btnAbrir;
    private javax.swing.JPanel btnEmpleadosPanel;
    private javax.swing.JPanel btnInventarioPanel;
    private javax.swing.JPanel btnMesasPanel;
    private javax.swing.JPanel btnNuevaMesa;
    private javax.swing.JPanel btnNuevaVenta;
    private javax.swing.JPanel btnPagar;
    private javax.swing.JPanel btnProductosPanel;
    private javax.swing.JPanel btnUsuariosPanel;
    private javax.swing.JPanel btnVentasPanel;
    private javax.swing.JPanel panelPrincipal;
    private javax.swing.JLabel txtAbrir;
    private javax.swing.JLabel txtEmpleadosPanel;
    private javax.swing.JLabel txtInventarioPanel;
    private javax.swing.JLabel txtMesasPanel;
    private javax.swing.JLabel txtNuevaVenta;
    private javax.swing.JLabel txtNuevaVenta1;
    private javax.swing.JLabel txtPagar;
    private javax.swing.JLabel txtProductosPanel;
    private javax.swing.JLabel txtUsuariosPanel;
    private javax.swing.JLabel txtVentasPanel;
    private javax.swing.JLabel userName;
    // End of variables declaration//GEN-END:variables
}
