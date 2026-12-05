package in.swiggy.android.compose.instamart.print.viewmodel;

import com.swiggy.assure.v1.x0;

/* JADX INFO: loaded from: classes5.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f33727a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33730e;

    public z(String str, String str2, String str3, boolean z, boolean z2) {
        this.f33727a = z;
        this.b = z2;
        this.f33728c = str;
        this.f33729d = str2;
        this.f33730e = str3;
    }

    public static z a(z zVar, boolean z, boolean z2, String str, String str2, String str3, int i2) {
        if ((i2 & 1) != 0) {
            z = zVar.f33727a;
        }
        boolean z3 = z;
        if ((i2 & 2) != 0) {
            z2 = zVar.b;
        }
        boolean z4 = z2;
        if ((i2 & 4) != 0) {
            str = zVar.f33728c;
        }
        String str4 = str;
        if ((i2 & 8) != 0) {
            str2 = zVar.f33729d;
        }
        String str5 = str2;
        if ((i2 & 16) != 0) {
            str3 = zVar.f33730e;
        }
        String str6 = str3;
        zVar.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        return new z(str4, str5, str6, z3, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f33727a == zVar.f33727a && this.b == zVar.b && this.f33728c.equals(zVar.f33728c) && this.f33729d.equals(zVar.f33729d) && this.f33730e.equals(zVar.f33730e);
    }

    public final int hashCode() {
        return this.f33730e.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.c(Boolean.hashCode(this.f33727a) * 31, 31, this.b), 31, this.f33728c), 31, this.f33729d);
    }

    public final String toString() {
        StringBuilder sbQ = x0.q("PrintCroutonUiState(isVisible=", ", showShimmer=", ", docDetails=", this.f33727a, this.b);
        androidx.compose.ui.unit.a.z(sbQ, this.f33728c, ", totalCost=", this.f33729d, ", ctaLabel=");
        return androidx.camera.camera2.internal.l.v(sbQ, this.f33730e, ")");
    }
}
