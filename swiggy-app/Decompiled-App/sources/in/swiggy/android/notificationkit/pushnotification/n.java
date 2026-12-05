package in.swiggy.android.notificationkit.pushnotification;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60431a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f60432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f60434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f60435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f60436g;

    public n(int i2, String str, String str2, String str3, String str4, String str5, String str6) {
        this.f60431a = str;
        this.b = str2;
        this.f60432c = i2;
        this.f60433d = str3;
        this.f60434e = str4;
        this.f60435f = str5;
        this.f60436g = str6;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String a() {
        return this.f60431a;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.f60433d;
    }

    public final String d() {
        return this.f60434e;
    }

    public final int e() {
        return this.f60432c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f60431a.equals(nVar.f60431a) && this.b.equals(nVar.b) && this.f60432c == nVar.f60432c && this.f60433d.equals(nVar.f60433d) && this.f60434e.equals(nVar.f60434e) && Intrinsics.e(this.f60435f, nVar.f60435f) && Intrinsics.e(this.f60436g, nVar.f60436g);
    }

    public final String f() {
        return this.f60435f;
    }

    public final String g() {
        return this.f60436g;
    }

    public final int hashCode() {
        int iB = w.b(w.b(androidx.camera.camera2.internal.l.b(this.f60432c, w.b(this.f60431a.hashCode() * 31, 31, this.b), 31), 31, this.f60433d), 31, this.f60434e);
        String str = this.f60435f;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f60436g;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("Tap(category=", this.f60431a, ", channelId=", this.b, ", notificationId=");
        androidx.compose.ui.unit.a.x(sbW, this.f60432c, ", actionKey=", this.f60433d, ", deeplink=");
        androidx.compose.ui.unit.a.z(sbW, this.f60434e, ", objectValue=", this.f60435f, ", widgetVariant=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f60436g, ")");
    }
}
