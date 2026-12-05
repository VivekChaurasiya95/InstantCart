package in.swiggy.android.tejas.feature.listing.trackImmersiveAds;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends GridWidgetItem {

    @NotNull
    private final String aspectRatio;
    private final int fabTimer;

    @NotNull
    private final List<Object> info;
    private final int initialBannerPosition;

    @NotNull
    private final TrackMediaInfoWidgetType mediaInfoWidgetType;

    public f(ArrayList arrayList, String str, int i2, int i3, TrackMediaInfoWidgetType trackMediaInfoWidgetType) {
        str.getClass();
        trackMediaInfoWidgetType.getClass();
        this.info = arrayList;
        this.aspectRatio = str;
        this.fabTimer = i2;
        this.initialBannerPosition = i3;
        this.mediaInfoWidgetType = trackMediaInfoWidgetType;
    }

    public final String a() {
        return this.aspectRatio;
    }

    public final int b() {
        return this.initialBannerPosition;
    }

    public final TrackMediaInfoWidgetType c() {
        return this.mediaInfoWidgetType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.info, fVar.info) && Intrinsics.e(this.aspectRatio, fVar.aspectRatio) && this.fabTimer == fVar.fabTimer && this.initialBannerPosition == fVar.initialBannerPosition && this.mediaInfoWidgetType == fVar.mediaInfoWidgetType;
    }

    public final List getInfo() {
        return this.info;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.info.size();
    }

    public final int hashCode() {
        return this.mediaInfoWidgetType.hashCode() + l.b(this.initialBannerPosition, l.b(this.fabTimer, w.b(this.info.hashCode() * 31, 31, this.aspectRatio), 31), 31);
    }

    public final String toString() {
        List<Object> list = this.info;
        String str = this.aspectRatio;
        int i2 = this.fabTimer;
        int i3 = this.initialBannerPosition;
        TrackMediaInfoWidgetType trackMediaInfoWidgetType = this.mediaInfoWidgetType;
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("TrackMediaSection(info=", ", aspectRatio=", str, list, ", fabTimer=");
        l.B(i2, i3, ", initialBannerPosition=", ", mediaInfoWidgetType=", sbK);
        sbK.append(trackMediaInfoWidgetType);
        sbK.append(")");
        return sbK.toString();
    }
}
