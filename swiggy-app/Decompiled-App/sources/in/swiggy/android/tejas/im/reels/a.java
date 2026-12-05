package in.swiggy.android.tejas.im.reels;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final AnalyticsData analyticsData;
    private final GridEntity gridEntity;

    @NotNull
    private final c header;

    @NotNull
    private final String reelId;

    @NotNull
    private final String thumbnailId;

    @NotNull
    private final String videoId;

    public a(String str, String str2, String str3, GridEntity gridEntity, AnalyticsData analyticsData, c cVar) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.reelId = str;
        this.videoId = str2;
        this.thumbnailId = str3;
        this.gridEntity = gridEntity;
        this.analyticsData = analyticsData;
        this.header = cVar;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final GridEntity b() {
        return this.gridEntity;
    }

    public final c c() {
        return this.header;
    }

    public final String d() {
        return this.reelId;
    }

    public final String e() {
        return this.thumbnailId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.reelId, aVar.reelId) && Intrinsics.e(this.videoId, aVar.videoId) && Intrinsics.e(this.thumbnailId, aVar.thumbnailId) && Intrinsics.e(this.gridEntity, aVar.gridEntity) && Intrinsics.e(this.analyticsData, aVar.analyticsData) && Intrinsics.e(this.header, aVar.header);
    }

    public final String f() {
        return this.videoId;
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.reelId.hashCode() * 31, 31, this.videoId), 31, this.thumbnailId);
        GridEntity gridEntity = this.gridEntity;
        int iHashCode = (iB + (gridEntity == null ? 0 : gridEntity.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return this.header.hashCode() + ((iHashCode + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.reelId;
        String str2 = this.videoId;
        String str3 = this.thumbnailId;
        GridEntity gridEntity = this.gridEntity;
        AnalyticsData analyticsData = this.analyticsData;
        c cVar = this.header;
        StringBuilder sbW = w.w("ImReelWidgetPayload(reelId=", str, ", videoId=", str2, ", thumbnailId=");
        sbW.append(str3);
        sbW.append(", gridEntity=");
        sbW.append(gridEntity);
        sbW.append(", analyticsData=");
        sbW.append(analyticsData);
        sbW.append(", header=");
        sbW.append(cVar);
        sbW.append(")");
        return sbW.toString();
    }
}
