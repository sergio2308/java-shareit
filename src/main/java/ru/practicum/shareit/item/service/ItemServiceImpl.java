package ru.practicum.shareit.item.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.practicum.shareit.error.NotFoundException;
import ru.practicum.shareit.item.model.Item;
import ru.practicum.shareit.item.storage.ItemStorage;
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
        return itemStorage.createItem(item);
    }

    @Override
    public Item updateItem(Long userId, Long itemId, Item item) {
        Item existingItem = itemStorage.getItemById(itemId);
        if (!existingItem.getOwner().getId().equals(userId)) {
            throw new NotFoundException("Вещь не найдена или пользователь не является владельцем");
        }

        if (item.getName() != null) {
            existingItem.setName(item.getName());
        }
        if (item.getDescription() != null) {
            existingItem.setDescription(item.getDescription());
        }
        if (item.getAvailable() != null) {
            existingItem.setAvailable(item.getAvailable());
        }

        return itemStorage.updateItem(itemId, existingItem);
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