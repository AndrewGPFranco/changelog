package com.agpf.changelog.vos;

public record InputChangelogVO(
        String version,
        String username,
        String description
) {

    public static InputChangelogVO comUsername(InputChangelogVO vo, String username) {
        return new InputChangelogVO(vo.version, username, vo.description);
    }

}
