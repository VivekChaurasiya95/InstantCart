package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34896a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.icon.compose.b f34899e;

    public f5(boolean z, String str, String str2, String str3, in.swiggy.android.dls.icon.compose.b bVar) {
        str.getClass();
        this.f34896a = z;
        this.b = str;
        this.f34897c = str2;
        this.f34898d = str3;
        this.f34899e = bVar;
    }

    public static f5 a(f5 f5Var, boolean z, String str, String str2, String str3, in.swiggy.android.dls.icon.compose.b bVar, int i2) {
        if ((i2 & 1) != 0) {
            z = f5Var.f34896a;
        }
        boolean z2 = z;
        if ((i2 & 2) != 0) {
            str = f5Var.b;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = f5Var.f34897c;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            str3 = f5Var.f34898d;
        }
        String str6 = str3;
        if ((i2 & 16) != 0) {
            bVar = f5Var.f34899e;
        }
        in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
        f5Var.getClass();
        str4.getClass();
        bVar2.getClass();
        return new f5(z2, str4, str5, str6, bVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f5) {
            f5 f5Var = (f5) obj;
            return this.f34896a == f5Var.f34896a && Intrinsics.e(this.b, f5Var.b) && this.f34897c.equals(f5Var.f34897c) && this.f34898d.equals(f5Var.f34898d) && this.f34899e == f5Var.f34899e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f34899e.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(Boolean.hashCode(this.f34896a) * 31, 31, this.b), 31, this.f34897c), 31, this.f34898d);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("LandingCollectionAddressHeaderUiState(isVisible=", ", title=", this.b, this.f34896a, ", subtitle=");
        androidx.compose.ui.unit.a.z(sbH, this.f34897c, ", contentDescription=", this.f34898d, ", icon=");
        sbH.append(this.f34899e);
        sbH.append(")");
        return sbH.toString();
    }
}
