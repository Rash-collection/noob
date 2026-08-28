/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ents;

import java.util.UUID;

/**
 * <p>Root class for all entities.</p>
 * @author rash4
 */
public abstract class Entity extends Object implements Comparable<Entity>{
    /**
     * <p>Global unique-ID</p>
     */
    protected final UUID GID = UUID.randomUUID();
    
    
    public UUID getGID(){return this.GID;}
    /**
     * <p>Equals based on {@link #GID} attribute.</p>
     * @param o
     * @return 
     */
    @Override public final boolean equals(Object o){
        if(o == null || !(o instanceof Entity ent))return false;
        return this.GID.equals(ent.GID);
    }
    /**
     * <p>HashCode based on {@link #GID} global ID</p>
     * @return IDs UUID-Hashcode
     */
    @Override public final int hashCode(){
        return this.GID.hashCode();
    }
    /**
     * <p>Compare based on {@link #GID} final attribute.</p>
     * @param o AKA "other" entity to compare to this.
     * @return comparison results.
     */
    @Override public final int compareTo(Entity o){
        return this.GID.compareTo(o.GID);
    }
}
