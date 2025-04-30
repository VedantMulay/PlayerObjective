package lol.vedant.playerobjective.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import lol.vedant.playerobjective.PlayerObjective;
import lol.vedant.playerobjective.config.MainConfig;
import lol.vedant.playerobjective.objective.Objective;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@SuppressWarnings("ALL")
public class MySQL implements Database {

    private HikariDataSource dataSource;
    private final String host;
    private final String database;
    private final String user;
    private final String pass;
    private final int port;
    private final boolean ssl;
    private final boolean certificateVerification;
    private final int poolSize;
    private final int maxLifetime;
    private MainConfig config;
    private PlayerObjective plugin;

    public MySQL(PlayerObjective plugin) {
        this.plugin = plugin;
        this.config = null;
        this.host = config.getString("database.host");
        this.database = config.getString("database.database");
        this.user = config.getString("database.user");
        this.pass = config.getString("database.pass");
        this.port = config.getInt("database.port");
        this.ssl = config.getBoolean("database.ssl");
        this.certificateVerification = config.getBoolean("database.verify-certificate");
        this.poolSize = config.getInt("database.pool-size");
        this.maxLifetime = config.getInt("database.max-lifetime");
        connect();
    }

    public void connect() {
        HikariConfig hikariConfig = new HikariConfig();

        hikariConfig.setPoolName("PlayerObjective-Pool");

        hikariConfig.setMaximumPoolSize(poolSize);
        hikariConfig.setMaxLifetime(maxLifetime * 1000L);

        hikariConfig.setJdbcUrl("jdbc:mysql://" + host + ":" + port + "/" + database);

        hikariConfig.setUsername(user);
        hikariConfig.setPassword(pass);

        hikariConfig.addDataSourceProperty("useSSL", String.valueOf(ssl));
        if (!certificateVerification) {
            hikariConfig.addDataSourceProperty("verifyServerCertificate", String.valueOf(false));
        }

        hikariConfig.addDataSourceProperty("characterEncoding", "utf8");
        hikariConfig.addDataSourceProperty("encoding", "UTF-8");
        hikariConfig.addDataSourceProperty("useUnicode", "true");

        hikariConfig.addDataSourceProperty("rewriteBatchedStatements", "true");
        hikariConfig.addDataSourceProperty("jdbcCompliantTruncation", "false");

        hikariConfig.addDataSourceProperty("cachePrepStmts", "true");
        hikariConfig.addDataSourceProperty("prepStmtCacheSize", "275");
        hikariConfig.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");

        // Recover if connection gets interrupted
        hikariConfig.addDataSourceProperty("socketTimeout", String.valueOf(TimeUnit.SECONDS.toMillis(30)));

        dataSource = new HikariDataSource(hikariConfig);

        try {
            dataSource.getConnection();
        } catch (SQLException e) {
            plugin.getLogger().severe("Could not connect to MySQL Database. Please check your credentials.");
            e.printStackTrace();
        }
    }

    @Override
    public void init() {
        String sql = "CREATE TABLE user_data (" +
                " userId INTEGER PRIMARY KEY AUTO_INCREMENT," +
                " name VARCHAR(255) NOT NULL," +
                " uuid VARCHAR(36) NOT NULL UNIQUE," +
                " objective_data JSON," +
                " completed_objectives JSON" +
                ");";

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean exists(UUID uuid) {
        String sql = "SELECT * FROM user_data WHERE uuid = ?";

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, uuid.toString());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public void saveData(UUID uuid, Objective objective) {
        String sql = "INSERT INTO user_data (objective_data) VALUES (?) WHERE uuid = ?";
        String json = DataSerializer.getJson(objective);

        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, json);
            ps.setString(2, uuid.toString());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Objective getData(UUID uuid) {
        String sql = "SELECT * FROM user_data WHERE uuid = ?";
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, uuid.toString());

            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return DataSerializer.fromJson(rs.getString("objective_data"), Objective.class);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

}
