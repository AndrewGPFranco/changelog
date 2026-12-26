package com.agpf.changelog.services;

import com.agpf.changelog.entities.Changelog;
import com.agpf.changelog.repositories.ChangelogRepository;
import com.agpf.changelog.vos.InputChangelogVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ChangelogService {

    private final ChangelogRepository changelogRepository;

    @Transactional
    public String adicionaChangelog(InputChangelogVO input) {
        LocalDateTime agora = LocalDateTime.now(ZoneId.of("America/Sao_Paulo"));

        Changelog changelog = Changelog.builder()
                .createdAt(agora).updatedAt(agora)
                .version(input.version()).description(input.description()).username(input.username()).build();

        changelogRepository.save(changelog);

        return "Changelog salvo com sucesso!";
    }

    @Transactional(readOnly = true)
    public List<Changelog> obtemChangelog() {
        return changelogRepository.findAllByOrderByCreatedAtDesc();
    }

    @Transactional
    public void removeChangelog(UUID id) {
        changelogRepository.deleteById(id);
    }

    @Transactional
    public void editaChangelog(UUID id, InputChangelogVO vo) {
        Changelog changelog = changelogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Changelog não encontrado!"));

        changelog.setDescription(vo.description());
    }
}
