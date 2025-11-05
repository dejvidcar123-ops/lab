package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Chef;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryChefRepository implements ChefRepository {

    @Override
    public List<Chef> findAll() {
        return DataHolder.chefs;
    }

    @Override
    public Optional<Chef> findById(Long id) {
        for (Chef chef : DataHolder.chefs) {
            if (id.equals(chef.getId())) {
                return Optional.of(chef);
            }
        }
        return Optional.empty();
    }

    @Override
    public Chef save(Chef chef) {
        Optional<Chef> existingChef = findById(chef.getId());

        if (existingChef.isPresent()) {
            // ако веќе постои, ажурирај го
            Chef oldChef = existingChef.get();
            oldChef.setFirstName(chef.getFirstName());
            oldChef.setLastName(chef.getLastName());
            oldChef.setBio(chef.getBio());
            oldChef.setDishes(chef.getDishes());
            return oldChef;
        } else {
            // ако не постои, додај го новиот готвач
            DataHolder.chefs.add(chef);
            return chef;
        }
    }
}
