/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ents;

import java.util.HashMap;

/**
 * <p>
 * Names is a wrapper class of an {@link java.util.HashMap} of String NAMES.<br>
 * {@link #NAMES} treated as aliases for an {@link Entity} could have more than one name.<br>
 * 
 * </p>
 * @author rash4
 */
public final class Names { // currently final class.
    final HashMap<String, NameMD> NAMES = new HashMap();
    
    public NameMD add(String name){
        if(name == null || name.isEmpty())return null;
        return this.NAMES.putIfAbsent(name, new NameMD(name.hashCode()));
    }
    public NameMD remove(String name){
        if(name == null || name.isEmpty())return null;
//        if(this.NAMES.isEmpty())return null; // not needed right!
        return this.NAMES.remove(name);
    }
    public boolean replace(String old, String neo){
        if (old == null || old.isBlank() ||
            neo == null || neo.isBlank() ||
            old.equalsIgnoreCase(neo))
                return false;
        NameMD md = this.NAMES.get(old);
        if(md == null || this.NAMES.containsKey(neo))return false;
        this.NAMES.remove(old);
        this.NAMES.put(neo, md);
        return true;
    }
    public final String[] getNames(){
        return this.NAMES.keySet().toArray(String[]::new);
    }
    @Override public final String toString(){
        return this.NAMES.toString();
    }
}
