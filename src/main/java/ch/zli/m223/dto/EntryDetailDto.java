package ch.zli.m223.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ch.zli.m223.model.Entry;
import ch.zli.m223.model.Tag;

public class EntryDetailDto {
    private Long id;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private CategoryDto category;
    private List<TagDto> tags = new ArrayList<>();

    public static EntryDetailDto from(Entry entry) {
        EntryDetailDto dto = new EntryDetailDto();
        dto.id = entry.getId();
        dto.checkIn = entry.getCheckIn();
        dto.checkOut = entry.getCheckOut();

        if (entry.getCategory() != null) {
            dto.category = new CategoryDto(
                    entry.getCategory().getId(),
                    entry.getCategory().getTitle());
        }

        if (entry.getTags() != null) {
            for (Tag tag : entry.getTags()) {
                dto.tags.add(new TagDto(tag.getId(), tag.getTitle()));
            }
        }

        return dto;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getCheckIn() {
        return checkIn;
    }

    public LocalDateTime getCheckOut() {
        return checkOut;
    }

    public CategoryDto getCategory() {
        return category;
    }

    public List<TagDto> getTags() {
        return tags;
    }

    public static class CategoryDto {
        private final Long id;
        private final String title;

        public CategoryDto(Long id, String title) {
            this.id = id;
            this.title = title;
        }

        public Long getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }
    }

    public static class TagDto {
        private final Long id;
        private final String title;

        public TagDto(Long id, String title) {
            this.id = id;
            this.title = title;
        }

        public Long getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }
    }
}
