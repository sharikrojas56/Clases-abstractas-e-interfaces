
package redsocial;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class Facebook extends RedSocial implements Publicacion {
    
    
    
    // Contructor con parametros     
    public Facebook(String usuario, LocalDate fechaCreacion) {        
        this.usuario = usuario;         
        this.fechaCreacion= fechaCreacion;     
    }
    //Constructor sin parametros
    public Facebook(){
        this.usuario= "Facebook";
        this.fechaCreacion=LocalDate.of(2025,11,22);
    }
    // Constructor copia
    public Facebook(Facebook facebook){
        this.usuario= facebook.usuario;
        this.fechaCreacion=facebook.fechaCreacion;
    }
    

    @Override
    void iniciarSesion() {
        System.out.println("Se inició sesión en Facebook");
    }

    @Override
    public void publicarFotos() {
        System.out.println("Se publico las fotos");
    }

    @Override
    public void publicarHistoria() {
        System.out.println("Se publico la historia");
        
    }
    
    public  void  finalize() throws  Throwable{ 
    System.out.println("El objeto ha sido destruido"); 
    }
    
    
}

class main{
    public static void main(String[] args){
        Facebook facebook = new Facebook("sharik", LocalDate.of(2025, 2, 11));

        facebook.iniciarSesion();
        facebook.publicarFotos();
        facebook.publicarHistoria();
        
    }   
}
