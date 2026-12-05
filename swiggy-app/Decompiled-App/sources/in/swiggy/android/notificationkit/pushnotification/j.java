package in.swiggy.android.notificationkit.pushnotification;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60418a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f60419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f60421e;

    public j(String str, String str2, int i2, String str3, String str4) {
        str3.getClass();
        this.f60418a = str;
        this.b = str2;
        this.f60419c = i2;
        this.f60420d = str3;
        this.f60421e = str4;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String a() {
        return this.f60418a;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.o
    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.f60419c;
    }

    public final String d() {
        return this.f60421e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f60418a.equals(jVar.f60418a) && this.b.equals(jVar.b) && this.f60419c == jVar.f60419c && Intrinsics.e(this.f60420d, jVar.f60420d) && Intrinsics.e(this.f60421e, jVar.f60421e);
    }

    public final int hashCode() {
        int iB = w.b(androidx.camera.camera2.internal.l.b(this.f60419c, w.b(this.f60418a.hashCode() * 31, 31, this.b), 31), 31, this.f60420d);
        String str = this.f60421e;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("Impression(category=", this.f60418a, ", channelId=", this.b, ", notificationId=");
        androidx.compose.ui.unit.a.x(sbW, this.f60419c, ", title=", this.f60420d, ", widgetVariant=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f60421e, ")");
    }
}
