import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Player implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String name;
    private List<Pokemon> pokemons;
    private int score; 

    public Player(String name) {
        this.name = name;
        this.pokemons = new ArrayList<>();
        this.score = 0; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public List<Pokemon> getPokemons() { 
        return pokemons; 
    }
    
    public int getScore() { 
        return score;
    }
    
    // Method to update the score
    public void addScore(int points) {
        score += points;
    }

    // Method to catch a Pokémon
    public void catchPokemon(Pokemon pokemon, Pokeball pokeball) {
        if (pokeball.throwBall(pokemon)) {
            pokemons.add(pokemon);
            addScore(1000); 
            System.out.println(name + " caught a " + pokemon.getName() + "!");
        } else {
            System.out.println(name + " failed to catch the " + pokemon.getName() + ".");
        }
    }
    
    // Choose Pokémon
    public void choosePokemon(List<Pokemon> chosenPokemons) {
        pokemons.addAll(chosenPokemons);
    }
    
    // Display Pokémon
    public void displayPokemons() {
        System.out.println(name + "'s Pokémon:");
        for (Pokemon pokemon : pokemons) {
            System.out.println("- " + pokemon.getName() + " (" + pokemon.getRank() + " stars)");
        }
    }


		public boolean choosePokemon(Pokemon wildPokemon) {
			// TODO Auto-generated method stub
			return false;
		}

	}


