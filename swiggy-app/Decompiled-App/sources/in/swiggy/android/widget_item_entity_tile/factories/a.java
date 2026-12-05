package in.swiggy.android.widget_item_entity_tile.factories;

import in.swiggy.android.tejas.commons.events.grid.model.TileTypeV1;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f79368a;

    static {
        int[] iArr = new int[TileTypeV1.values().length];
        try {
            iArr[TileTypeV1.TILE_TYPE_EVENTS_LARGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TileTypeV1.TILE_TYPE_EVENTS_SMALL_V2.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f79368a = iArr;
    }
}
