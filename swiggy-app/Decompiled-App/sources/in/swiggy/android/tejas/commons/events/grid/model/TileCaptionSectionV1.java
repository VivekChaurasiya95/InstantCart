package in.swiggy.android.tejas.commons.events.grid.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/events/grid/model/TileCaptionSectionV1;", "", "containerStyleV2", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "textContainersV2", "Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileTextContainer;", "<init>", "(Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileTextContainer;)V", "getContainerStyleV2", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "getTextContainersV2", "()Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileTextContainer;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TileCaptionSectionV1 {
    private final ContainerStyleV2 containerStyleV2;
    private final EntityTileTextContainer textContainersV2;

    public TileCaptionSectionV1(ContainerStyleV2 containerStyleV2, EntityTileTextContainer entityTileTextContainer) {
        this.containerStyleV2 = containerStyleV2;
        this.textContainersV2 = entityTileTextContainer;
    }

    public static /* synthetic */ TileCaptionSectionV1 copy$default(TileCaptionSectionV1 tileCaptionSectionV1, ContainerStyleV2 containerStyleV2, EntityTileTextContainer entityTileTextContainer, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            containerStyleV2 = tileCaptionSectionV1.containerStyleV2;
        }
        if ((i2 & 2) != 0) {
            entityTileTextContainer = tileCaptionSectionV1.textContainersV2;
        }
        return tileCaptionSectionV1.copy(containerStyleV2, entityTileTextContainer);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContainerStyleV2 getContainerStyleV2() {
        return this.containerStyleV2;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EntityTileTextContainer getTextContainersV2() {
        return this.textContainersV2;
    }

    @NotNull
    public final TileCaptionSectionV1 copy(ContainerStyleV2 containerStyleV2, EntityTileTextContainer textContainersV2) {
        return new TileCaptionSectionV1(containerStyleV2, textContainersV2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TileCaptionSectionV1)) {
            return false;
        }
        TileCaptionSectionV1 tileCaptionSectionV1 = (TileCaptionSectionV1) other;
        return Intrinsics.e(this.containerStyleV2, tileCaptionSectionV1.containerStyleV2) && Intrinsics.e(this.textContainersV2, tileCaptionSectionV1.textContainersV2);
    }

    public final ContainerStyleV2 getContainerStyleV2() {
        return this.containerStyleV2;
    }

    public final EntityTileTextContainer getTextContainersV2() {
        return this.textContainersV2;
    }

    public int hashCode() {
        ContainerStyleV2 containerStyleV2 = this.containerStyleV2;
        int iHashCode = (containerStyleV2 == null ? 0 : containerStyleV2.hashCode()) * 31;
        EntityTileTextContainer entityTileTextContainer = this.textContainersV2;
        return iHashCode + (entityTileTextContainer != null ? entityTileTextContainer.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TileCaptionSectionV1(containerStyleV2=" + this.containerStyleV2 + ", textContainersV2=" + this.textContainersV2 + ")";
    }
}
