package com.futmanager;

import com.futmanager.entity.CartaFUT;
import com.futmanager.entity.Equipo;
import com.futmanager.entity.Jugador;
import com.futmanager.repository.CartaFUTRepository;
import com.futmanager.repository.EquipoRepository;
import com.futmanager.repository.JugadorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("!test")
public class DataLoader implements CommandLineRunner {

    private final EquipoRepository equipoRepository;
    private final JugadorRepository jugadorRepository;
    private final CartaFUTRepository cartaFUTRepository;

    public DataLoader(EquipoRepository equipoRepository, JugadorRepository jugadorRepository,
                      CartaFUTRepository cartaFUTRepository) {
        this.equipoRepository = equipoRepository;
        this.jugadorRepository = jugadorRepository;
        this.cartaFUTRepository = cartaFUTRepository;
    }

    @Override
    public void run(String... args) {
        if (equipoRepository.count() > 0) {
            seedEquiposOficiales();
            return;
        }

        Equipo gala = equipoRepository.save(new Equipo(null, "Gala FC", "Liga Norte", "Espana", "Estadio Gala"));
        Equipo nova = equipoRepository.save(new Equipo(null, "Nova United", "Liga Sur", "Espana", "Nova Arena"));

        Jugador alex = jugadorRepository.save(new Jugador(null, "Alex Vega", "MC", 86, 88, 79, 90, 72, 84, gala));
        Jugador mario = jugadorRepository.save(new Jugador(null, "Mario Cruz", "DC", 82, 80, 86, 74, 45, 78, gala));
        Jugador nico = jugadorRepository.save(new Jugador(null, "Nico Soler", "EI", 89, 92, 84, 87, 50, 76, nova));
        jugadorRepository.save(new Jugador(null, "Dani Torres", "DFC", 78, 69, 48, 66, 84, 82, nova));

        crearCarta(alex, "Oro", "dorado", 86, "equilibrada");
        crearCarta(nico, "Especial", "azul", 89, "ofensiva");
        crearCarta(mario, "Oro", "dorado", 82, "finalizadora");
        seedEquiposOficiales();
    }

