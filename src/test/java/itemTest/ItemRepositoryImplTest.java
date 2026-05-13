//package itemTest;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import ru.practicum.item.model.Item;
//import ru.practicum.item.repository.ItemRepositoryImpl;
//import ru.practicum.user.model.User;
//
//import java.util.List;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class ItemRepositoryImplTest {
//
//    private ItemRepositoryImpl itemRepository;
//    private User owner;
//    private User otherOwner;
//    private Item item1;
//    private Item item2;
//
//    @BeforeEach
//    void setUp() {
//        itemRepository = new ItemRepositoryImpl();
//
//        owner = new User();
//        owner.setId(1L);
//        owner.setName("Вася");
//        owner.setEmail("vasya@ya.ru");
//
//        otherOwner = new User();
//        otherOwner.setId(2L);
//        otherOwner.setName("Петя");
//        otherOwner.setEmail("petya@ya.ru");
//
//        item1 = new Item();
//        item1.setName("Дрель");
//        item1.setDescription("Аккумуляторная, 12V");
//        item1.setAvailable(true);
//        item1.setOwner(owner);
//
//        item2 = new Item();
//        item2.setName("Шуруповёрт");
//        item2.setDescription("Сетевой, 220V");
//        item2.setAvailable(false);
//        item2.setOwner(owner);
//
//        itemRepository.saveItem(item1);
//        itemRepository.saveItem(item2);
//    }
//
//    @Test
//    void shouldSaveItemAndAssignId() {
//        Item newItem = new Item();
//        newItem.setName("Молоток");
//        newItem.setDescription("Железный");
//        newItem.setAvailable(true);
//        newItem.setOwner(owner);
//
//        Item saved = itemRepository.saveItem(newItem);
//
//        assertNotNull(saved.getId());
//        assertEquals(3L, saved.getId());
//        assertEquals("Молоток", saved.getName());
//    }
//
//    @Test
//    void shouldUpdateExistingItem() {
//        Item toUpdate = itemRepository.findById(item1.getId()).get();
//        toUpdate.setName("Дрель Ударная");
//        toUpdate.setAvailable(false);
//
//        itemRepository.saveItem(toUpdate);
//
//        Item updated = itemRepository.findById(item1.getId()).get();
//        assertEquals("Дрель Ударная", updated.getName());
//        assertFalse(updated.getAvailable());
//        assertEquals(item1.getId(), updated.getId());
//    }
//
//    @Test
//    void shouldFindItemById() {
//        Optional<Item> found = itemRepository.findById(item1.getId());
//
//        assertTrue(found.isPresent());
//        assertEquals(item1.getName(), found.get().getName());
//    }
//
//    @Test
//    void shouldReturnEmptyOptionalWhenItemNotFound() {
//        Optional<Item> found = itemRepository.findById(999L);
//
//        assertTrue(found.isEmpty());
//    }
//
//    @Test
//    void shouldFindAllItemsByOwner() {
//        List<Item> ownerItems = itemRepository.findAllItemsByUser(owner.getId());
//
//        assertEquals(2, ownerItems.size());
//        assertTrue(ownerItems.stream().allMatch(item -> item.getOwner().getId().equals(owner.getId())));
//    }
//
//    @Test
//    void shouldReturnEmptyListWhenOwnerHasNoItems() {
//        List<Item> otherItems = itemRepository.findAllItemsByUser(otherOwner.getId());
//
//        assertTrue(otherItems.isEmpty());
//    }
//
//    @Test
//    void shouldSearchItemsByTextInName() {
//        List<Item> result = itemRepository.search("Дрель");
//
//        assertEquals(1, result.size());
//        assertEquals("Дрель", result.get(0).getName());
//    }
//
//    @Test
//    void shouldSearchItemsByTextInDescription() {
//        List<Item> result = itemRepository.search("12V");
//
//        assertEquals(1, result.size());
//        assertEquals("Дрель", result.get(0).getName());
//    }
//
//    @Test
//    void shouldReturnOnlyAvailableItemsInSearch() {
//        List<Item> result = itemRepository.search("шуруповёрт");
//
//        assertTrue(result.isEmpty());
//    }
//
//    @Test
//    void shouldReturnEmptyListWhenSearchTextIsEmpty() {
//        List<Item> result = itemRepository.search("");
//
//        assertTrue(result.isEmpty());
//    }
//
//    @Test
//    void shouldReturnEmptyListWhenSearchTextIsNull() {
//        List<Item> result = itemRepository.search(null);
//
//        assertTrue(result.isEmpty());
//    }
//}