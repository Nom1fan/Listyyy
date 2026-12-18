package com.listyyy.backend.list;

import java.util.List;
import java.util.UUID;

public record MoveListItemsResponse(List<UUID> movedItemIds, List<SkippedItem> skippedItems) {
    public record SkippedItem(UUID id, String displayName) {}
}
