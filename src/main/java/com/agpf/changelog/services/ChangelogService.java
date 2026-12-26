package com.agpf.changelog.services;

import com.agpf.changelog.entities.Changelog;
import com.agpf.changelog.repositories.ChangelogRepository;
import com.agpf.changelog.vos.InputChangelogVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChangelogService {

    private final ChangelogRepository changelogRepository;

    public String adicionaChangelog(InputChangelogVO input) {
        Changelog changelog = Changelog.builder()
                .version(input.version()).description(input.description()).username(input.username()).build();

        changelogRepository.save(changelog);

        return "Changelog salvo com sucesso!";
    }

    public List<Changelog> obtemChangelog() {
        return changelogRepository.findAll();
    }

}
