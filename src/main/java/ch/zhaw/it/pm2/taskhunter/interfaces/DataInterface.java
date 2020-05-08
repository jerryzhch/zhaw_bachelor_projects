package ch.zhaw.it.pm2.taskhunter.interfaces;

import com.google.gson.Gson;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * Interface every data service has to implement to interact with the backend.
 * @param <T> type of the handled object.
 * @author: Tirabassi, Luca (tirabluc)
 */
public interface DataInterface<T> {


    /**
     * Gets one single object with the specified id.
     * @param id the id to get.
     * @return returns result.
     */
    T get(BigDecimal id);


    /**
     * Gets all objects from the backend.
     * @return returns a list of all objects from the backend.
     */
    Map<BigDecimal, T> get();


    /**
     * Inserts one new single object into the backend.
     * @param newRec the record to be inserted.
     * @return returns true if successful.
     */
    boolean post(T newRec);


    /**
     * Delete one single object matching the id.
     * @param id the id of the object to be deleted.
     * @return returns true if successful.
     */
    boolean delete(BigDecimal id);


    /**
     * Update one single object.
     * @param record the new updated object.
     * @return returns true if successful.
     */
    boolean put(T record);
}
