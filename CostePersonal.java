public class CostePersonal {

    private static final int COSTE_HORA_EXTRA = 20;
 
	static float costeDelPersonal(Trabajador[] trabajadores) {
		float costeFinal = 0;
		for (Trabajador trabajador : trabajadores) {
            costeFinal += calcularCosteTrabajador(trabajador);
        }
        return costeFinal;
    }

    private static float calcularCosteTrabajador(Trabajador trabajador) {
        if (esDirectivo(trabajador)) {
            return trabajador.getNomina();
        } 
        return trabajador.getNomina() + (trabajador.getHorasExtras() * COSTE_HORA_EXTRA);
	}

    private static boolean esDirectivo(Trabajador trabajador) {
        return trabajador.getTipoTrabajador() == Trabajador.DIRECTOR 
            || trabajador.getTipoTrabajador() == Trabajador.SUBDIRECTOR;
    }
}