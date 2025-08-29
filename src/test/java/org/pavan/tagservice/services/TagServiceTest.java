package org.pavan.tagservice.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.pavan.tagservice.dtos.TagRequestDto;
import org.pavan.tagservice.dtos.TagResponseDto;
import org.pavan.tagservice.entities.Tag;
import org.pavan.tagservice.exceptions.TagAlreadyPresentException;
import org.pavan.tagservice.exceptions.TagNotFoundException;
import org.pavan.tagservice.repositories.DBStore;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class TagServiceTest {

    @Mock
    private DBStore<Tag> dbStore;

    @InjectMocks
    private TagService tagService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void getAllTagsTest() {
        List<Tag> tags = List.of(createTag(), createTag(), createTag());
        Mockito.when(dbStore.getAll()).thenReturn(tags);

        List<TagResponseDto> result = tagService.getAllTags();

        assertNotNull(result);
        assertEquals(3, result.size());
    }

    @Test
    public void getAllTagsEmptyTest() {
        Mockito.when(dbStore.getAll()).thenReturn(Collections.emptyList());
        List<TagResponseDto> result = tagService.getAllTags();

        assertNotNull(result);
        assertEquals(0, result.size());
    }

    @Test
    public void createTagTest() throws TagAlreadyPresentException {
        Tag tag = createTag();
        Mockito.when(dbStore.save(Mockito.any(Tag.class))).thenReturn(tag);

        TagRequestDto requestDto = new TagRequestDto();
        requestDto.setName(tag.getName());
        requestDto.setDescription(tag.getDescription());
        requestDto.setColor(tag.getColor());
        TagResponseDto result = tagService.createTag(requestDto);

        assertNotNull(result);
        assertEquals(tag.getName(), result.getName());
        assertEquals(tag.getDescription(), result.getDescription());
        assertEquals(tag.getColor(), result.getColor());
    }

    @Test
    public void createTagDuplicateNameTest() {
        Tag tag = createTag();
        Mockito.when(dbStore.getByName(Mockito.anyString())).thenReturn(tag);

        TagRequestDto requestDto = new TagRequestDto();
        requestDto.setName(tag.getName());
        requestDto.setDescription(tag.getDescription());
        requestDto.setColor(tag.getColor());
        TagAlreadyPresentException ex = assertThrows(TagAlreadyPresentException.class, () -> tagService.createTag(requestDto));

        assertEquals(String.format("Tag with name: %s already exists", tag.getName()), ex.getMessage());
    }

    @Test
    public void getTagByIdTest() throws TagNotFoundException {
        Tag tag = createTag();
        Mockito.when(dbStore.getById(Mockito.anyInt())).thenReturn(tag);

        TagResponseDto result = tagService.getTagById(1);
        assertNotNull(result);
        assertEquals(tag.getName(), result.getName());
        assertEquals(tag.getDescription(), result.getDescription());
        assertEquals(tag.getColor(), result.getColor());
    }

    @Test
    public void getTagByIdNotFoundTest() {
        Mockito.when(dbStore.getById(Mockito.anyInt())).thenReturn(null);

        TagNotFoundException ex = assertThrows(TagNotFoundException.class, () -> tagService.getTagById(1));
        assertEquals(String.format("Tag with id: %d not found", 1), ex.getMessage());
    }

    @Test
    public void getTagByNameTest() throws TagNotFoundException {
        Tag tag = createTag();
        Mockito.when(dbStore.getByName(Mockito.anyString())).thenReturn(tag);

        TagResponseDto result = tagService.getTagByName(tag.getName());
        assertNotNull(result);
        assertEquals(tag.getName(), result.getName());
        assertEquals(tag.getDescription(), result.getDescription());
        assertEquals(tag.getColor(), result.getColor());
    }

    @Test
    public void getTagByNameNotFoundTest() {
        Mockito.when(dbStore.getByName(Mockito.anyString())).thenReturn(null);
        final String tagName = "Pavan";

        TagNotFoundException ex = assertThrows(TagNotFoundException.class, () -> tagService.getTagByName(tagName));
        assertEquals(String.format("Tag with name: %s not found", tagName), ex.getMessage());
    }

    @Test
    public void updateTagTest() throws TagNotFoundException {
        Tag tag = createTag();
        Tag updatedTag = createTag();
        Mockito.when(dbStore.getById(Mockito.anyInt())).thenReturn(tag);
        Mockito.when(dbStore.update(Mockito.any(Tag.class))).thenReturn(updatedTag);

        TagRequestDto requestDto = new TagRequestDto();
        requestDto.setName(updatedTag.getName());
        TagResponseDto result = tagService.updateTag(requestDto, 1);

        assertNotNull(result);
        assertEquals(updatedTag.getName(), result.getName()); // updated tag name
    }

    @Test
    public void deleteTagTest() throws TagNotFoundException {
        Tag tag = createTag();
        Mockito.when(dbStore.getById(Mockito.anyInt())).thenReturn(tag);
        tagService.deleteTag(tag.getId());

        Mockito.verify(dbStore, Mockito.times(1)).deleteById(tag.getId());
    }

    private Tag createTag() {
        Tag tag = new Tag();
        tag.setId(1);
        tag.setName(UUID.randomUUID().toString());
        tag.setDescription("Description");
        tag.setColor("Color");
        return tag;
    }
}
