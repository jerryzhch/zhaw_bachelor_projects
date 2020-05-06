package ch.zhaw.it.pm2.taskhunter.interfaces;

import com.google.gson.Gson;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Interface every data service has to implement to interact with the backend.
 * @param <T> type of the handled object
 * @author: Tirabassi, Luca (tirabluc)
 */
public interface DataInterface<T> {


    /**
     * Gets one single object with the specified id.
     * @param id the id to get
     * @return returns result
     */
    T getOne(BigDecimal id);


    /**
     * Gets all the objects matching the query criteria.
     * @param queryCriteria the criteria to select from the backend
     * @return returns a list of matching objects
     */
    List<T> getMany(Gson queryCriteria);


    /**
     * Gets all objects from the backend.
     * @return returns a list of all objects from the backend
     */
    List<T> getAll();


    /**
     * Inserts one new single object into the backend.
     * @param newRec the record to be inserted
     * @return returns true if successful
     */
    boolean insertOne(T newRec);


    /**
     * Insert a list of objects into the backend.
     * @param newRecs alist of records to be inserted.
     * @return returns true if successful
     */
    boolean insertMany(List<T> newRecs);


    /**
     * Delete one single object matching the id.
     * @param id the id of the object to be deleted.
     * @return returns true if successful
     */
    boolean deleteOne(BigDecimal id);


    /**
     * Update one single object.
     * @param record the new updated object.
     * @return returns true if successful
     */
    boolean updateOne(T record);


    /**
     * Updates all the objects matching the QueryCriteria by the set value.
     * @param queryCriteria the QueryCriteria to match.
     * @param value the value to be set.
     * @return returns true if successful
     */
    boolean updateMany(Map<String, String> queryCriteria, Gson value);
}
