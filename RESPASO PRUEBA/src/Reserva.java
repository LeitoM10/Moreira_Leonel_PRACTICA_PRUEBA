class Reserva {
    private String nombreHuesped;
    private Habitacion habitacion;
    private double serviciosAdicionales;

    public Reserva(String nombreHuesped, Habitacion habitacion, double serviciosAdicionales) {
        this.nombreHuesped = nombreHuesped;
        this.habitacion = habitacion;
        this.serviciosAdicionales = serviciosAdicionales;
    }

    public double calcularSubtotal() {
        return habitacion.calcularHospedaje();
    }
    
    public double calcularDescuento() {
        if (habitacion.getNumeroNoches() > 5) {
            return calcularSubtotal() * 0.10;
        }
        return 0;
    }

    public double calcularDescuento(double extra) {
        return calcularSubtotal() * extra;
    }

    public double calcularIVA() {
        return (calcularSubtotal() - calcularDescuento()) * 0.15;
    }

    public double calcularTotal() {
        return calcularSubtotal() - calcularDescuento() + calcularIVA() + serviciosAdicionales;
    }

    public void generarFactura() {
        System.out.println("\n===== FACTURA =====");
        System.out.println("Huésped: " + nombreHuesped);
        habitacion.mostrarDetalle();
        System.out.println("Subtotal: $" + calcularSubtotal());
        System.out.println("Descuento: $" + calcularDescuento());
        System.out.println("IVA: $" + calcularIVA());
        System.out.println("Servicios: $" + serviciosAdicionales);
        System.out.println("TOTAL: $" + calcularTotal());
    }
}