package rwanda.rental.rw.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rwanda.rental.rw.domain.EquipmentCategory;
import rwanda.rental.rw.repository.EquipmentCategoryRepository;

@Service
public class EquipmentCategoryService {

    @Autowired
    private EquipmentCategoryRepository categoryRepo;

    public String saveCategory(EquipmentCategory category) {
        String name = category.getName() == null ? "" : category.getName().trim();
        category.setName(name);

        boolean exists = categoryRepo.findAll()
                .stream()
                .anyMatch(c -> c.getName() != null && c.getName().trim().equalsIgnoreCase(name));
        if (exists) {
            return "Equipment category with that name already exists";
        }

        categoryRepo.save(category);
        return "Equipment category saved successfully";
    }

    public List<EquipmentCategory> getAllCategories() {
        return categoryRepo.findAll();
    }

    public Optional<EquipmentCategory> getCategoryById(UUID id) {
        return categoryRepo.findById(id);
    }

    public String updateCategory(UUID id, EquipmentCategory newData) {
        Optional<EquipmentCategory> existing = categoryRepo.findById(id);
        if (existing.isEmpty()) {
            return "not found";
        }

        String name = newData.getName() == null ? "" : newData.getName().trim();
        newData.setName(name);

        boolean duplicate = categoryRepo.findAll()
                .stream()
                .anyMatch(c -> c.getName() != null
                        && c.getName().trim().equalsIgnoreCase(name)
                        && !c.getId().equals(id));
        if (duplicate) {
            return "Equipment category with that name already exists";
        }

        EquipmentCategory c = existing.get();
        c.setName(name);
        categoryRepo.save(c);
        return "Equipment category updated successfully";
    }

    public String deleteCategory(UUID id) {
        if (!categoryRepo.existsById(id)) {
            return "not found";
        }
        categoryRepo.deleteById(id);
        return "Equipment category deleted successfully";
    }

    public List<EquipmentCategory> getUnusedCategories() {
        return categoryRepo.findUnusedCategories();
    }
}