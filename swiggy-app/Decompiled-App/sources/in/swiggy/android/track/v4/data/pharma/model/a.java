package in.swiggy.android.track.v4.data.pharma.model;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66569a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f66570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Padding f66571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f66572e;

    public a(String str, d dVar, List list, Padding padding, AnalyticsData analyticsData) {
        list.getClass();
        this.f66569a = str;
        this.b = dVar;
        this.f66570c = list;
        this.f66571d = padding;
        this.f66572e = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f66569a, aVar.f66569a) && this.b.equals(aVar.b) && Intrinsics.e(this.f66570c, aVar.f66570c) && Intrinsics.e(this.f66571d, aVar.f66571d) && Intrinsics.e(this.f66572e, aVar.f66572e);
    }

    public final int hashCode() {
        String str = this.f66569a;
        int iD = l.d((this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31, this.f66570c);
        Padding padding = this.f66571d;
        int iHashCode = (iD + (padding == null ? 0 : padding.hashCode())) * 31;
        AnalyticsData analyticsData = this.f66572e;
        return iHashCode + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CalloutWidgetData(widgetId=");
        sb.append(this.f66569a);
        sb.append(", header=");
        sb.append(this.b);
        sb.append(", calloutWidgetItems=");
        sb.append(this.f66570c);
        sb.append(", padding=");
        sb.append(this.f66571d);
        sb.append(", analyticsData=");
        return x0.m(sb, this.f66572e, ")");
    }
}
