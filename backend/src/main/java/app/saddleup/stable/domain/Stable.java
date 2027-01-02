package app.saddleup.stable.domain;

import app.saddleup.stable.api.StableId;
import app.saddleup.user.api.UserId;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "stables")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Stable {

    @EmbeddedId
    @AttributeOverride(
            name = "value",
            column = @Column(name = "id", nullable = false)
    )
    private StableId id;

    @Embedded
    @AttributeOverride(
            name = "value",
            column = @Column(
                    name = "owner_id",
                    nullable = false,
                    unique = true
            )
    )
    private UserId ownerId;

    @Column(nullable = false)
    private boolean discoverable;

    @Version
    @Column(nullable = false)
    private Long version;

    private Stable(StableId id, UserId ownerId) {
        this.id = id;
        this.ownerId = ownerId;
        this.discoverable = false;
    }

    public static Stable create(UserId ownerId) {
        if (ownerId == null) {
            throw new IllegalArgumentException("Owner ID cannot be null");
        }

        return new Stable(StableId.generate(), ownerId);
    }
}