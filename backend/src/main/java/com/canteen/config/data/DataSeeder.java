package com.canteen.config.data;

import com.canteen.entity.MenuCategory;
import com.canteen.entity.MenuItem;
import com.canteen.entity.User;
import com.canteen.entity.enums.DietaryTag;
import com.canteen.entity.enums.UserRole;
import com.canteen.repository.MenuCategoryRepository;
import com.canteen.repository.MenuItemRepository;
import com.canteen.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Set;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final MenuCategoryRepository categoryRepository;
    private final MenuItemRepository itemRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository,
                      MenuCategoryRepository categoryRepository,
                      MenuItemRepository itemRepository,
                      PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.itemRepository = itemRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setEmail("admin@college.edu");
            admin.setFirstName("Admin");
            admin.setLastName("User");
            admin.setPassword(passwordEncoder.encode("password123"));
            admin.setRole(UserRole.ADMIN);
            userRepository.save(admin);

            User student = new User();
            student.setEmail("student@college.edu");
            student.setFirstName("Alex");
            student.setLastName("Johnson");
            student.setPassword(passwordEncoder.encode("password123"));
            student.setRole(UserRole.STUDENT);
            userRepository.save(student);
        }

        if (categoryRepository.count() == 0) {
            MenuCategory breakfast = new MenuCategory();
            breakfast.setName("Breakfast");
            breakfast.setDescription("Start your day with a tasty breakfast");
            breakfast.setImageUrl("https://images.unsplash.com/photo-1558180076-0f74c91cc1cf?auto=format&fit=crop&w=800&q=80");
            categoryRepository.save(breakfast);

            MenuCategory lunch = new MenuCategory();
            lunch.setName("Lunch");
            lunch.setDescription("Hearty meals for lunch breaks");
            lunch.setImageUrl("https://images.unsplash.com/photo-1504674900247-0877df9cc836?auto=format&fit=crop&w=800&q=80");
            categoryRepository.save(lunch);

            MenuItem pancakes = new MenuItem();
            pancakes.setName("Blueberry Pancakes");
            pancakes.setDescription("Fluffy pancakes with fresh blueberries and maple syrup.");
            pancakes.setPrice(BigDecimal.valueOf(4.99));
            pancakes.setCategory(breakfast);
            pancakes.setDietaryTags(Set.of(DietaryTag.VEGETARIAN));
            pancakes.setImageUrl("https://images.unsplash.com/photo-1476124369491-e7addf5db371?auto=format&fit=crop&w=800&q=80");
            pancakes.setPreparationTimeMinutes(15);
            itemRepository.save(pancakes);

            MenuItem salad = new MenuItem();
            salad.setName("Quinoa Veggie Bowl");
            salad.setDescription("Protein-packed quinoa with roasted vegetables and tahini dressing.");
            salad.setPrice(BigDecimal.valueOf(7.50));
            salad.setCategory(lunch);
            salad.setDietaryTags(Set.of(DietaryTag.VEGAN, DietaryTag.GLUTEN_FREE));
            salad.setImageUrl("https://images.unsplash.com/photo-1522184216315-dc05d0ed6513?auto=format&fit=crop&w=800&q=80");
            salad.setPreparationTimeMinutes(12);
            itemRepository.save(salad);
        }
    }
}
