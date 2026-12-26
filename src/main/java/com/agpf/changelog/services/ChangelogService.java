package com.agpf.changelog.services;

import com.agpf.changelog.entities.Changelog;
import com.agpf.changelog.repositories.ChangelogRepository;
import com.agpf.changelog.vos.InputChangelogVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChangelogService {

    private final ChangelogRepository changelogRepository;

    public String adicionaChangelog(InputChangelogVO input) {
        LocalDateTime agora = LocalDateTime.now(ZoneId.of("America/Sao_Paulo"));

        Changelog changelog = Changelog.builder()
                .createdAt(agora).updatedAt(agora)
                .version(input.version()).description(input.description()).username(input.username()).build();

        changelogRepository.save(changelog);

        return "Changelog salvo com sucesso!";
    }

    public List<Changelog> obtemChangelog() {
        return changelogRepository.findAll();
    }

}