    private void seedEquiposOficiales() {
        seedEquipo(new EquipoSeed("Sevilla FC", "LaLiga", "Espana", "Ramon Sanchez-Pizjuan",
                38, 11, 10, 17, 42, 56, 43, 78, "4-2-3-1",
                List.of(
                        jugador("Odysseas Vlachodimos", "POR", 78, 72, 45, 63, 80, 52, 76, 32, "Grecia", "Derecho", 191, 13),
                        jugador("Jose Angel Carmona", "LD", 75, 78, 56, 69, 74, 73, 72, 24, "Espana", "Derecho", 183, 2),
                        jugador("Cesar Azpilicueta", "DFC", 79, 62, 55, 72, 82, 76, 68, 36, "Espana", "Derecho", 178, 3),
                        jugador("Tanguy Nianzou", "DFC", 76, 67, 43, 61, 78, 81, 62, 23, "Francia", "Derecho", 191, 5),
                        jugador("Gabriel Suazo", "LI", 77, 79, 58, 72, 75, 74, 76, 28, "Chile", "Izquierdo", 178, 12),
                        jugador("Nemanja Gudelj", "MCD", 80, 66, 70, 78, 80, 82, 74, 34, "Serbia", "Derecho", 187, 6),
                        jugador("Lucien Agoume", "MC", 78, 73, 62, 77, 76, 79, 75, 24, "Francia", "Derecho", 185, 18),
                        jugador("Ruben Vargas", "EI", 79, 84, 76, 75, 45, 67, 83, 27, "Suiza", "Derecho", 174, 11),
                        jugador("Chidera Ejuke", "ED", 78, 88, 72, 71, 39, 63, 86, 28, "Nigeria", "Derecho", 176, 21),
                        jugador("Isaac Romero", "DC", 77, 76, 78, 66, 42, 78, 74, 26, "Espana", "Izquierdo", 184, 7),
                        jugador("Akor Adams", "DC", 78, 82, 79, 62, 38, 84, 73, 26, "Nigeria", "Derecho", 190, 9)
                )));

        seedEquipo(new EquipoSeed("FC Barcelona", "LaLiga", "Espana", "Estadi Olimpic Lluis Companys",
                38, 30, 4, 4, 102, 43, 94, 86, "4-3-3",
                List.of(
                        jugador("Joan Garcia", "POR", 81, 77, 48, 70, 82, 54, 78, 25, "Espana", "Derecho", 191, 13),
                        jugador("Jules Kounde", "LD", 86, 84, 62, 78, 87, 80, 79, 27, "Francia", "Derecho", 180, 23),
                        jugador("Pau Cubarsi", "DFC", 83, 70, 50, 81, 85, 76, 75, 19, "Espana", "Derecho", 184, 5),
                        jugador("Ronald Araujo", "DFC", 86, 79, 55, 71, 88, 87, 72, 27, "Uruguay", "Derecho", 188, 4),
                        jugador("Alejandro Balde", "LI", 84, 91, 61, 78, 79, 73, 86, 22, "Espana", "Izquierdo", 175, 3),
                        jugador("Frenkie de Jong", "MC", 87, 82, 73, 90, 78, 78, 88, 29, "Paises Bajos", "Derecho", 181, 21),
                        jugador("Pedri", "MC", 88, 79, 78, 91, 72, 68, 90, 23, "Espana", "Derecho", 174, 8),
                        jugador("Gavi", "MC", 84, 82, 72, 84, 79, 78, 86, 21, "Espana", "Derecho", 173, 6),
                        jugador("Lamine Yamal", "ED", 90, 91, 86, 88, 42, 66, 92, 18, "Espana", "Izquierdo", 180, 10,
                                "https://commons.wikimedia.org/wiki/Special:FilePath/Lamine%20Yamal%20in%202025%20(cropped).jpg?width=512"),
                        jugador("Raphinha", "EI", 88, 89, 87, 84, 56, 76, 88, 29, "Brasil", "Izquierdo", 176, 11),
                        jugador("Robert Lewandowski", "DC", 87, 76, 90, 78, 44, 82, 82, 37, "Polonia", "Derecho", 185, 9)
                )));

        seedEquipo(new EquipoSeed("Real Betis Balompie", "LaLiga", "Espana", "Estadio Benito Villamarin",
                38, 16, 12, 10, 57, 46, 60, 82, "4-2-3-1",
                List.of(
                        jugador("Alvaro Valles", "POR", 80, 75, 45, 68, 81, 52, 77, 28, "Espana", "Derecho", 190, 1),
                        jugador("Hector Bellerin", "LD", 79, 86, 60, 73, 76, 70, 80, 31, "Espana", "Derecho", 178, 2),
                        jugador("Diego Llorente", "DFC", 80, 70, 55, 72, 82, 79, 69, 32, "Espana", "Derecho", 186, 3),
                        jugador("Natan", "DFC", 78, 72, 45, 65, 80, 81, 66, 25, "Brasil", "Izquierdo", 188, 4),
                        jugador("Junior Firpo", "LI", 79, 83, 62, 74, 75, 77, 80, 29, "Republica Dominicana", "Izquierdo", 184, 23),
                        jugador("Sofyan Amrabat", "MCD", 82, 72, 65, 80, 82, 84, 78, 29, "Marruecos", "Derecho", 185, 14),
                        jugador("Pablo Fornals", "MC", 81, 75, 77, 82, 66, 72, 82, 30, "Espana", "Derecho", 178, 8),
                        jugador("Isco", "MCO", 84, 70, 80, 87, 58, 68, 90, 34, "Espana", "Derecho", 176, 22),
                        jugador("Antony", "ED", 82, 86, 78, 79, 47, 67, 87, 26, "Brasil", "Izquierdo", 174, 7),
                        jugador("Ez Abde", "EI", 80, 88, 74, 72, 43, 65, 86, 24, "Marruecos", "Derecho", 177, 10),
                        jugador("Cucho Hernandez", "DC", 81, 82, 82, 71, 45, 79, 80, 27, "Colombia", "Derecho", 175, 19)
                )));

        seedEquipo(new EquipoSeed("Real Madrid CF", "LaLiga", "Espana", "Santiago Bernabeu",
                38, 27, 5, 6, 86, 44, 86, 88, "4-3-3",
                List.of(
                        jugador("Thibaut Courtois", "POR", 89, 84, 45, 72, 90, 58, 80, 34, "Belgica", "Izquierdo", 200, 1),
                        jugador("Trent Alexander-Arnold", "LD", 86, 79, 73, 91, 78, 73, 86, 27, "Inglaterra", "Derecho", 180, 12),
                        jugador("Eder Militao", "DFC", 86, 82, 55, 72, 88, 86, 72, 28, "Brasil", "Derecho", 186, 3),
                        jugador("Dean Huijsen", "DFC", 82, 72, 58, 76, 84, 82, 74, 21, "Espana", "Derecho", 197, 24),
                        jugador("Fran Garcia", "LI", 80, 88, 63, 76, 77, 72, 82, 26, "Espana", "Izquierdo", 169, 20),
                        jugador("Aurelien Tchouameni", "MCD", 86, 76, 72, 82, 86, 85, 80, 26, "Francia", "Derecho", 187, 14),
                        jugador("Federico Valverde", "MC", 89, 89, 83, 87, 84, 88, 86, 27, "Uruguay", "Derecho", 182, 8),
                        jugador("Jude Bellingham", "MCO", 90, 84, 87, 88, 80, 84, 90, 22, "Inglaterra", "Derecho", 186, 5,
                                "https://commons.wikimedia.org/wiki/Special:FilePath/Jude%20Bellingham%20Laureus%202024%20(cropped2).jpg?width=512"),
                        jugador("Vini Jr.", "EI", 90, 95, 86, 82, 40, 74, 92, 25, "Brasil", "Derecho", 176, 7,
                                "https://commons.wikimedia.org/wiki/Special:FilePath/Vinicius%20Junior%202018%201%20(cropped).jpg?width=512"),
                        jugador("Kylian Mbappe", "DC", 92, 97, 91, 84, 43, 80, 93, 27, "Francia", "Derecho", 178, 10,
                                "https://commons.wikimedia.org/wiki/Special:FilePath/Kylian%20Mbapp%C3%A91.jpg?width=512"),
                        jugador("Rodrygo", "ED", 87, 89, 85, 82, 45, 70, 90, 25, "Brasil", "Derecho", 174, 11)
                )));
    }

