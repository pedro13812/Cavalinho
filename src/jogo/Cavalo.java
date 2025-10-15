package jogo;

public class Cavalo {
    
    private String nome;
    private int sorte;

 public Cavalo (String nome, int sorte) {
      this.nome = nome;
      this.sorte = sorte;
  }
      public String getNome() {
        return nome;
       }

      public int getSorte () {
        return sorte;
      }
    public String getDescricao() {
        return nome + "(Sorte: "+ sorte +")";
    }

@  Override
public String toString () {
    return getDescricao();
  }
}