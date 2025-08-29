package org.pavan.tagservice.services;

import org.pavan.tagservice.dtos.TagRequestDto;
import org.pavan.tagservice.dtos.TagResponseDto;
import org.pavan.tagservice.entities.Tag;
import org.pavan.tagservice.exceptions.TagAlreadyPresentException;
import org.pavan.tagservice.exceptions.TagNotFoundException;
import org.pavan.tagservice.repositories.DBStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class TagService {

    private static int idCounter = 1;

    private final DBStore<Tag> dbStore;

    @Autowired
    public TagService(DBStore<Tag> dbStore) {
        this.dbStore = dbStore;
    }

    public List<TagResponseDto> getAllTags() {
        List<Tag> tags = dbStore.getAll();
        if (!tags.isEmpty()) {
            return tags.stream().map(this::mapToTagResponseDto).toList();
        }
        return List.of();
    }

    public TagResponseDto createTag(TagRequestDto tagRequest) throws TagAlreadyPresentException {
        if (isTagNamePresent(tagRequest.getName())) {
            throw new TagAlreadyPresentException(String.format("Tag with name: %s already exists", tagRequest.getName()));
        }
        Tag tag = new Tag();
        tag.setId(idCounter++);
        tag.setName(tagRequest.getName());
        tag.setDescription(tagRequest.getDescription());
        tag.setColor(tagRequest.getColor());
        long ts = Instant.now().toEpochMilli();
        tag.setCreatedTS(ts);
        tag.setEditedTS(ts);
        return mapToTagResponseDto(
                dbStore.save(tag)
        );
    }

    public TagResponseDto getTagById(Integer id) throws TagNotFoundException {
        Tag tag = dbStore.getById(id);
        if (tag == null) {
            throw new TagNotFoundException(String.format("Tag with id: %d not found", id));
        }
        return mapToTagResponseDto(tag);

    }

    public TagResponseDto getTagByName(String name) throws TagNotFoundException {
        Tag tag = dbStore.getByName(name);
        if (tag == null) {
            throw new TagNotFoundException(String.format("Tag with name: %s not found", name));
        }
        return mapToTagResponseDto(tag);
    }

    public void deleteAllTags() {
        dbStore.deleteAll();
    }

    public TagResponseDto updateTag(TagRequestDto requestDto, int id) throws TagNotFoundException {
        Tag tag = dbStore.getById(id);
        if (tag != null) {
            tag.setName(requestDto.getName() == null ? tag.getName() : requestDto.getName());
            tag.setDescription(requestDto.getDescription() == null ? tag.getDescription() : requestDto.getDescription());
            tag.setColor(requestDto.getColor() == null ? tag.getColor() : requestDto.getColor());
            tag.setEditedTS(Instant.now().toEpochMilli());
            return mapToTagResponseDto(
                    dbStore.update(tag)
            );
        } else {
            throw new TagNotFoundException(String.format("Tag with id: %s not found", id));
        }
    }

    public void deleteTag(Integer id) throws TagNotFoundException {
        Tag tag = dbStore.getById(id);
        if (tag == null) {
            throw new TagNotFoundException(String.format("Tag with id: %s not found", id));
        }
        dbStore.deleteById(id);
    }

    private TagResponseDto mapToTagResponseDto(Tag tag) {
        TagResponseDto responseDto = new TagResponseDto();
        responseDto.setId(tag.getId());
        responseDto.setName(tag.getName());
        responseDto.setDescription(tag.getDescription());
        responseDto.setColor(tag.getColor());
        responseDto.setCreatedTS(tag.getCreatedTS());
        responseDto.setEditedTS(tag.getEditedTS());
        return responseDto;
    }

    private boolean isTagNamePresent(String tagName) {
        return dbStore.getByName(tagName) != null;
    }
}
