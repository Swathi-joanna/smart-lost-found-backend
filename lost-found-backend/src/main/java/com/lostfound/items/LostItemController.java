package com.lostfound.items;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.lostfound.entity.LostItem;
import com.lostfound.service.LostItemService;


@RestController
@RequestMapping("/api/lost-items")
public class LostItemController {


@Autowired
private LostItemService lostItemService;


// Add Lost Item
@PostMapping
public LostItem addLostItem(@RequestBody LostItem item) {
return lostItemService.saveLostItem(item);
}
//GET ALL LOST ITEMS
@GetMapping
public List<LostItem> getAllLostItems() {
 return lostItemService.getAllLostItems();
}

// Get Lost Items by User
@GetMapping("/user/{userId}")
public List<LostItem> getLostItemsByUser(@PathVariable Long userId) {
return lostItemService.getLostItemsByUser(userId);
}
}