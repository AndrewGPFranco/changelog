package com.agpf.changelog.repositories;

import com.agpf.changelog.entities.Changelog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ChangelogRepository extends JpaRepository<Changelog, UUID> {}
