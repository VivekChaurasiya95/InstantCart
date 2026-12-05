package in.swiggy.android.track.v4.data.orderitemscallout.model;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66553a;
    public final StylizedText b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StylizedText f66554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f66555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f66556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f66557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Padding f66558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AnalyticsData f66559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f66560i;

    public c(String str, StylizedText stylizedText, StylizedText stylizedText2, List list, f fVar, e eVar, Padding padding, AnalyticsData analyticsData, boolean z) {
        list.getClass();
        this.f66553a = str;
        this.b = stylizedText;
        this.f66554c = stylizedText2;
        this.f66555d = list;
        this.f66556e = fVar;
        this.f66557f = eVar;
        this.f66558g = padding;
        this.f66559h = analyticsData;
        this.f66560i = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f66553a, cVar.f66553a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f66554c, cVar.f66554c) && Intrinsics.e(this.f66555d, cVar.f66555d) && Intrinsics.e(this.f66556e, cVar.f66556e) && Intrinsics.e(this.f66557f, cVar.f66557f) && Intrinsics.e(this.f66558g, cVar.f66558g) && Intrinsics.e(this.f66559h, cVar.f66559h) && this.f66560i == cVar.f66560i;
    }

    public final int hashCode() {
        String str = this.f66553a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        StylizedText stylizedText = this.b;
        int iHashCode2 = (iHashCode + (stylizedText == null ? 0 : stylizedText.hashCode())) * 31;
        StylizedText stylizedText2 = this.f66554c;
        int iD = l.d((iHashCode2 + (stylizedText2 == null ? 0 : stylizedText2.hashCode())) * 31, 31, this.f66555d);
        f fVar = this.f66556e;
        int iHashCode3 = (iD + (fVar == null ? 0 : fVar.hashCode())) * 31;
        e eVar = this.f66557f;
        int iHashCode4 = (iHashCode3 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Padding padding = this.f66558g;
        int iHashCode5 = (iHashCode4 + (padding == null ? 0 : padding.hashCode())) * 31;
        AnalyticsData analyticsData = this.f66559h;
        return Boolean.hashCode(this.f66560i) + ((iHashCode5 + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrderItemsCalloutWidgetData(widgetId=");
        sb.append(this.f66553a);
        sb.append(", headerTitle=");
        sb.append(this.b);
        sb.append(", headerSubtitle=");
        sb.append(this.f66554c);
        sb.append(", itemGroups=");
        sb.append(this.f66555d);
        sb.append(", summary=");
        sb.append(this.f66556e);
        sb.append(", footer=");
        sb.append(this.f66557f);
        sb.append(", padding=");
        sb.append(this.f66558g);
        sb.append(", analyticsData=");
        sb.append(this.f66559h);
        sb.append(", rendersInMapCard=");
        return w.q(sb, this.f66560i, ")");
    }
}
