package com.canteen.repository;

import com.canteen.entity.MenuItem;
import com.canteen.entity.enums.DietaryTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    @Query("select m from MenuItem m where (:keyword is null or lower(m.name) like lower(concat('%', :keyword, '%')) or lower(m.description) like lower(concat('%', :keyword, '%')))")
    List<MenuItem> searchByKeyword(@Param("keyword") String keyword);

    List<MenuItem> findByCategoryId(Long categoryId);

    List<MenuItem> findByDietaryTagsIn(List<DietaryTag> tags);
}
