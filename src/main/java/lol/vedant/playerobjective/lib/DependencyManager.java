package lol.vedant.playerobjective.lib;

import lol.vedant.playerobjective.PlayerObjective;
import net.byteflux.libby.BukkitLibraryManager;
import net.byteflux.libby.Library;
import net.byteflux.libby.relocation.Relocation;

public class DependencyManager {

    private final PlayerObjective plugin;
    BukkitLibraryManager libraryManager;

    public DependencyManager(PlayerObjective plugin) {
        this.plugin = plugin;
        this.libraryManager = new BukkitLibraryManager(plugin);
    }

    public void installDependencies() {
        Library acf = Library.builder()
                .artifactId("acf-bukkit")
                .groupId("co{}aikar")
                .version("0.5.1-SNAPSHOT")
                .repository("https://repo.aikar.co/content/groups/aikar/")
                .relocate(Relocation.builder()
                        .pattern("co{}aikar{}acf-bukkit")
                        .relocatedPattern("lol{}vedant{}playerobjectives{}libs{}acf-bukkit")
                        .build())
                .build();

        Library xseries = Library.builder()
                .artifactId("XSeries")
                .groupId("com{}github{}cryptomorin")
                .version("13.1.0")
                .relocate(Relocation.builder()
                        .pattern("com{}github{}cryptomorin")
                        .relocatedPattern("lol{}vedant{}playerobjectives{}libs{}xseries")
                        .build()
                )
                .repository("https://repo1.maven.org/maven2/")
                .build();

        Library hikari = Library.builder()
                .artifactId("HikariCP")
                .groupId("com{}zaxxer")
                .version("6.2.1")
                .relocate(Relocation.builder()
                        .pattern("com{}zaxxer")
                        .relocatedPattern("lol{}vedant{}playerobjectives{}libs{}hikaricp")
                        .build()
                )
                .repository("https://repo1.maven.org/maven2/")
                .build();



        libraryManager.loadLibrary(acf);
        libraryManager.addMavenCentral();
        libraryManager.loadLibrary(xseries);
        libraryManager.loadLibrary(hikari);

    }
}
