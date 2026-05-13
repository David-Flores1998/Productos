public static void main(String[] args) {

    Producto p1 = new Producto("Pantalla", 15000.00, 5);
    System.out.println("Antes del descuento");
    p1.mostrarInfo();
    System.out.println("Valor inventario: $" + p1.ValordeInventario());
    p1.Descuento();

    System.out.println("Después del descuento (10%)");
    p1.mostrarInfo();
    System.out.println("Valor inventario: $" + p1.ValordeInventario());
    if (p1.Disponibilidad()) {
        System.out.println("Disponibilidad: Si hay stock.");
    } else {
        System.out.println("Disponibilidad: No hay stock.");
    }

    Producto p2 = new Producto("Estereo", 800.00, 0);
    System.out.println("Producto 2");
    p2.mostrarInfo();

    if (p2.Disponibilidad()) {
        System.out.println("Disponibilidad: Si hay stock.");
    } else {
        System.out.println("Disponibilidad: No hay stock.");
    }


}
