package in.swiggy.android.feature.dineout.overlay;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48563a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FrequencyCapping f48565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f48566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f48567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f48568g;

    public a(String str, String str2, String str3, FrequencyCapping frequencyCapping, boolean z, AnalyticsData analyticsData, String str4) {
        str2.getClass();
        this.f48563a = str;
        this.b = str2;
        this.f48564c = str3;
        this.f48565d = frequencyCapping;
        this.f48566e = z;
        this.f48567f = analyticsData;
        this.f48568g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f48563a.equals(aVar.f48563a) && Intrinsics.e(this.b, aVar.b) && this.f48564c.equals(aVar.f48564c) && Intrinsics.e(this.f48565d, aVar.f48565d) && this.f48566e == aVar.f48566e && Intrinsics.e(this.f48567f, aVar.f48567f) && Intrinsics.e(this.f48568g, aVar.f48568g);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f48563a.hashCode() * 31, 31, this.b), 31, this.f48564c);
        FrequencyCapping frequencyCapping = this.f48565d;
        int iC = w.c((iB + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31, 31, this.f48566e);
        AnalyticsData analyticsData = this.f48567f;
        int iHashCode = (iC + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str = this.f48568g;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PendingWelcomeLottie(url=", this.f48563a, ", entityId=", this.b, ", entityType=");
        sbW.append(this.f48564c);
        sbW.append(", frequencyCapping=");
        sbW.append(this.f48565d);
        sbW.append(", isFrequencyCappingEnabled=");
        sbW.append(this.f48566e);
        sbW.append(", analytics=");
        sbW.append(this.f48567f);
        sbW.append(", widgetId=");
        return l.v(sbW, this.f48568g, ")");
    }
}
