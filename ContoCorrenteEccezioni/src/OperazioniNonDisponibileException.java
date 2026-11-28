public class OperazioniNonDisponibileException extends Exception{
        private String motivo;

        public OperazioniNonDisponibileException(String motivo) {
            this.motivo = motivo;
        }

        public String getMotivo() {
            return motivo;
        }

        @Override
        public String toString() {
            return "Operazione non valida: " + motivo;
        }
}
