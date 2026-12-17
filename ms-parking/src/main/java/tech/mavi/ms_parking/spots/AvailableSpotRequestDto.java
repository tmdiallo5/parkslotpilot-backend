package tech.mavi.ms_parking.spots;

import java.time.LocalDateTime;

public record AvailableSpotRequestDto(
        int addressId,
        LocalDateTime startDateTime,
        LocalDateTime endDateTime

) {
}
