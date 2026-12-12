package org.svartdev.agtech.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.keycloak.representations.idm.UserRepresentation;

import java.sql.Timestamp;
import java.time.Instant;


@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Data
@Inheritance(strategy = InheritanceType.JOINED)
@Entity
public class CustomUserRepresentation extends UserRepresentation {

    @Id
    @Column(unique = true)
    private String id;
    private String username;
    private String email;
    private Timestamp atCreated;

    public CustomUserRepresentation(String id, String username, String email, Timestamp atCreated) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.atCreated = atCreated;
    }
}
