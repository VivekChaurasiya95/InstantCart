package in.swiggy.android.mxn.grid.viewmodels.browsabililty.data;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59532a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AnalyticsData f59535e = null;

    public a(int i2, int i3, String str, String str2) {
        this.f59532a = str;
        this.b = str2;
        this.f59533c = i2;
        this.f59534d = i3;
    }

    public final AnalyticsData a() {
        return this.f59535e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f59532a.equals(aVar.f59532a) && this.b.equals(aVar.b) && this.f59533c == aVar.f59533c && this.f59534d == aVar.f59534d && Intrinsics.e(this.f59535e, aVar.f59535e);
    }

    public final int hashCode() {
        int iB = l.b(this.f59534d, l.b(this.f59533c, w.b(this.f59532a.hashCode() * 31, 31, this.b), 31), 31);
        AnalyticsData analyticsData = this.f59535e;
        return iB + (analyticsData == null ? 0 : analyticsData.hashCode());
    }

    public final String toString() {
        AnalyticsData analyticsData = this.f59535e;
        StringBuilder sbW = w.w("BrowsabilityCategoryItemModel(imageId=", this.f59532a, ", title=", this.b, ", totalCount=");
        l.B(this.f59533c, this.f59534d, ", position=", ", analyticsData=", sbW);
        return x0.m(sbW, analyticsData, ")");
    }
}
