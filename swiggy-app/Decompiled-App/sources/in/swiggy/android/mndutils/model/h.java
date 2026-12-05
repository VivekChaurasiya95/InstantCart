package in.swiggy.android.mndutils.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57200a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f57203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f57204f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f57205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f57206h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f57207i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f57208j;

    public h(String str, int i2, int i3, int i4, String str2, String str3, String str4, String str5, String str6, String str7) {
        androidx.compose.ui.unit.a.u(str, str6, str7);
        this.f57200a = str;
        this.b = i2;
        this.f57201c = i3;
        this.f57202d = i4;
        this.f57203e = str2;
        this.f57204f = str3;
        this.f57205g = str4;
        this.f57206h = str5;
        this.f57207i = str6;
        this.f57208j = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f57200a, hVar.f57200a) && this.b == hVar.b && this.f57201c == hVar.f57201c && this.f57202d == hVar.f57202d && this.f57203e.equals(hVar.f57203e) && this.f57204f.equals(hVar.f57204f) && this.f57205g.equals(hVar.f57205g) && Intrinsics.e(this.f57206h, hVar.f57206h) && Intrinsics.e(this.f57207i, hVar.f57207i) && Intrinsics.e(this.f57208j, hVar.f57208j);
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(androidx.camera.camera2.internal.l.b(this.f57202d, androidx.camera.camera2.internal.l.b(this.f57201c, androidx.camera.camera2.internal.l.b(this.b, this.f57200a.hashCode() * 31, 31), 31), 31), 31, this.f57203e), 31, this.f57204f), 31, this.f57205g);
        String str = this.f57206h;
        return this.f57208j.hashCode() + w.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f57207i);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "ItemPassConfig(passId=", this.f57200a, ", validityInDays=", ", maxUsage=");
        androidx.camera.camera2.internal.l.B(this.f57201c, this.f57202d, ", maxSelectableItems=", ", footerButtonText=", sbR);
        androidx.compose.ui.unit.a.z(sbR, this.f57203e, ", footerCtaType=", this.f57204f, ", footerCtaLink=");
        androidx.compose.ui.unit.a.z(sbR, this.f57205g, ", metaInfo=", this.f57206h, ", selectToastComms=");
        return androidx.camera.camera2.internal.l.w(sbR, this.f57207i, ", disabledTextComms=", this.f57208j, ")");
    }
}
