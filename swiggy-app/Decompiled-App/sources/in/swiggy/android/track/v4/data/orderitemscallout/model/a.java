package in.swiggy.android.track.v4.data.orderitemscallout.model;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StylizedText f66543a;
    public final StylizedText b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f66544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f66545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f66546e;

    public a(StylizedText stylizedText, StylizedText stylizedText2, List list, boolean z, AnalyticsData analyticsData) {
        list.getClass();
        this.f66543a = stylizedText;
        this.b = stylizedText2;
        this.f66544c = list;
        this.f66545d = z;
        this.f66546e = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f66543a, aVar.f66543a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f66544c, aVar.f66544c) && this.f66545d == aVar.f66545d && Intrinsics.e(this.f66546e, aVar.f66546e);
    }

    public final int hashCode() {
        StylizedText stylizedText = this.f66543a;
        int iHashCode = (stylizedText == null ? 0 : stylizedText.hashCode()) * 31;
        StylizedText stylizedText2 = this.b;
        int iC = w.c(l.d((iHashCode + (stylizedText2 == null ? 0 : stylizedText2.hashCode())) * 31, 31, this.f66544c), 31, this.f66545d);
        AnalyticsData analyticsData = this.f66546e;
        return iC + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CalloutItemGroupEntityData(title=");
        sb.append(this.f66543a);
        sb.append(", subtitle=");
        sb.append(this.b);
        sb.append(", items=");
        sb.append(this.f66544c);
        sb.append(", showDivider=");
        sb.append(this.f66545d);
        sb.append(", analyticsData=");
        return x0.m(sb, this.f66546e, ")");
    }
}