    private void seedEquipo(EquipoSeed seed) {
        Equipo equipo = equipoRepository.findByNombre(seed.nombre())
                .orElseGet(() -> equipoRepository.save(new Equipo(null, seed.nombre(), seed.liga(), seed.pais(), seed.estadio())));
        equipo.setPartidosJugados(seed.partidosJugados());
        equipo.setVictorias(seed.victorias());
        equipo.setEmpates(seed.empates());
        equipo.setDerrotas(seed.derrotas());
        equipo.setGolesFavor(seed.golesFavor());
        equipo.setGolesContra(seed.golesContra());
        equipo.setPuntos(seed.puntos());
        equipo.setValoracionMedia(seed.valoracionMedia());
        equipo.setFormacionRecomendada(seed.formacionRecomendada());
        equipoRepository.save(equipo);

        seed.jugadores().forEach(player -> {
            Jugador jugador = jugadorRepository.findByNombreAndEquipoId(player.nombre(), equipo.getId())
                    .orElseGet(Jugador::new);
            aplicarDatosJugador(jugador, player, equipo);
            Jugador guardado = jugadorRepository.save(jugador);
            crearCarta(guardado, player.media() >= 86 ? "Especial" : "Oro", player.media() >= 86 ? "azul" : "dorado",
                    player.media(), estiloPorPosicion(player.posicion()));
        });
    }

    private void aplicarDatosJugador(Jugador jugador, PlayerSeed player, Equipo equipo) {
        jugador.setNombre(player.nombre());
        jugador.setPosicion(player.posicion());
        jugador.setMedia(player.media());
        jugador.setRitmo(player.ritmo());
        jugador.setTiro(player.tiro());
        jugador.setPase(player.pase());
        jugador.setDefensa(player.defensa());
        jugador.setFisico(player.fisico());
        jugador.setEquipo(equipo);
        jugador.setRegate(player.regate());
        jugador.setEdad(player.edad());
        jugador.setNacionalidad(player.nacionalidad());
        jugador.setFotoUrl(player.fotoUrl());
        jugador.setPieDominante(player.pieDominante());
        jugador.setAlturaCm(player.alturaCm());
        jugador.setDorsal(player.dorsal());
    }

    private PlayerSeed jugador(String nombre, String posicion, int media, int ritmo, int tiro, int pase, int defensa,
                               int fisico, int regate, int edad, String nacionalidad, String pieDominante,
                               int alturaCm, int dorsal) {
        return jugador(nombre, posicion, media, ritmo, tiro, pase, defensa, fisico, regate, edad, nacionalidad,
                pieDominante, alturaCm, dorsal, null);
    }

    private PlayerSeed jugador(String nombre, String posicion, int media, int ritmo, int tiro, int pase, int defensa,
                               int fisico, int regate, int edad, String nacionalidad, String pieDominante,
                               int alturaCm, int dorsal, String fotoUrl) {
        return new PlayerSeed(nombre, posicion, media, ritmo, tiro, pase, defensa, fisico, regate, edad,
                nacionalidad, pieDominante, alturaCm, dorsal, fotoUrl);
    }

    private String estiloPorPosicion(String posicion) {
        if ("POR".equals(posicion)) {
            return "defensiva";
        }
        if (posicion.startsWith("D") || posicion.equals("LI") || posicion.equals("LD")) {
            return "defensiva";
        }
        if (posicion.equals("DC") || posicion.equals("EI") || posicion.equals("ED")) {
            return "ofensiva";
        }
        return "creadora";
    }

    private void crearCarta(Jugador jugador, String rareza, String colorVisual, int valoracion, String estiloCarta) {
        if (cartaFUTRepository.findFirstByJugadorIdOrderByValoracionDesc(jugador.getId()) != null) {
            return;
        }
        CartaFUT carta = new CartaFUT();
        carta.setJugador(jugador);
        carta.setRareza(rareza);
        carta.setColorVisual(colorVisual);
        carta.setValoracion(valoracion);
        carta.setEstiloCarta(estiloCarta);
        cartaFUTRepository.save(carta);
    }

    private record EquipoSeed(String nombre, String liga, String pais, String estadio, int partidosJugados,
                              int victorias, int empates, int derrotas, int golesFavor, int golesContra,
                              int puntos, int valoracionMedia, String formacionRecomendada,
                              List<PlayerSeed> jugadores) {
    }

    private record PlayerSeed(String nombre, String posicion, int media, int ritmo, int tiro, int pase, int defensa,
                              int fisico, int regate, int edad, String nacionalidad, String pieDominante,
                              int alturaCm, int dorsal, String fotoUrl) {
    }
}
