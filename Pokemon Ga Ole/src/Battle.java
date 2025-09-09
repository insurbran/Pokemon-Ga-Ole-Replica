import java.util.List;
import java.util.Scanner;

public class Battle {
    private Pokemon wildPokemon;
    private List<Pokemon> playerPokemons;
    private Scanner scanner;

    public Battle(Pokemon wildPokemon, List<Pokemon> playerPokemons, Scanner scanner) {
        this.wildPokemon = wildPokemon;
        this.playerPokemons = playerPokemons;
        this.scanner = scanner;
    }

    public boolean start() {
        System.out.println("\nStarting battle with wild " + wildPokemon.getName() + "...");
        Pokemon playerPokemon = choosePokemon();

        boolean playerLost = false;

        while (wildPokemon.getHp() > 0 && !playerLost) {
            if (playerPokemon.getHp() > 0) {
                // Player's turn
                System.out.println("\n" + playerPokemon.getName() + " is attacking.");
                System.out.println("Choose an attack for " + playerPokemon.getName() + ":");
                System.out.println("1. " + playerPokemon.getMove());
                int attackChoice = scanner.nextInt();
                scanner.nextLine();

                if (attackChoice == 1) {
                    playerPokemon.attack(wildPokemon);
                    System.out.println("\n" + playerPokemon.getName() + " used " + playerPokemon.getMove() + " on " + wildPokemon.getName() + ".");
                }

                System.out.println("\nWild " + wildPokemon.getName() + " HP: " + wildPokemon.getHp());

                // Check if wild Pokémon fainted
                if (wildPokemon.getHp() <= 0) {
                    break;
                }

                // Wild Pokémon's turn
                System.out.println("\nWild " + wildPokemon.getName() + " is attacking.");
                if (!playerPokemon.attemptCounterattack(wildPokemon)) {
                    wildPokemon.attack(playerPokemon);
                    System.out.println(playerPokemon.getName() + " HP: " + playerPokemon.getHp());
                }

                // Check if player's Pokémon fainted
                if (playerPokemon.getHp() <= 0) {
                    System.out.println("\n" + playerPokemon.getName() + " fainted!");

                    // Check if all player’s Pokémon have fainted
                    playerLost = playerPokemons.stream().allMatch(p -> p.getHp() <= 0);

                    if (!playerLost) {
                        System.out.println("\nChoose another Pokémon to continue the battle:");
                        playerPokemon = choosePokemon();
                    }
                }
            }
        }

        if (playerLost) {
            System.out.println("\nAll your Pokémon fainted! You lost the battle.");
            revivePokemons();
            return false;
        } else {
            System.out.println("\nYou won the battle!");
            return true;
        }
    }

    private Pokemon choosePokemon() {
        System.out.println("\nYour Pokémon:");
        displayPokemons(playerPokemons);
        System.out.print("Select which Pokémon you want to use: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        return playerPokemons.get(choice - 1);
    }

    private void displayPokemons(List<Pokemon> pokemons) {
        for (int i = 0; i < pokemons.size(); i++) {
            Pokemon pokemon = pokemons.get(i);
            System.out.println((i + 1) + ". " + pokemon.getName() + " (" + pokemon.getRank() + " stars, " + pokemon.getHp() + " HP)");
        }
    }

    private void revivePokemons() {
        for (Pokemon pokemon : playerPokemons) {
            pokemon.setHp(pokemon.getMaxHp());
        }
        System.out.println("\nAll your Pokémon have been revived.");
    }
}
