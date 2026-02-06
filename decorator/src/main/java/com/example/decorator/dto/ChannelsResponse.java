package com.example.decorator.dto;

import java.util.List;

/**
 * DTO pour la liste des canaux de notification disponibles.
 */
public record ChannelsResponse(
        List<ChannelInfo> channels,
        String note
) {
    public record ChannelInfo(
            String name,
            String description,
            boolean isDefault
    ) {}
}
