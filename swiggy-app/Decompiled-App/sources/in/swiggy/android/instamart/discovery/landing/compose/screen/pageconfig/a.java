package in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53848a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f53852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnalyticsData f53853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InstamartDiscoveryLandingHeaderMode f53854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnalyticsData f53855i;

    public a(String str, String str2, String str3, String str4, String str5, String str6, AnalyticsData analyticsData, InstamartDiscoveryLandingHeaderMode instamartDiscoveryLandingHeaderMode, AnalyticsData analyticsData2) {
        str.getClass();
        str2.getClass();
        instamartDiscoveryLandingHeaderMode.getClass();
        this.f53848a = str;
        this.b = str2;
        this.f53849c = str3;
        this.f53850d = str4;
        this.f53851e = str5;
        this.f53852f = str6;
        this.f53853g = analyticsData;
        this.f53854h = instamartDiscoveryLandingHeaderMode;
        this.f53855i = analyticsData2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f53848a, aVar.f53848a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f53849c, aVar.f53849c) && Intrinsics.e(this.f53850d, aVar.f53850d) && Intrinsics.e(this.f53851e, aVar.f53851e) && Intrinsics.e(this.f53852f, aVar.f53852f) && Intrinsics.e(this.f53853g, aVar.f53853g) && this.f53854h == aVar.f53854h && Intrinsics.e(this.f53855i, aVar.f53855i);
    }

    public final int hashCode() {
        int iB = w.b(this.f53848a.hashCode() * 31, 31, this.b);
        String str = this.f53849c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f53850d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f53851e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f53852f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        AnalyticsData analyticsData = this.f53853g;
        int iHashCode5 = (this.f53854h.hashCode() + ((iHashCode4 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31)) * 31;
        AnalyticsData analyticsData2 = this.f53855i;
        return iHashCode5 + (analyticsData2 != null ? analyticsData2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("InstamartDiscoveryLandingHeaderState(title=", this.f53848a, ", subtitle=", this.b, ", searchLink=");
        androidx.compose.ui.unit.a.z(sbW, this.f53849c, ", shareLink=", this.f53850d, ", shareText=");
        androidx.compose.ui.unit.a.z(sbW, this.f53851e, ", shareImageId=", this.f53852f, ", analyticsData=");
        sbW.append(this.f53853g);
        sbW.append(", mode=");
        sbW.append(this.f53854h);
        sbW.append(", searchAnalytics=");
        return x0.m(sbW, this.f53855i, ")");
    }

    public /* synthetic */ a(String str, String str2, InstamartDiscoveryLandingHeaderMode instamartDiscoveryLandingHeaderMode) {
        this(str, "", str2, null, null, null, null, instamartDiscoveryLandingHeaderMode, null);
    }
}
