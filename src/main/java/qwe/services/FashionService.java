package qwe.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import qwe.dto.FashionDTO;
import qwe.models.Fashion;
import qwe.repositories.FashionRepository;

import java.util.Optional;

@Service
@Slf4j
@AllArgsConstructor
public class FashionService {

    private final FashionRepository fashionRepository;

    public Fashion createFashion(FashionDTO fashionDTO) {
        return fashionRepository.save(Fashion.builder()
                .name(fashionDTO.getName())
                .description(fashionDTO.getDescription())
                .url(fashionDTO.getUrl())
                .build());
    }

    public Optional<Fashion> readFashion(String url) {
        return fashionRepository.findByUrl(url);
    }

    public Fashion updateFashion(Fashion fashion) {
        return fashionRepository.save(fashion);
    }

    public void deleteFashion(Long id) {
        fashionRepository.deleteById(id);
    }
}
