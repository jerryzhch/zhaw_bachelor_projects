package ch.zhaw.it.pm2.taskhunter.interfaces;

import com.google.gson.JsonElement;

import java.math.BigDecimal;
import java.util.Map;

/**
 * The API interface defines the general fields of an api class
 *
 * @author Marc Egolf (egolfmar)
 */
public interface ApiInterface {

    /**
     * Gets all entries from a source
     *
     * @return returns {@link Map<BigDecimal, String>} instance
     */
    Map<BigDecimal, String> get();

    /**
     * Gets all entries from a source
     *
     * @return returns {@link Map<String, String>} instance
     */
    Map<String, String> getOrgKeys();

    /**
     * Gets a specific entry from a source
     *
     * @param id is the unique id of the entry
     * @return returns {@link String} instance
     */
    String get(BigDecimal id);

    /**
     * Gets a specific entry from a source
     *
     * @param orgKey is the unique id of the entry
     * @return returns {@link String} instance
     */
    String get(String orgKey);

    /**
     * Inserts a new entry into the source
     *
     * @param jsonStringified is a stringified JSON object
     * @return returns {@link Boolean} instance
     */
    boolean post(String jsonStringified);

    /**
     * Inserts a new entry into the source
     *
     * @param jsonStringified is a stringified JSON object
     * @return returns {@link Boolean} instance
     */
    boolean post(String orgKey, String jsonStringified);

    /**
     * Updates an existing entry into the source
     *
     * @param id is the unique id of the entry
     * @param jsonStringified is a stringified JSON object
     * @return returns {@link Boolean} instance
     */
    boolean put(BigDecimal id, String jsonStringified);

    /**
     * Updates an existing entry into the source
     *
     * @param orgKey is the unique id of the entry
     * @param jsonStringified is a stringified JSON object
     * @return returns {@link Boolean} instance
     */
    boolean put(String orgKey, String jsonStringified);

    /**
     * Removes an existing entry into the source
     *
     * @param id is the unique id of the entry
     */
    boolean delete(BigDecimal id);

}
