package ucr.ac.cr.springboot_mockito_demo.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ucr.ac.cr.springboot_mockito_demo.model.Pet;
import ucr.ac.cr.springboot_mockito_demo.repository.PetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PetServiceTest {

    @Mock
    private PetRepository repository;

    @InjectMocks
    private PetService service;

    private Pet pet;

    @BeforeEach
    void setUp() {
        pet = new Pet(1, "Luna", "Perro", 3);
    }

    @Test
    void deberiaRetornarMascotaCuandoExiste() {
        when(repository.findById(1)).thenReturn(Optional.of(pet));

        Pet resultado = service.getPetById(1);

        assertNotNull(resultado);
        assertEquals(1, resultado.getId());
        assertEquals("Luna", resultado.getName());
        assertEquals("Perro", resultado.getSpecies());
        assertEquals(3, resultado.getAge());
        verify(repository).findById(1);
    }

    @Test
    void deberiaLanzarExcepcionCuandoNoExisteMascota() {
        when(repository.findById(100)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> service.getPetById(100));

        assertEquals("Mascota no encontrada", exception.getMessage());
        verify(repository).findById(100);
    }

    @Test
    void deberiaGuardarMascotaCuandoDatosSonValidos() {
        when(repository.save(pet)).thenReturn(pet);

        Pet resultado = service.createPet(pet);

        assertNotNull(resultado);
        assertEquals("Luna", resultado.getName());
        verify(repository).save(pet);
    }

    @Test
    void deberiaLanzarExcepcionCuandoNombreEstaVacio() {
        Pet mascotaInvalida = new Pet(null, "", "Gato", 2);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> service.createPet(mascotaInvalida));

        assertEquals("El nombre de la mascota es obligatorio", exception.getMessage());
        verify(repository, never()).save(any(Pet.class));
    }

    @Test
    void deberiaRetornarListaDeMascotas() {
        Pet pet2 = new Pet(2, "Milo", "Gato", 1);
        when(repository.findAll()).thenReturn(List.of(pet, pet2));

        List<Pet> resultado = service.getAllPets();

        assertEquals(2, resultado.size());
        assertEquals("Luna", resultado.get(0).getName());
        assertEquals("Milo", resultado.get(1).getName());
        verify(repository).findAll();
    }

    @Test
    void deberiaEliminarMascotaCuandoExiste() {
        when(repository.findById(1)).thenReturn(Optional.of(pet));
        doNothing().when(repository).delete(pet);

        service.deletePet(1);

        verify(repository).findById(1);
        verify(repository).delete(pet);
    }
}
