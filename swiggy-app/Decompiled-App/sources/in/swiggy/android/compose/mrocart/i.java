package in.swiggy.android.compose.mrocart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33785a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33787d;

    public i(String str, String str2, String str3, String str4) {
        str2.getClass();
        str3.getClass();
        this.f33785a = str;
        this.b = str2;
        this.f33786c = str3;
        this.f33787d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f33785a.equals(iVar.f33785a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f33786c, iVar.f33786c) && Intrinsics.e(this.f33787d, iVar.f33787d);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(this.f33785a.hashCode() * 31, 31, this.b), 31, this.f33786c);
        String str = this.f33787d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(defpackage.w.w("MroCartHostConfig(screenName=", this.f33785a, ", cartSource=", this.b, ", cartEntry="), this.f33786c, ", sourceQuery=", this.f33787d, ")");
    }
}
