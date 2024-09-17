package net.groupymes.gpy.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.groupymes.gpy.model.User;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ClientDto {


    private Long id;

    private String company;

    private String email;

    private String metaKey;

    private String g4Key;


}
