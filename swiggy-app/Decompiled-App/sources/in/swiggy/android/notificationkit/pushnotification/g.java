package in.swiggy.android.notificationkit.pushnotification;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60407a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f60408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LiveUpdateTracker$DismissSource f60409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f60410e;

    public g(String str, String str2, int i2, LiveUpdateTracker$DismissSource liveUpdateTracker$DismissSource, String str3) {
        liveUpdateTracker$DismissSource.getClass();
        this.f60407a = str;
        this.b = str2;
        this.f60408c = i2;
        this.f60409d = liveUpdateTracker$DismissSource;
        this.f60410e = str3;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String a() {
        return this.f60407a;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.f60408c;
    }

    public final LiveUpdateTracker$DismissSource d() {
        return this.f60409d;
    }

    public final String e() {
        return this.f60410e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f60407a.equals(gVar.f60407a) && this.b.equals(gVar.b) && this.f60408c == gVar.f60408c && this.f60409d == gVar.f60409d && Intrinsics.e(this.f60410e, gVar.f60410e);
    }

    public final int hashCode() {
        int iHashCode = (this.f60409d.hashCode() + androidx.camera.camera2.internal.l.b(this.f60408c, w.b(this.f60407a.hashCode() * 31, 31, this.b), 31)) * 31;
        String str = this.f60410e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("Dismissal(category=", this.f60407a, ", channelId=", this.b, ", notificationId=");
        sbW.append(this.f60408c);
        sbW.append(", source=");
        sbW.append(this.f60409d);
        sbW.append(", widgetVariant=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f60410e, ")");
    }
}
