class Personaje {
    private String nombre;
    private String secreto;
    private int vida;
    private String habilidad;

    public Personaje(String nombre, String secreto, int vida, String habilidad) {
        this.nombre = nombre;
        this.secreto = secreto;
        this.vida = vida;
        this.habilidad = habilidad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public String getHabilidad() {
        return habilidad;
    }

    public void modificarVida(int cambio) {
        if (vida + cambio >= 0) {
            this.vida += cambio;
        } else {
            this.vida = 0;
            System.out.println(nombre + " ha perdido toda su vida");
        }
    }

    public void actuar() {
        System.out.println(nombre + " realiza una acción genérica...");
    }

    public void usarHabilidad() {
        System.out.println(nombre + " usa su habilidad especial: " + habilidad);
    }

    public void atacar(Personaje enemigo, int daño) {
        System.out.println(nombre + " ataca a " + enemigo.getNombre() + " causando " + daño + " de daño");
        enemigo.modificarVida(-daño);
        System.out.println(enemigo.getNombre() + " ahora tiene " + enemigo.getVida() + " de vida");
    }
}

class Guerrero extends Personaje {
    public Guerrero(String nombre, String secreto, int vida, String habilidad) {
        super(nombre, secreto, vida, habilidad);
    }

    @Override
    public void actuar() {
        System.out.println(getNombre() + " ataca con su espada con gran fuerza");
    }
}

class Mago extends Personaje {
    public Mago(String nombre, String secreto, int vida, String habilidad) {
        super(nombre, secreto, vida, habilidad);
    }

    @Override
    public void actuar() {
        System.out.println(getNombre() + " lanza un poderoso hechizo");
    }
}

class Explorador extends Personaje {
    public Explorador(String nombre, String secreto, int vida, String habilidad) {
        super(nombre, secreto, vida, habilidad);
    }

    @Override
    public void actuar() {
        System.out.println(getNombre() + " se mueve sigilosamente por el bosque");
    }
}

class Hechicero extends Personaje {
    public Hechicero(String nombre, String secreto, int vida, String habilidad) {
        super(nombre, secreto, vida, habilidad);
    }

    @Override
    public void actuar() {
        System.out.println(getNombre() + " manipula las sombras con magia oscura");
    }
}

public class Reino {
    public static void main(String[] args) {
        Personaje guerrero = new Guerrero("Arthas", "Teme la oscuridad en su interior", 100, "Golpe devastador");
        Personaje mago = new Mago("Merlín", "Posee un grimorio prohibido", 80, "Rayo de fuego");
        Personaje explorador = new Explorador("Lara", "Conoce la entrada secreta al castillo", 90, "Flecha envenenada");
        Personaje hechicero = new Hechicero("Morgana", "Vendió su alma a un demonio", 70, "Llamas infernales");

        guerrero.actuar();
        mago.actuar();
        explorador.actuar();
        hechicero.actuar();

        guerrero.usarHabilidad();
        mago.usarHabilidad();
        explorador.usarHabilidad();
        hechicero.usarHabilidad();

        System.out.println("\n--- Combate ---");
        guerrero.atacar(mago, 20);
        mago.atacar(guerrero, 15);
        hechicero.atacar(explorador, 25);
        explorador.atacar(hechicero, 30);
    }
}