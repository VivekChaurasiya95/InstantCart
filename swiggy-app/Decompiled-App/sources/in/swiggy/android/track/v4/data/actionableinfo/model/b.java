package in.swiggy.android.track.v4.data.actionableinfo.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66427a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Padding f66428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f66429d;

    public b(String str, List list, Padding padding, AnalyticsData analyticsData) {
        str.getClass();
        list.getClass();
        this.f66427a = str;
        this.b = list;
        this.f66428c = padding;
        this.f66429d = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f66427a, bVar.f66427a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f66428c, bVar.f66428c) && Intrinsics.e(this.f66429d, bVar.f66429d);
    }

    public final int hashCode() {
        int iD = l.d(this.f66427a.hashCode() * 31, 31, this.b);
        Padding padding = this.f66428c;
        int iHashCode = (iD + (padding == null ? 0 : padding.hashCode())) * 31;
        AnalyticsData analyticsData = this.f66429d;
        return iHashCode + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbQ = a1.q("ActionableInfoPanelData(id=", this.f66427a, ", actionableInfoItemList=", this.b, ", widgetPadding=");
        sbQ.append(this.f66428c);
        sbQ.append(", analytics=");
        sbQ.append(this.f66429d);
        sbQ.append(")");
        return sbQ.toString();
    }
}
