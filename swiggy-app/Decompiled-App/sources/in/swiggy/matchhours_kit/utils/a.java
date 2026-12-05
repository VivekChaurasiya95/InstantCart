package in.swiggy.matchhours_kit.utils;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85362a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f85364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f85365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f85366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f85367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f85368h;

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.f85362a = str;
        this.b = str2;
        this.f85363c = str3;
        this.f85364d = str4;
        this.f85365e = str5;
        this.f85366f = str6;
        this.f85367g = str7;
        this.f85368h = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f85362a, aVar.f85362a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f85363c, aVar.f85363c) && Intrinsics.e(this.f85364d, aVar.f85364d) && Intrinsics.e(this.f85365e, aVar.f85365e) && Intrinsics.e(this.f85366f, aVar.f85366f) && Intrinsics.e(this.f85367g, aVar.f85367g) && Intrinsics.e(this.f85368h, aVar.f85368h);
    }

    public final int hashCode() {
        String str = this.f85362a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f85363c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f85364d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f85365e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f85366f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f85367g;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f85368h;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("IPLFloatyEventData(screenName=", this.f85362a, ", widgetId=", this.b, ", tickerText=");
        androidx.compose.ui.unit.a.z(sbW, this.f85363c, ", ballText=", this.f85364d, ", state=");
        androidx.compose.ui.unit.a.z(sbW, this.f85365e, ", redirectionLink=", this.f85366f, ", bottomStripText=");
        return l.w(sbW, this.f85367g, ", bannerId=", this.f85368h, ")");
    }
}
