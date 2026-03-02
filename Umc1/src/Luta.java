import java.util.Random;

public class Luta {
    private Lutador desafiado;
    private Lutador desafiante;
    private int raunds;
    private boolean aprovada;
    
    
    
    public void marcarLuta(Lutador l1, Lutador l2){
        if (l1.getCategoria().equals(l2.getCategoria()) && !(l1 == l2)){
            this.setAprovada(true);
            this.setDesafiado(l1);
            this.setDesafiante(l2);
        }else{
            this.setAprovada(false);
            this.setDesafiado(null);
            this.setDesafiante(null);
                    
        }
        
    }
    
    public void lutar(){
               
        if (this.getAprovada()){
            desafiado.apresentar();
            desafiante.apresentar();
           Random random = new Random();
           
           int vencedor = random.nextInt(3); // 0 1 2
           
           switch (vencedor){
               case 0:
                   System.out.println("Empate");
                   this.desafiado.setEmpates(desafiado.getEmpates() + 1);
                   this.desafiante.setEmpates(desafiante.getEmpates() + 1);
                  break;
               case 1:
                   System.out.println("O vencedor é " + desafiado.getNome());
                   this.desafiado.setVitorias(desafiado.getVitorias() + 1);
                   this.desafiante.setDerrotas(desafiante.getDerrotas() + 1);
                   break;
               case 2:
                   System.out.println("O vencedor é " + desafiante.getNome());
                   this.desafiante.setVitorias(desafiante.getVitorias()+ 1);
                   this.desafiado.setDerrotas(desafiado.getDerrotas() + 1);
                   break;
           }
           
        }else{
            System.out.println("Luta não foi aprovada");
        }
        
    }
    
    
    
    
    
    

    public int getRaunds() {
        return raunds;
    }

    public void setRaunds(int raunds) {
        this.raunds = raunds;
    }

    public boolean getAprovada() {
        return aprovada;
    }

    public void setAprovada(boolean aprovada) {
        this.aprovada = aprovada;
    }
    
    
    
    
    
    
    //metodos especiais

    public Lutador getDesafiado() {
        return desafiado;
    }

    public void setDesafiado(Lutador desafiado) {
        this.desafiado = desafiado;
    }

    public Lutador getDesafiante() {
        return desafiante;
    }

    public void setDesafiante(Lutador desafiante) {
        this.desafiante = desafiante;
    }
    
    
    
    
    
    
    
}
