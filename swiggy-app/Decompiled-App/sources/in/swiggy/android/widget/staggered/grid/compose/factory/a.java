package in.swiggy.android.widget.staggered.grid.compose.factory;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78682a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f78683c;

    public a(String str, String str2, AnalyticsData analyticsData) {
        str2.getClass();
        this.f78682a = str;
        this.b = str2;
        this.f78683c = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f78682a, aVar.f78682a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f78683c, aVar.f78683c);
    }

    public final int hashCode() {
        String str = this.f78682a;
        int iB = w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        AnalyticsData analyticsData = this.f78683c;
        return iB + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        return x0.m(w.w("TileClickTarget(link=", this.f78682a, ", type=", this.b, ", analytics="), this.f78683c, ")");
    }
}
