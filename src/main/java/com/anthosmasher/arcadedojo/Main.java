package com.anthosmasher.arcadedojo;

import javax.swing.*;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.*;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Properties;

public class Main extends JFrame {

    private final int width = 800;
    private final int height = 600;

    private final URL fontUrl = getClass().getResource("/fonts/ARCADE_N.TTF");
    private final URL arrowUrl = getClass().getResource("/images/arrow_down.png");
    private final URL appIconUrl = getClass().getResource("/images/appicon.png");
    private final URL arcadesUrl = getClass().getResource("/images/arcades.png");
    private Font appFont;
    private final ImageIcon arrow = new ImageIcon(arrowUrl);
    private final ImageIcon appIcon = new ImageIcon(appIconUrl);
    private final ImageIcon arcades = new ImageIcon(arcadesUrl);
    private static final List<Game> GAMES = List.of(
            new Game("Street Fighter II", "sf2", "fbneo"),
            new Game("Street Fighter II' Champion Edition", "sf2ce", "fbneo"),
            new Game("Street Fighter II' Hyper Fighting", "sf2hf", "fbneo"),
            new Game("Super Street Fighter II", "ssf2", "fbneo"),
            new Game("Super Street Fighter II Turbo", "ssf2t", "fbneo"),
            new Game("Hyper Street Fighter II", "hsf2", "fbneo"),
            new Game("Street Fighter Alpha", "sfa", "fbneo"),
            new Game("Street Fighter Alpha 2", "sfa2", "fbneo"),
            new Game("Street Fighter Alpha 2 Gold", "sfz2al", "fbneo"),
            new Game("Street Fighter Alpha 3", "sfa3", "fbneo"),
            new Game("Street Fighter Alpha 3 Upper", "sfz3ugd", "flycast"),
            new Game("Street Fighter III", "sfiii", "fbneo"),
            new Game("Street Fighter III 2nd Impact", "sfiii2", "fbneo"),
            new Game("Street Fighter III 3rd Strike", "sfiii3", "fbneo"),
            new Game("Final Fight", "ffight", "fbneo"),
            new Game("Super Gem Fighter Mini Mix", "sgemf", "fbneo"),
            new Game("X-Men Children of the Atom", "xmcota", "fbneo"),
            new Game("Marvel Super Heroes", "msh", "fbneo"),
            new Game("X-Men vs Street Fighter", "xmvsf", "fbneo"),
            new Game("Marvel Super Heroes vs Street Fighter", "mshvsf", "fbneo"),
            new Game("Marvel vs Capcom", "mvsc", "fbneo"),
            new Game("Marvel vs Capcom 2", "mvsc2", "flycast"),
            new Game("Capcom vs SNK", "capsnk", "flycast"),
            new Game("Capcom vs SNK 2", "cvs2", "flycast"),
            new Game("SNK vs Capcom : SVC Chaos", "svc", "fbneo"),
            new Game("Darkstalkers", "dstlk", "fbneo"),
            new Game("Night Warriors", "nwarr", "fbneo"),
            new Game("Vampire Savior", "vsav", "fbneo"),
            new Game("Cyberbots", "cybots", "fbneo"),
            new Game("Mega Man The Power Battle", "megaman", "fbneo"),
            new Game("Mega Man 2 : The Power Fighters", "megaman2", "fbneo"),
            new Game("Dungeons & Dragons : Tower of Doom", "ddtod", "fbneo"),
            new Game("Dungeons & Dragons : Shadow over Mystara", "ddsom", "fbneo"),
            new Game("Fatal Fury", "fatfury1", "fbneo"),
            new Game("Fatal Fury 2", "fatfury2", "fbneo"),
            new Game("Fatal Fury Special", "fatfursp", "fbneo"),
            new Game("Fatal Fury 3", "fatfury3", "fbneo"),
            new Game("Real Bout Fatal Fury", "rbff1", "fbneo"),
            new Game("Real Bout Fatal Fury Special", "rbffspec", "fbneo"),
            new Game("Real Bout Fatal Fury 2", "rbff2", "fbneo"),
            new Game("Art of Fighting", "aof", "fbneo"),
            new Game("Art of Fighting 2", "aof2", "fbneo"),
            new Game("Art of Fighting 3", "aof3", "fbneo"),
            new Game("The King of Fighters '94", "kof94", "fbneo"),
            new Game("The King of Fighters '95", "kof95", "fbneo"),
            new Game("The King of Fighters '96", "kof96", "fbneo"),
            new Game("The King of Fighters '97", "kof97", "fbneo"),
            new Game("The King of Fighters '98", "kof98", "fbneo"),
            new Game("The King of Fighters '99", "kof99", "fbneo"),
            new Game("The King of Fighters 2000", "kof2000", "fbneo"),
            new Game("The King of Fighters 2001", "kof2001", "fbneo"),
            new Game("The King of Fighters 2002", "kof2002", "fbneo"),
            new Game("The King of Fighters 2003", "kof2003", "fbneo"),
            new Game("Samurai Shodown", "samsho", "fbneo"),
            new Game("Samurai Shodown II", "samsho2", "fbneo"),
            new Game("Samurai Shodown III", "samsho3", "fbneo"),
            new Game("Samurai Shodown IV", "samsho4", "fbneo"),
            new Game("Samurai Shodown V", "samsho5", "fbneo"),
            new Game("Samurai Shodown V Special", "samsh5sp", "fbneo"),
            new Game("Garou : Mark of the Wolves", "garou", "fbneo"),
            new Game("Last Blade", "lastblad", "fbneo"),
            new Game("Last Blade 2", "lastbld2", "fbneo"),
            new Game("Metal Slug", "mslug", "fbneo"),
            new Game("Metal Slug 2", "mslug2", "fbneo"),
            new Game("Metal Slug X", "mslugx", "fbneo"),
            new Game("Metal Slug 3", "mslug3", "fbneo"),
            new Game("Metal Slug 4", "mslug4", "fbneo"),
            new Game("Metal Slug 5", "mslug5", "fbneo"),
            new Game("Asura Blade", "asurabld", "fbneo"),
            new Game("Asura Buster", "asurabus", "fbneo"),
            new Game("Mortal Kombat", "mk", "fbneo"),
            new Game("Mortal Kombat II", "mk2", "fbneo"),
            new Game("Mortal Kombat 3", "mk3", "fbneo"),
            new Game("Ultimate Mortal Kombat 3", "umk3", "fbneo"),
            new Game("Fist of the North Star", "fotns", "flycast"),
            new Game("Guilty Gear X", "ggx", "flycast"),
            new Game("Guilty Gear X ver. 1.5", "ggx15", "flycast"),
            new Game("Guilty Gear XX: The Midnight Carnival", "ggxx", "flycast"),
            new Game("Guilty Gear XX #Reload", "ggxxrl", "flycast"),
            new Game("Guilty Gear Isuka", "ggisuka", "flycast"),
            new Game("Guilty Gear XX Slash", "ggxxsla", "flycast"),
            new Game("Guilty Gear XX Accent Core", "ggxxac", "flycast"),
            new Game("Track & Field", "trackfld", "fbneo")
    );

