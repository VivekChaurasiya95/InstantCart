package in.swiggy.android.tejas.feature.home.model.pageconfig;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends HomeConfig {
    private final GridEntity gridWidget;
    private final in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a media;

    public a(GridEntity gridEntity, in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        this.gridWidget = gridEntity;
        this.media = aVar;
    }

    public final GridEntity b() {
        return this.gridWidget;
    }

    public final in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a c() {
        return this.media;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.gridWidget, aVar.gridWidget) && Intrinsics.e(this.media, aVar.media);
    }

    public final int hashCode() {
        GridEntity gridEntity = this.gridWidget;
        int iHashCode = (gridEntity == null ? 0 : gridEntity.hashCode()) * 31;
        in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar = this.media;
        return iHashCode + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "DynamicHeaderConfig(gridWidget=" + this.gridWidget + ", media=" + this.media + ")";
    }
}
