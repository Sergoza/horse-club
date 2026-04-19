package ru.ssau.curswork.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.ssau.curswork.dto.HorseDto;
import ru.ssau.curswork.entity.Horse;
import ru.ssau.curswork.repository.HorseRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HorseServiceTest {

    @Mock
    private HorseRepository horseRepository;

    @InjectMocks
    private HorseService horseService;

    private Horse horse;
    private HorseDto horseDto;

    @BeforeEach
    void setUp() {
        horse = new Horse();
        horse.setId(1L);
        horse.setName("Буран");
        horse.setBreed("Орловская");
        horse.setAge(5);
        horse.setWeight(450.0);

        horseDto = new HorseDto();
        horseDto.setName("Буран");
        horseDto.setBreed("Орловская");
        horseDto.setAge(5);
        horseDto.setWeight(450.0);
    }

    @Test
    void createHorse_ShouldSaveAndReturnDto() {
        when(horseRepository.save(any(Horse.class))).thenReturn(horse);

        HorseDto result = horseService.createHorse(horseDto);

        assertNotNull(result);
        assertEquals("Буран", result.getName());
        verify(horseRepository, times(1)).save(any(Horse.class));
    }

    @Test
    void findById_ShouldReturnDto_WhenExists() {
        when(horseRepository.findById(1L)).thenReturn(Optional.of(horse));

        Optional<HorseDto> result = horseService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Буран", result.get().getName());
    }

    @Test
    void findById_ShouldReturnEmpty_WhenNotExists() {
        when(horseRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<HorseDto> result = horseService.findById(99L);

        assertFalse(result.isPresent());
    }
}