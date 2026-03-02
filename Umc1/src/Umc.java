public class Umc {
    public static void main(String[] args) throws Exception {
       


        Lutador[] l = new Lutador[5];
      
      l[0] = new Lutador("Pretty Boy" ,"França", 31, 1.75f, 68.9f, 11, 3, 1);
        
        
      l[1] = new Lutador("Putscript" ,"Brasil", 29, 1.68f, 57.8f, 14, 2, 3);
     
      
      l[2] = new Lutador("Snapshadow" ,"EUA", 35, 1.65f, 80.9f, 12, 2, 1);
      
      
      l[3] = new Lutador("Dead Code" ,"Australia", 28, 1.93f, 81.6f, 13, 0, 2);
      
      
      
      
    
      
      
      
      
      
      
      Luta umc01 = new Luta();
      
      umc01.marcarLuta(l[0], l[1]);
      
      umc01.lutar();
      
      
      
      
      l[0].status();
      
    }
}
