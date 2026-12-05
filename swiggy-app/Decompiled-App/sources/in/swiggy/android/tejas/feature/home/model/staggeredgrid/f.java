package in.swiggy.android.tejas.feature.home.model.staggeredgrid;

import defpackage.w;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {
    private final AnalyticsData analyticsData;
    private final ContainerAnimation animationConfig;
    private final GridHeaderData header;

    @NotNull
    private final String id;

    @NotNull
    private final List<e> info;

    @NotNull
    private final GridLayout layout;
    private final c selectConfig;

    public f(ArrayList arrayList, GridLayout gridLayout, String str, GridHeaderData gridHeaderData, AnalyticsData analyticsData, c cVar, ContainerAnimation containerAnimation) {
        str.getClass();
        this.info = arrayList;
        this.layout = gridLayout;
        this.id = str;
        this.header = gridHeaderData;
        this.analyticsData = analyticsData;
        this.selectConfig = cVar;
        this.animationConfig = containerAnimation;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final ContainerAnimation b() {
        return this.animationConfig;
    }

    public final GridHeaderData c() {
        return this.header;
    }

    public final String d() {
        return this.id;
    }

    public final List e() {
        return this.info;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.info, fVar.info) && Intrinsics.e(this.layout, fVar.layout) && Intrinsics.e(this.id, fVar.id) && Intrinsics.e(this.header, fVar.header) && Intrinsics.e(this.analyticsData, fVar.analyticsData) && Intrinsics.e(this.selectConfig, fVar.selectConfig) && Intrinsics.e(this.animationConfig, fVar.animationConfig);
    }

    public final GridLayout f() {
        return this.layout;
    }

    public final int hashCode() {
        int iB = w.b((this.layout.hashCode() + (this.info.hashCode() * 31)) * 31, 31, this.id);
        GridHeaderData gridHeaderData = this.header;
        int iHashCode = (iB + (gridHeaderData == null ? 0 : gridHeaderData.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        c cVar = this.selectConfig;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        ContainerAnimation containerAnimation = this.animationConfig;
        return iHashCode3 + (containerAnimation != null ? containerAnimation.hashCode() : 0);
    }

    public final String toString() {
        return "StaggeredWidgetItem(info=" + this.info + ", layout=" + this.layout + ", id=" + this.id + ", header=" + this.header + ", analyticsData=" + this.analyticsData + ", selectConfig=" + this.selectConfig + ", animationConfig=" + this.animationConfig + ")";
    }
}
