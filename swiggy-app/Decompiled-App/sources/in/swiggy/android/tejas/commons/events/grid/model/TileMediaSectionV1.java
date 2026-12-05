package in.swiggy.android.tejas.commons.events.grid.model;

import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/events/grid/model/TileMediaSectionV1;", "", "mediaList", "", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "overlay", "Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileOverlay;", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileOverlay;)V", "getMediaList", "()Ljava/util/List;", "getOverlay", "()Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileOverlay;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TileMediaSectionV1 {

    @NotNull
    private final List<Media> mediaList;
    private final EntityTileOverlay overlay;

    public TileMediaSectionV1(@NotNull List<Media> list, EntityTileOverlay entityTileOverlay) {
        list.getClass();
        this.mediaList = list;
        this.overlay = entityTileOverlay;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TileMediaSectionV1 copy$default(TileMediaSectionV1 tileMediaSectionV1, List list, EntityTileOverlay entityTileOverlay, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = tileMediaSectionV1.mediaList;
        }
        if ((i2 & 2) != 0) {
            entityTileOverlay = tileMediaSectionV1.overlay;
        }
        return tileMediaSectionV1.copy(list, entityTileOverlay);
    }

    @NotNull
    public final List<Media> component1() {
        return this.mediaList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EntityTileOverlay getOverlay() {
        return this.overlay;
    }

    @NotNull
    public final TileMediaSectionV1 copy(@NotNull List<Media> mediaList, EntityTileOverlay overlay) {
        mediaList.getClass();
        return new TileMediaSectionV1(mediaList, overlay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TileMediaSectionV1)) {
            return false;
        }
        TileMediaSectionV1 tileMediaSectionV1 = (TileMediaSectionV1) other;
        return Intrinsics.e(this.mediaList, tileMediaSectionV1.mediaList) && Intrinsics.e(this.overlay, tileMediaSectionV1.overlay);
    }

    @NotNull
    public final List<Media> getMediaList() {
        return this.mediaList;
    }

    public final EntityTileOverlay getOverlay() {
        return this.overlay;
    }

    public int hashCode() {
        int iHashCode = this.mediaList.hashCode() * 31;
        EntityTileOverlay entityTileOverlay = this.overlay;
        return iHashCode + (entityTileOverlay == null ? 0 : entityTileOverlay.hashCode());
    }

    @NotNull
    public String toString() {
        return "TileMediaSectionV1(mediaList=" + this.mediaList + ", overlay=" + this.overlay + ")";
    }
}
