package itemTest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.practicum.item.Item;
import ru.practicum.item.ItemMapper;
import ru.practicum.item.ItemRequestDto;
import ru.practicum.item.ItemResponseDto;
import ru.practicum.user.User;

import static org.junit.jupiter.api.Assertions.*;

public class ItemMapperTest {

    private User owner;
    private ItemRequestDto dto;
    private Item item;

    @BeforeEach
    void setUp() {
        owner = new User();
        owner.setId(1L);
        owner.setName("Вася");
        owner.setEmail("vasya@ya.ru");

        dto = new ItemRequestDto();
        dto.setName("Дрель");
        dto.setDescription("Аккумуляторная, 12V");
        dto.setAvailable(true);

        item = new Item();
        item.setItemId(1L);
        item.setName("Старая дрель");
        item.setDescription("Старое описание");
        item.setAvailable(false);
        item.setOwner(owner);
    }


    @Test
    void shouldCreateItemFromDtoAndOwner() {
        Item item = ItemMapper.mapToItem(dto, owner);

        assertNotNull(item);
        assertNull(item.getItemId());
        assertEquals("Дрель", item.getName());
        assertEquals("Аккумуляторная, 12V", item.getDescription());
        assertTrue(item.getAvailable());
        assertEquals(owner, item.getOwner());
    }

    @Test
    void shouldCreateDtoFromItem() {
        ItemResponseDto dto = ItemMapper.mapToDto(item);

        assertNotNull(dto);
        assertEquals(1L, dto.getItemId());
        assertEquals("Старая дрель", dto.getName());
        assertEquals("Старое описание", dto.getDescription());
        assertFalse(dto.getAvailable());
        assertEquals(1L, dto.getOwnerId());
    }

    @Test
    void shouldUpdateItemFromDtoAndReturnDto() {
        ItemMapper.updateItemFromDto(item, dto);

        assertEquals(1L, item.getItemId());
        assertEquals("Дрель", item.getName());
        assertEquals("Аккумуляторная, 12V", item.getDescription());
        assertTrue(item.getAvailable());
        assertEquals(1L, item.getOwner().getId());
    }
}
