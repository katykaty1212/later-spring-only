package ru.practicum.itemNotes.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.practicum.itemNotes.model.ItemNote;

import java.util.List;

public interface ItemNoteRepository extends JpaRepository<ItemNote, Long> {

    List<ItemNote> findAllByItemOwnerIdAndItemNameContainingIgnoreCase(Long userId, String urlPart);

    @Query("SELECT n FROM ItemNote n " +
            "JOIN n.item i " +
            "WHERE i.owner.id = ?1 " +
            "AND ?2 MEMBER OF i.tags")
    List<ItemNote> findAllByUserIdAndItemTag(Long userId, String tag);

    Page<ItemNote> findAllByItemOwnerId (Long userId, Pageable pageable);
}