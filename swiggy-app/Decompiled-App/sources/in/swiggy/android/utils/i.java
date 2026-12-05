package in.swiggy.android.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68033a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f68034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f68035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f68036e;

    public i(String str, String str2, String str3, int i2, String str4) {
        androidx.compose.ui.unit.a.u(str, str2, str4);
        this.f68033a = str;
        this.b = str2;
        this.f68034c = str3;
        this.f68035d = i2;
        this.f68036e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f68033a, iVar.f68033a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f68034c, iVar.f68034c) && this.f68035d == iVar.f68035d && Intrinsics.e(this.f68036e, iVar.f68036e);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f68033a.hashCode() * 31, 31, this.b);
        String str = this.f68034c;
        return this.f68036e.hashCode() + androidx.camera.camera2.internal.l.b(this.f68035d, (iB + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ShortcutConfig(id=", this.f68033a, ", shortLabel=", this.b, ", longLabel=");
        androidx.compose.ui.unit.a.y(sbW, this.f68034c, ", iconRes=", this.f68035d, ", deepLink=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f68036e, ")");
    }
}
