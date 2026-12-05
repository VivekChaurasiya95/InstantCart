package in.swiggy.android.transformersPlugin.feature.events.grid.transformers;

import com.swiggy.presentation.dinersone.v1.TileType;
import in.swiggy.android.tejas.commons.events.grid.model.TileTypeV1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TileType tileType = (TileType) obj;
        tileType.getClass();
        if (Intrinsics.e(tileType, TileType.TILE_TYPE_EVENTS_SMALL.INSTANCE)) {
            return TileTypeV1.TILE_TYPE_EVENTS_SMALL;
        }
        if (Intrinsics.e(tileType, TileType.TILE_TYPE_EVENTS_LARGE.INSTANCE)) {
            return TileTypeV1.TILE_TYPE_EVENTS_LARGE;
        }
        return Intrinsics.e(tileType, TileType.TILE_TYPE_EVENTS_SMALL_V2.INSTANCE) ? TileTypeV1.TILE_TYPE_EVENTS_SMALL_V2 : TileTypeV1.TILE_TYPE_INVALID;
    }
}
