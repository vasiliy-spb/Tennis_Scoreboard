package dev.chearcode.util;

import dev.chearcode.entity.Match;
import dev.chearcode.entity.Player;
import dev.chearcode.repository.MatchRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

public class TestDataInitializer {
    private static final ThreadLocalRandom RANDOM = ThreadLocalRandom.current();
    private final MatchRepository matchRepository;

    public TestDataInitializer(MatchRepository matchRepository) {
        this.matchRepository = matchRepository;
    }

    public void initialize(int matchCount, NameSet nameSet) {
        List<Player> players = createPlayers(nameSet);

        createMatches(matchCount, players);
    }

    private List<Player> createPlayers(NameSet nameSet) {
        List<Player> players = new ArrayList<>();
        for (String name : nameSet.names()) {
            players.add(new Player(name));
        }
        return players;
    }

    private void createMatches(int matchCount, List<Player> players) {
        for (int i = 0; i < matchCount; i++) {
            Match match = createMatch(players);
            matchRepository.save(match);
        }
    }

    private Match createMatch(List<Player> players) {
        int totalPlayers = players.size();

        int firstIndex = RANDOM.nextInt(totalPlayers);
        int secondIndex = RANDOM.nextInt(totalPlayers);

        while (firstIndex == secondIndex) {
            secondIndex = RANDOM.nextInt(totalPlayers);
        }

        Player firstPlayer = players.get(firstIndex);
        Player secondPlayer = players.get(secondIndex);

        Player winner = RANDOM.nextBoolean() ? firstPlayer : secondPlayer;

        return new Match(firstPlayer, secondPlayer, winner);
    }

    public enum NameSet {
        REAL(Set.of(
                // top tennis players
                "Roger Federer", "Rafael Nadal", "Novak Djokovic", "Andy Murray", "Stan Wawrinka",
                "Daniil Medvedev", "Alexander Zverev", "Stefanos Tsitsipas", "Carlos Alcaraz", "Jannik Sinner",
                "Serena Williams", "Venus Williams", "Maria Sharapova", "Simona Halep", "Naomi Osaka",
                "Iga Swiatek", "Aryna Sabalenka", "Coco Gauff", "Emma Raducanu", "Bianca Andreescu",

                // legends of tennis
                "Bjorn Borg", "John McEnroe", "Jimmy Connors", "Pete Sampras", "Andre Agassi",
                "Martina Navratilova", "Chris Evert", "Steffi Graf", "Monica Seles", "Justine Henin",

                // modern players
                "Casper Ruud", "Andrey Rublev", "Felix Auger-Aliassime", "Hubert Hurkacz", "Taylor Fritz",
                "Holger Rune", "Ben Shelton", "Sebastian Korda", "Frances Tiafoe", "Tommy Paul",
                "Barbora Krejcikova", "Elena Rybakina", "Ons Jabeur", "Jessica Pegula", "Beatriz Haddad Maia",
                "Daria Kasatkina", "Liudmila Samsonova", "Veronika Kudermetova", "Ekaterina Alexandrova", "Anastasia Pavlyuchenkova"
        )),
        COMICS(Set.of(
                // Marvel
                "Spider-Man", "Iron Man", "Captain America", "Thor", "Hulk", "Black Widow", "Hawkeye", "Wolverine", "Deadpool", "Magneto",
                "Professor X", "Storm", "Jean Grey", "Cyclops", "Gambit", "Rogue", "Daredevil", "Doctor Strange", "Black Panther", "Captain Marvel",
                "Loki", "Thanos", "Venom", "Carnage", "Green Goblin", "Doctor Doom", "Red Skull", "Ultron", "Vision", "Scarlet Witch",
                "Ant-Man", "Wasp", "Star-Lord", "Gamora", "Drax", "Rocket Raccoon", "Groot", "Nebula", "Mantis", "Yondu",
                "Moon Knight", "Blade", "Ghost Rider", "Silver Surfer", "Galactus", "Nick Fury", "Maria Hill", "Phil Coulson", "Agent 13", "Shuri",

                // DC
                "Superman", "Batman", "Wonder Woman", "The Flash", "Aquaman", "Green Lantern", "Martian Manhunter", "Cyborg", "Shazam", "Green Arrow",
                "Black Canary", "Supergirl", "Batgirl", "Nightwing", "Robin", "Red Hood", "Catwoman", "Poison Ivy", "Harley Quinn", "Joker",
                "Lex Luthor", "Darkseid", "Doomsday", "Bane", "Two-Face", "Riddler", "Penguin", "Mr. Freeze", "Scarecrow", "Ra's al Ghul",
                "Deathstroke", "Reverse-Flash", "Captain Cold", "Heat Wave", "Gorilla Grodd", "Brainiac", "Sinestro", "Black Adam", "Zatanna", "John Constantine",
                "Swamp Thing", "Blue Beetle", "Booster Gold", "Firestorm", "Hawkman", "Hawkgirl", "Vixen", "Static Shock", "Raven", "Beast Boy"
        ));
        private final Set<String> names;

        NameSet(Set<String> names) {
            this.names = names;
        }

        private Set<String> names() {
            return this.names;
        }
    }
}
