package ch.zli.m223.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import ch.zli.m223.model.Tag;
import ch.zli.m223.repository.TagRepository;

@ApplicationScoped
public class TagService {

    @Inject
    private TagRepository tagRepository;

    public List<Tag> findAll() {
      return tagRepository.listAll();
    }

    @Transactional
    public Tag createTag(Tag tag) {
      tagRepository.persist(tag);
      return tag;
    }

    @Transactional
    public void deleteTag(Long id) {
        tagRepository.deleteById(id);
    }

    @Transactional
    public void updateTag(Long id, Tag updatedTag) {
        Tag existing = tagRepository.findById(id);
        if (existing != null) {
          existing.setTitle(updatedTag.getTitle());
      }
    }

}
