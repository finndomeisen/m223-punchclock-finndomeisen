package ch.zli.m223.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import ch.zli.m223.dto.EntryDetailDto;
import ch.zli.m223.dto.EntryDto;
import ch.zli.m223.model.ApplicationUser;
import ch.zli.m223.model.Category;
import ch.zli.m223.model.Entry;
import ch.zli.m223.model.Tag;
import ch.zli.m223.repository.AuthRepository;
import ch.zli.m223.repository.CategoryRepository;
import ch.zli.m223.repository.EntryRepository;
import ch.zli.m223.repository.TagRepository;

@ApplicationScoped
public class EntryService {
    @Inject
    private EntryRepository entryRepository;

    @Inject
    private AuthRepository authRepository;

    @Inject
    private CategoryRepository categoryRepository;

    @Inject
    private TagRepository tagRepository;

    @Transactional
    public EntryDto createEntry(EntryDto dto, String username) {
        Entry entry = new Entry();
        applyDto(entry, dto);
        if (username != null) {
            ApplicationUser user = authRepository.findByBenutzername(username);
            if (user == null) {
                throw new NotFoundException();
            }
            entry.setCreatedBy(user);
        }
        entryRepository.persist(entry);
        return toDto(entry);
    }

    public List<Entry> findAll() {
        return entryRepository.listAll();
    }

    @Transactional
    public List<EntryDto> findAllDtos() {
        List<EntryDto> result = new ArrayList<>();
        for (Entry entry : entryRepository.listAll()) {
            result.add(toDto(entry));
        }
        return result;
    }

    @Transactional
    public List<EntryDetailDto> findAllDetails() {
        List<EntryDetailDto> result = new ArrayList<>();
        for (Entry entry : entryRepository.listAll()) {
            result.add(EntryDetailDto.from(entry));
        }
        return result;
    }

    @Transactional
    public EntryDetailDto findDetailById(Long id) {
        Entry entry = entryRepository.findById(id);
        return entry == null ? null : EntryDetailDto.from(entry);
    }

    @Transactional
    public void deleteEntry(Long id) {
        entryRepository.deleteById(id);
    }

    @Transactional
    public EntryDto updateEntry(Long id, EntryDto dto) {
        Entry existing = entryRepository.findById(id);
        if (existing == null) {
            throw new NotFoundException();
        }
        applyDto(existing, dto);
        return toDto(existing);
    }

    private void applyDto(Entry entry, EntryDto dto) {
        entry.setCheckIn(dto.getCheckIn());
        entry.setCheckOut(dto.getCheckOut());

        Category category = null;
        if (dto.getCategoryId() != null) {
            category = categoryRepository.findById(dto.getCategoryId());
            if (category == null) {
                throw new NotFoundException();
            }
        }
        entry.setCategory(category);

        Set<Tag> tags = new HashSet<>();
        for (Long tagId : dto.getTagIds()) {
            Tag tag = tagRepository.findById(tagId);
            if (tag == null) {
                throw new NotFoundException();
            }
            tags.add(tag);
        }
        entry.setTags(tags);
    }

    private EntryDto toDto(Entry entry) {
        EntryDto dto = new EntryDto();
        dto.setId(entry.getId());
        dto.setCheckIn(entry.getCheckIn());
        dto.setCheckOut(entry.getCheckOut());
        if (entry.getCategory() != null) {
            dto.setCategoryId(entry.getCategory().getId());
        }
        Set<Long> tagIds = new HashSet<>();
        if (entry.getTags() != null) {
            for (Tag tag : entry.getTags()) {
                tagIds.add(tag.getId());
            }
        }
        dto.setTagIds(tagIds);
        return dto;
    }
}