    private final Path root = Paths.get("").toAbsolutePath();
    private final Path fbneo = root.resolve("fbneo/fbneo64.exe");
    private final Path flycast = root.resolve("flycast/flycast.exe");
    private final Path config = root.resolve("config.properties");
    private final Path roms = root.resolve("roms/");

    public Main() {
        setSize(width, height);
        setTitle("Arcade Dojo");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center the window
        setIconImage(appIcon.getImage());
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null); // absolute positioning
        panel.setBackground(Color.decode("#212121"));

        JLabel text = new JLabel("Select Game:");
        
        try {
            appFont = Font.createFont(Font.TRUETYPE_FONT, fontUrl.openStream());
        } catch (IOException | FontFormatException e) {
            throw new RuntimeException(e);
        }

        text.setFont(appFont.deriveFont(24f));
        text.setForeground(Color.WHITE);
        text.setBounds(256, 40, 300, 40);
        text.setVisible(true);

        List<Game> availableGames = getAvailableGames();
        final JComboBox<Game> gameSelector = new JComboBox<>(availableGames.toArray(new Game[0]));

        gameSelector.setFont(appFont.deriveFont(16f));
        gameSelector.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton b = new JButton(arrow);
                b.setFont(appFont.deriveFont(7f));
                b.setBackground(Color.decode("#404040"));
                b.setForeground(Color.WHITE);
                return b;
            }

            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
                g.setColor(Color.decode("#404040"));
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }
        });
        gameSelector.setRenderer(new SpecialRenderer());
        gameSelector.setBorder(BorderFactory.createEmptyBorder());
        gameSelector.setFocusable(false);
        gameSelector.setOpaque(false);
        gameSelector.setBackground(Color.decode("#404040"));
        gameSelector.setForeground(Color.WHITE);
        gameSelector.setBounds(40, 100, 700, 40);

        loadLastGame(gameSelector);

        gameSelector.setVisible(true);

        JButton launcher = new JButton("Launch game");
        launcher.setFont(appFont.deriveFont(15f));
        launcher.setFocusable(false);
        launcher.setBackground(Color.decode("#363636"));
        launcher.setForeground(Color.WHITE);
        launcher.setBounds(300, 160, 200, 60);
        launcher.addActionListener(e -> {
            Game selected = (Game) gameSelector.getSelectedItem();

            if (selected != null && canLaunch(selected)) {
                saveLastGame(selected);

                launchGame(selected.getRom(), selected.getEmulator());
            }
        });

        JLabel img = new JLabel(arcades);
        img.setBounds(18, 250, 750, 280);
        img.setVisible(true);

        panel.add(img);
        panel.add(text);
        panel.add(gameSelector);
        panel.add(launcher);

        add(panel);
        setVisible(true);
    }

    public void launchGame(String rom, String emulator) {
        Path romsPath = roms.resolve(emulator).resolve(rom + ".zip");

        if (!Files.exists(romsPath)) {
            JOptionPane.showMessageDialog(
                    this,
                    "ROM not found:\n" + romsPath,
                    "Launch Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        ProcessBuilder pb;

        if (emulator.equals("fbneo")) {
            pb = new ProcessBuilder(fbneo.toString(), rom);
        } else if (emulator.equals("flycast")) {
            pb = new ProcessBuilder(flycast.toString(), "-config window:fullscreen=yes", romsPath.toString());
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Unsupported emulator: " + emulator,
                    "Launch Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        pb.directory(root.toFile());

        try {
            pb.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private boolean canLaunch(Game game) {
        Path emulatorPath;

        if (game.getEmulator().equals("fbneo")) {
            emulatorPath = fbneo;
        } else if (game.getEmulator().equals("flycast")) {
            emulatorPath = flycast;
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Unsupported emulator: " + game.getEmulator(),
                    "Launch Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return false;
        }

        if (!Files.exists(emulatorPath)) {
            JOptionPane.showMessageDialog(
                    this,
                    game.getEmulator() + " not found.\nPlease check your " +
                            game.getEmulator() + " folder.",
                    "Launch Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return false;
        }

        return true;
    }

    private List<Game> getAvailableGames() {
        if (!Files.isDirectory(roms)) {
            JOptionPane.showMessageDialog(this,
                    "Roms folder not found.\n" + roms,
                    "Error", JOptionPane.ERROR_MESSAGE);
            return List.of();
        }

        return GAMES.stream().filter(game -> Files.exists(roms.resolve(game.getEmulator()).resolve(game.getRom() + ".zip"))).toList();
    }

    private void saveLastGame(Game game) {
        Properties props = new Properties();
        props.setProperty("lastRom", game.getRom());

        try (OutputStream out = Files.newOutputStream(config)){
            props.store(out, "Arcade Dojo Config");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void loadLastGame(JComboBox<Game> gameSelector) {
        if (!Files.exists(config)) return;

        Properties props = new Properties();

        try (InputStream in = Files.newInputStream(config)) {
            props.load(in);

            String lastRom = props.getProperty("lastRom");

            if (lastRom == null) return;

            for (int i = 0; i < gameSelector.getItemCount(); i++) {
                Game g = gameSelector.getItemAt(i);
                if (g.getRom().equals(lastRom)) {
                    gameSelector.setSelectedIndex(i);
                    break;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}