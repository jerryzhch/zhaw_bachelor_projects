package ch.zhaw.it.pm2.taskhunter.network;

import java.math.BigDecimal;

/**
 * The API interface defines the general fields of an api class
 *
 * @author Marc Egolf (egolfmar)
 */
public interface ApiInterface {

    /**
     * Gets all entries from a source
     *
     */
    String get();

    /**
     * Gets a specific entry from a source
     *
     * @param id is the unique id of the entry
     */
    String get(BigDecimal id);

    /**
     * Inserts a new entry into the source
     *
     * @param jsonStringified is a stringified JSON object
     */
    String post(String jsonStringified);

    /**
     * Updates an existing entry into the source
     *
     * @param jsonStringified is a stringified JSON object
     */
    String put(String jsonStringified);

    /**
     * Removes an existing entry into the source
     *
     * @param id is the unique id of the entry
     */
    String delete(BigDecimal id);

}
