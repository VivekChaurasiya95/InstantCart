package in.swiggy.android.mxn.feature.dineout.entityTile;

import in.swiggy.android.tejas.commons.events.grid.model.TileTypeV1;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f58482a;

    static {
        int[] iArr = new int[TileTypeV1.values().length];
        try {
            iArr[TileTypeV1.TILE_TYPE_EVENTS_LARGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TileTypeV1.TILE_TYPE_EVENTS_SMALL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TileTypeV1.TILE_TYPE_EVENTS_SMALL_V2.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f58482a = iArr;
    }
}
