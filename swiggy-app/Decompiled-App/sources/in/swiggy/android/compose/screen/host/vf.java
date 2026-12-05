package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class vf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35810a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qf f35814f;

    public vf(boolean z, String str, String str2, boolean z2, boolean z3, qf qfVar) {
        qfVar.getClass();
        this.f35810a = z;
        this.b = str;
        this.f35811c = str2;
        this.f35812d = z2;
        this.f35813e = z3;
        this.f35814f = qfVar;
    }

    public static vf a(vf vfVar, boolean z, String str, String str2, boolean z2, boolean z3, qf qfVar, int i2) {
        if ((i2 & 1) != 0) {
            z = vfVar.f35810a;
        }
        boolean z4 = z;
        if ((i2 & 2) != 0) {
            str = vfVar.b;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            str2 = vfVar.f35811c;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            z2 = vfVar.f35812d;
        }
        boolean z5 = z2;
        if ((i2 & 16) != 0) {
            z3 = vfVar.f35813e;
        }
        boolean z6 = z3;
        if ((i2 & 32) != 0) {
            qfVar = vfVar.f35814f;
        }
        qf qfVar2 = qfVar;
        vfVar.getClass();
        qfVar2.getClass();
        return new vf(z4, str3, str4, z5, z6, qfVar2);
    }

    public final boolean b() {
        return this.f35810a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vf)) {
            return false;
        }
        vf vfVar = (vf) obj;
        return this.f35810a == vfVar.f35810a && this.b.equals(vfVar.b) && this.f35811c.equals(vfVar.f35811c) && this.f35812d == vfVar.f35812d && this.f35813e == vfVar.f35813e && Intrinsics.e(this.f35814f, vfVar.f35814f);
    }

    public final int hashCode() {
        return this.f35814f.hashCode() + defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.b(Boolean.hashCode(this.f35810a) * 31, 31, this.b), 31, this.f35811c), 31, this.f35812d), 31, this.f35813e);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("MenuSearchUiState(isVisible=", ", query=", this.b, this.f35810a, ", hint=");
        androidx.compose.ui.unit.a.A(sbH, this.f35811c, ", showMicrophoneIcon=", this.f35812d, ", openedWithPrefill=");
        sbH.append(this.f35813e);
        sbH.append(", contentState=");
        sbH.append(this.f35814f);
        sbH.append(")");
        return sbH.toString();
    }
}
