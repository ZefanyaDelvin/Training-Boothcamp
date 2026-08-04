package MVC.model;

public class Karyawan {

        String name;
        String nip;

        public Karyawan() {
        }

        public Karyawan(String name, String nip) {
                this.name = name;
                this.nip = nip;
        }

        public String getName() {
                return name;
        }

        public void setName(String name) {
                this.name = name;
        }

        public String getNip() {
                return nip;
        }

        public void setNip(String nip) {
                this.nip = nip;
        }
}
