//Define o contrato básico que todos os carros e motos devem seguir
interface Carro {
    void acelerar();
}

interface Moto {
    void empinar();
}

//Define como criar famílias de produtos relacionados
interface FabricaVeiculos {
    Carro criarCarro(); // Método para criar um carro do estilo desta fábrica
    Moto criarMoto();   // Método para criar uma moto do mesmo estilo
}

//Implementam a fábrica abstrata criando produtos compatíveis
class FabricaEsportiva implements FabricaVeiculos {
    public Carro criarCarro() {
        return new CarroEsportivo();
    }

    public Moto criarMoto() {
        return new MotoEsportiva();
    }
}

class FabricaUtilitaria implements FabricaVeiculos {
    public Carro criarCarro() {
        return new CarroUtilitario();
    }

    public Moto criarMoto() {
        return new MotoUtilitaria();
    }
}

//Implementações específicas de cada tipo de veículo
class CarroEsportivo implements Carro {
    public void acelerar() {
        System.out.println("Carro esportivo acelerando rápido!"); // Ação diferente
    }
}

class MotoEsportiva implements Moto {
    public void empinar() {
        System.out.println("Moto esportiva empinando!");
    }
}

class CarroUtilitario implements Carro {
    public void acelerar() {
        System.out.println("Carro utilitário acelerando com carga!"); // Ação diferente
    }
}

class MotoUtilitaria implements Moto {
    public void empinar() {
        System.out.println("Moto utilitária tentando empinar com baú!");
    }
}

public class LojaVeiculos {
    public static void main(String[] args) {
        System.out.println(" *LOJA DE VEÍCULOS* \n");

        FabricaVeiculos fabrica = new FabricaEsportiva();

        Carro carro = fabrica.criarCarro();
        Moto moto = fabrica.criarMoto();

        System.out.println("Carro esportivo:");
        carro.acelerar();

        System.out.println("\nMoto esportiva:");
        moto.empinar();

        System.out.println("\n*Trocando para veículos utilitários*");
        fabrica = new FabricaUtilitaria();

        // Mesmo código, produtos diferentes
        carro = fabrica.criarCarro();
        moto = fabrica.criarMoto();

        System.out.println("\nCarro utilitário:");
        carro.acelerar();

        System.out.println("\nMoto utilitária:");
        moto.empinar();
    }
}