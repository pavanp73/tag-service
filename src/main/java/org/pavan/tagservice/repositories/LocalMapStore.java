package org.pavan.tagservice.repositories;

import org.pavan.tagservice.entities.Tag;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class LocalMapStore implements  DBStore<Tag> {

    private final ConcurrentHashMap<Integer, Tag> idToTag = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Tag> nameToTag = new ConcurrentHashMap<>();

    @Override
    public Tag save(Tag tag) {
        idToTag.put(tag.getId(), tag);
        nameToTag.put(tag.getName(), tag);
        return tag;
    }

    @Override
    public List<Tag> getAll() {
        return idToTag.values().stream().toList();
    }

    @Override
    public Tag getById(int id) {
        if (idToTag.containsKey(id)) {
            return idToTag.get(id);
        }
        return null;
    }

    @Override
    public Tag getByName(String name) {
        if (nameToTag.containsKey(name)) {
            return nameToTag.get(name);
        }
        return null;
    }

    @Override
    public void deleteById(int id) {
        Tag tag = idToTag.remove(id);
        if (tag != null) {
            nameToTag.remove(tag.getName());
        }
    }

    @Override
    public void deleteByName(String name) {
        Tag tag = nameToTag.remove(name);
        if (tag != null) {
            idToTag.remove(tag.getId());
        }
    }

    @Override
    public void deleteAll() {
        idToTag.clear();
        nameToTag.clear();
    }

    @Override
    public Tag update(Tag tag) {
        return save(tag);
    }
}
