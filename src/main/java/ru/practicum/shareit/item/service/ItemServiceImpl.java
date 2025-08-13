package ru.practicum.shareit.item.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.practicum.shareit.item.model.Item;
import ru.practicum.shareit.item.storage.ItemStorage;
import ru.practicum.shareit.user.User;
import ru.practicum.shareit.user.service.UserService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {
    private final ItemStorage itemStorage;
    private final UserService userService;

    @Override
    public Item createItem(Long userId, Item item) {
        userService.getUserById(userId); // Проверяем, что пользователь существует
        item.setOwner(new User(userId, null, null));
        return itemStorage.createItem(item);
    }

    @Override
    public Item updateItem(Long userId, Long itemId, Item item) {
        userService.getUserById(userId); // Проверяем, что пользователь существует
        Item existingItem = itemStorage.getItemById(itemId);
        if (!existingItem.getOwner().getId().equals(userId)) {
            throw new RuntimeException("Only owner can update item");
        }
        return itemStorage.updateItem(itemId, item);
    }

    @Override
    public Item getItemById(Long itemId) {
        return itemStorage.getItemById(itemId);
    }

    @Override
    public List<Item> getAllItemsByOwner(Long userId) {
        return itemStorage.getAllItemsByOwner(userId);
    }

    @Override
    public List<Item> searchItems(String text) {
        return itemStorage.searchItems(text);
    }
}