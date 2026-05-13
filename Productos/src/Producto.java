public class Producto {
    String nombre;
    double precio;
    int stock;
    public Producto(  String nombre,double precio,int stock){
        this.nombre=nombre;
        this.precio=precio;
        this.stock=stock;
    }
    public void mostrarInfo(){
        System.out.println("Producto:" + nombre);
        System.out.println("Precio:" + precio);
        System.out.println("Stock:" + stock);
    }
    public double ValordeInventario(){
        return stock*precio;
    }
    public double Descuento(){
        return precio=precio-(precio*.10);
    }
    public boolean Disponibilidad() {
        return stock > 0;
    }


}
