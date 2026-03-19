
public class Persona {
 
    private String nombre;
    private int    edad;
    private double sueldo;
    private String documento;   
    private char   sexo;       
    public Persona(String nombre, int edad, double sueldo, String documento, char sexo) {
        this.nombre    = nombre;
        this.edad      = edad;
        this.sueldo    = sueldo;
        this.documento = documento;
        this.sexo      = sexo;
    }
    public String getNombre()    { return nombre;    }
    public int    getEdad()      { return edad;      }
    public double getSueldo()    { return sueldo;    }
    public String getDocumento() { return documento; }
    public char   getSexo()      { return sexo;      }
    public void setNombre(String nombre)       { this.nombre    = nombre;    }
    public void setEdad(int edad)              { this.edad      = edad;      }
    public void setSueldo(double sueldo)       { this.sueldo    = sueldo;    }
    public void setDocumento(String documento) { this.documento = documento; }
    public void setSexo(char sexo)             { this.sexo      = sexo;      }
    @Override
    public String toString() {
        return String.format(
            "  Documento : %s%n" +
            "  Nombre    : %s%n" +
            "  Edad      : %d años%n" +
            "  Sueldo    : $%.2f%n" +
            "  Sexo      : %s",
            documento, nombre, edad, sueldo,
            (sexo == 'M' || sexo == 'm') ? "Masculino" : "Femenino"
        );
    }
}
    
