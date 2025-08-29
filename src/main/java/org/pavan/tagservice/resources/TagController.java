package org.pavan.tagservice.resources;

import org.pavan.tagservice.dtos.TagRequestDto;
import org.pavan.tagservice.dtos.TagResponseDto;
import org.pavan.tagservice.exceptions.TagAlreadyPresentException;
import org.pavan.tagservice.exceptions.TagNotFoundException;
import org.pavan.tagservice.services.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
public class TagController {

    private final TagService tagService;

    @Autowired
    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @PostMapping
    public ResponseEntity<TagResponseDto> createTag(@RequestBody TagRequestDto tagRequest) throws TagAlreadyPresentException {
        TagResponseDto tagResponseDto = tagService.createTag(tagRequest);
        return ResponseEntity.ok(tagResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<TagResponseDto>> getTags() {
        List<TagResponseDto> result = tagService.getAllTags();
        if (result.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(result);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<TagResponseDto> getTag(@PathVariable(name = "id") Integer id) throws TagNotFoundException {
        return ResponseEntity.ok(
                tagService.getTagById(id)
        );
    }

    @GetMapping("/{name}")
    public ResponseEntity<TagResponseDto> getTagByName(@PathVariable(name = "name") String name)
            throws TagNotFoundException {
        return ResponseEntity.ok(
                tagService.getTagByName(name)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<TagResponseDto> updateTag(@RequestBody TagRequestDto tagRequest,
                                                    @PathVariable(name = "id") Integer id)
            throws TagNotFoundException {
       return ResponseEntity.ok(
               tagService.updateTag(tagRequest, id)
       );
    }

    @DeleteMapping("/{id}")
    public void deleteTag(@PathVariable(name = "id") Integer id) throws TagNotFoundException {
        tagService.deleteTag(id);
    }
}
