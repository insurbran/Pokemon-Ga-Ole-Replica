import java.io.*;
import java.util.*;

public class Game {
    private List<Pokemon> allPokemons;
    private Player player;
    private Scanner scanner = new Scanner(System.in);

    public Game() {
        this.allPokemons = generatePokemons();
    }

    private List<Pokemon> choosePokemons1(List<Pokemon> pokemons, int count) {
        List<Pokemon> chosenPokemons = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            try {
                System.out.print("Enter the number of the Pokémon you choose: ");
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice < 1 || choice > 3) {
                    throw new IllegalArgumentException("Please enter a number between 1 and 3.");
                }
                chosenPokemons.add(pokemons.get(choice - 1));
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                i--; // Decrement i to repeat the input prompt for the same index
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                i--; // Decrement i to repeat the input prompt for the same index
            }
        }
        return chosenPokemons;
    }

    public void startGame() {
        System.out.println("Welcome to Pokemon Ga Ole!");
        System.out.print("Enter your name: ");
        String playerName = scanner.nextLine();
        player = new Player(playerName);

        System.out.println("\nWelcome " + playerName + "! Let's start the game.\n");
        List<Pokemon> initialPokemons = getRandomPokemons(3);
        System.out.println("You have been given the following 3 Pokémon:");
        displayPokemons(initialPokemons);

        System.out.println("\nChoose 2 Pokémon to start with:");
        List<Pokemon> chosenPokemons = null;
        try {
            chosenPokemons = choosePokemons1(initialPokemons, 2);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return; // Exit the game if initial selection fails
        }
        player.choosePokemon(chosenPokemons);

        while (true) {
            System.out.println("\nDo you want to view your Pokémons? (yes/no)"); 
            String viewChoice = scanner.nextLine().toLowerCase(); // Convert to lower case for case insensitivity
            if (viewChoice.equals("yes")) {
                player.displayPokemons();
            } else if (viewChoice.equals("no")) {
                break;
            } else {
                System.out.println("Please enter 'yes' or 'no'.");
            }
        }

        String response;
        do {
            System.out.println("\nDo you want to catch Pokémon? (yes/no)");
            response = scanner.nextLine().toLowerCase(); // Convert to lower case for case insensitivity

            if (response.equals("yes")) {
                Pokemon wildPokemon = getRandomPokemon();
                System.out.println("\nA wild " + wildPokemon.getName() + " appeared!");

                Battle battle = new Battle(wildPokemon, chosenPokemons, scanner);
                if (battle.start()) {
                    player.addScore(500); // Add score for winning a battle
                    System.out.println("\nThe Pokémon escaped.");
                }

                Pokeball randomBall = getRandomPokeball();
                System.out.println("You are using a " + randomBall.getClass().getSimpleName() + " to catch the Pokémon.");
                player.catchPokemon(wildPokemon, randomBall);

                System.out.println("\nCurrent Score: " + player.getScore() + "\n");
            } else if (!response.equals("no")) {
                System.out.println("Please enter 'yes' or 'no'.");
            }
        } while (!response.equals("no"));

        saveGame();
        saveScore(); // Save the score when the game ends
        System.out.println("\nFinal Score: " + player.getScore());
        System.out.println("Game saved. Thanks for playing!");
    }

    @SuppressWarnings("unused")
    private Pokemon chooseNonFaintedPokemon() {
        Pokemon chosenPokemon = null;
        while (chosenPokemon == null || chosenPokemon.isFainted()) {
            System.out.print("Choose a Pokémon that is not fainted: ");
            String chosenName = scanner.nextLine();
            for (Pokemon pokemon : player.getPokemons()) {
                if (pokemon.getName().equalsIgnoreCase(chosenName) && !pokemon.isFainted()) {
                    chosenPokemon = pokemon;
                    break;
                }
            }
            if (chosenPokemon == null || chosenPokemon.isFainted()) {
                System.out.println("The chosen Pokémon is fainted or not found. Please choose another.");
            }
        }
        return chosenPokemon;
    }

    private List<Pokemon> generatePokemons() {
        List<Pokemon> pokemons = new ArrayList<>();
        // Example Pokémon data (names and attributes should be adjusted as needed)
        String[] names = {"Bulbasaur", "Ivysaur", "Venusaur", "Charmander", "Charmeleon", "Charizard", "Squirtle", "Wartortle", "Blastoise", "Caterpie",
                          "Metapod", "Butterfree", "Weedle", "Kakuna", "Beedrill", "Pidgey", "Pidgeotto", "Pidgeot", "Rattata", "Raticate",
                          "Spearow", "Fearow", "Ekans", "Arbok", "Pikachu", "Raichu", "Sandshrew", "Sandslash", "Nidoran♀", "Nidorina",
                          "Nidoqueen", "Nidoran♂", "Nidorino", "Nidoking", "Clefairy", "Clefable", "Vulpix", "Ninetales", "Jigglypuff", "Wigglytuff",
                          "Zubat", "Golbat", "Oddish", "Gloom", "Vileplume", "Paras", "Parasect", "Venonat", "Venomoth", "Diglett",
                          "Dugtrio", "Meowth", "Persian", "Psyduck", "Golduck", "Mankey", "Primeape", "Growlithe", "Arcanine", "Poliwag"};

        String[] types = {"Grass", "Fire", "Water", "Bug", "Flying", "Normal", "Poison", "Electric", "Ground", "Fairy", "Rock", "Psychic", "Ghost", "Ice", "Dragon"};
        String[] moves = {"Tackle", "Vine Whip", "Flamethrower", "Water Gun", "Thunder Shock", "Quick Attack", "Hyper Beam", "Ice Beam", "Dragon Rage", "Solar Beam"};

        Random rand = new Random();
        for (String name : names) {
            int rank = getRandomRank();
            String type = types[rand.nextInt(types.length)];
            String move = moves[rand.nextInt(moves.length)];
            int hp = rand.nextInt(100) + 20;
            int attack = rand.nextInt(50) + 10;
            int defense = rand.nextInt(50) + 1;
            int speed = rand.nextInt(50) + 1;
            pokemons.add(new Pokemon(name, rank, type, hp, attack, defense, speed, move));
        }
        return pokemons;
    }

    private int getRandomRank() {
        int chance = new Random().nextInt(100);
        if (chance < 40) return 1;
        if (chance < 70) return 2;
        if (chance < 90) return 3;
        if (chance < 97) return 4;
        return 5;
    }

    private List<Pokemon> getRandomPokemons(int count) {
        List<Pokemon> selectedPokemons = new ArrayList<>();
        Random rand = new Random();
        for (int i = 0; i < count; i++) {
            selectedPokemons.add(allPokemons.get(rand.nextInt(allPokemons.size())));
        }
        return selectedPokemons;
    	}

    private Pokemon getRandomPokemon() {
        return allPokemons.get(new Random().nextInt(allPokemons.size()));
    }

    private Pokeball getRandomPokeball() {
        int chance = new Random().nextInt(100);
        if (chance < 60) {
            return new Pokeball(0.1f);
        } else if (chance < 85) {
            return new GreatBall();
        } else if (chance < 99) {
            return new UltraBall();
        } else {
            return new MasterBall();
        }
    }

    private void displayPokemons(List<Pokemon> pokemons) {
        for (int i = 0; i < pokemons.size(); i++) {
            Pokemon pokemon = pokemons.get(i);
            System.out.println((i + 1) + ". " + pokemon.getName() + " (" + pokemon.getRank() + " stars)");
        }
    }

    private void saveGame() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("gameData.dat"))) {
            oos.writeObject(player);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadGame() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("gameData.dat"))) {
            player = (Player) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void saveScore() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("score.txt"))) {
            writer.write("Player: " + player.getName() + "\n");
            writer.write("Score: " + player.getScore() + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
