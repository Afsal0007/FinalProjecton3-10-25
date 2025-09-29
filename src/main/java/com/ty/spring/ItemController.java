package com.ty.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ItemController {

    @Autowired
    private ItemRepository itemRepository; // inject repository

    @GetMapping("/home")
    public String showMenu(Model model) {
        // Check if items already exist in DB to avoid duplicates
        if (itemRepository.count() == 0) {
            saveInitialItems();
        }

        List<Item> items = itemRepository.findAll(); // get all items from DB
        model.addAttribute("items", items);
        return "home";
    }

    private void saveInitialItems() {
        itemRepository.save(createItem("Samosa", "Crispy triangular pastry", 15, "samosa.jpeg"));
        itemRepository.save(createItem("Upma", "Savory semolina breakfast", 25, "upma.jpeg"));
        itemRepository.save(createItem("Pohe", "Flattened rice with spices", 20, "pohe.jpeg"));
        itemRepository.save(createItem("Tea", "Hot and refreshing", 10, "tea.jpeg"));
        itemRepository.save(createItem("Momo", "Steamed dumplings", 35, "momo.jpeg"));
        itemRepository.save(createItem("Daal Chawal", "Lentils with rice", 50, "dalchawal.jpg"));
        itemRepository.save(createItem("Pav Bhaji", "Spicy vegetable mash with bread", 45, "pavbhaji.jpg"));
        itemRepository.save(createItem("Misal", "Spicy sprout curry", 40, "misal.jpeg"));
        itemRepository.save(createItem("Poli Bhaji", "Sweet flatbread with vegetables", 30, "polibhaji.jpeg"));
    }

    private Item createItem(String name, String desc, double price, String img) {
        Item item = new Item();
        item.setName(name);
        item.setDescription(desc);
        item.setPrice(price);
        item.setImageName(img);
        return item;
    }
}



