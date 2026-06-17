package ucr.ac.cr.springboot_mockito_demo.service;

import org.springframework.stereotype.Service;
import ucr.ac.cr.springboot_mockito_demo.model.Pet;
import ucr.ac.cr.springboot_mockito_demo.repository.PetRepository;

import java.util.List;

@Service
public class PetService {

    private final PetRepository repository;

    public PetService(PetRepository repository) {
        this.repository = repository;
    }

    public List<Pet> getAllPets() {
        return repository.findAll();
    }

    public Pet getPetById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));
    }

    public Pet createPet(Pet pet) {
        if (pet.getName() == null || pet.getName().isBlank()) {
            throw new IllegalArgumentException("El nombre de la mascota es obligatorio");
        }

        if (pet.getSpecies() == null || pet.getSpecies().isBlank()) {
            throw new IllegalArgumentException("La especie de la mascota es obligatoria");
        }

        return repository.save(pet);
    }

    public void deletePet(Integer id) {
        Pet pet = getPetById(id);
        repository.delete(pet);
    }
}
