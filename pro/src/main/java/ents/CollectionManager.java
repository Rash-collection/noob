/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ents;

import java.util.HashMap;

/**
 * <p>
 * 
 * </p>
 * - A reminder for now, in case there's more classes needed to be like {@link Names}
 * @author rash4
 * @param <Title> the 'name' and 'key' of each value.
 * @param <MetaData> the info (said value) under the title.
 */
public abstract class CollectionManager<Title, MetaData> {
    final HashMap<Title, MetaData> COLLECTION = new HashMap<>();
}
