package tech.astolfo.astolfobridges.Methods;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bukkit.Bukkit;

/** Port addition: the upstream hardcoded a placeholder MongoDB URL in source,
 *  which made the plugin fail to enable as shipped. The URI now comes from
 *  config.yml (mongodb-uri); when unset/invalid, Mongo-backed scoring is
 *  disabled and the rest of the plugin still enables. */
public final class MongoStore {
    private MongoStore() {}
    public static MongoCollection<Document> connect(String uri) {
        if (uri == null || uri.isBlank() || uri.contains("INSERT YOUR URL")) {
            Bukkit.getLogger().warning("[AstolfoBridges] mongodb-uri is not set in config.yml; Mongo-backed scoring disabled.");
            return null;
        }
        try {
            MongoClientSettings settings = MongoClientSettings.builder()
                    .applyConnectionString(new ConnectionString(uri))
                    .retryWrites(true)
                    .build();
            return MongoClients.create(settings).getDatabase("Minigames").getCollection("Portals");
        } catch (Exception e) {
            Bukkit.getLogger().warning("[AstolfoBridges] Invalid mongodb-uri (" + e.getMessage() + "); Mongo-backed scoring disabled.");
            return null;
        }
    }
}
