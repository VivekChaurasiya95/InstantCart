package in.swiggy.android.widget.dish.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70954a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.c f70955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f70957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f70958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f70959g;

    public s0(String str, String str2, in.swiggy.android.widget.compose.kit.c cVar, String str3, boolean z, String str4, String str5) {
        str2.getClass();
        str4.getClass();
        this.f70954a = str;
        this.b = str2;
        this.f70955c = cVar;
        this.f70956d = str3;
        this.f70957e = z;
        this.f70958f = str4;
        this.f70959g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f70954a.equals(s0Var.f70954a) && Intrinsics.e(this.b, s0Var.b) && Intrinsics.e(this.f70955c, s0Var.f70955c) && this.f70956d.equals(s0Var.f70956d) && this.f70957e == s0Var.f70957e && Intrinsics.e(this.f70958f, s0Var.f70958f) && this.f70959g.equals(s0Var.f70959g);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f70954a.hashCode() * 31, 31, this.b);
        in.swiggy.android.widget.compose.kit.c cVar = this.f70955c;
        return this.f70959g.hashCode() + defpackage.w.b(defpackage.w.c(defpackage.w.b((iB + (cVar == null ? 0 : cVar.hashCode())) * 31, 31, this.f70956d), 31, this.f70957e), 31, this.f70958f);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ValueSaverTooltipCandidate(anchorId=", this.f70954a, ", itemId=", this.b, ", bounds=");
        sbW.append(this.f70955c);
        sbW.append(", mov=");
        sbW.append(this.f70956d);
        sbW.append(", isBlackUser=");
        androidx.compose.ui.unit.a.B(sbW, this.f70957e, ", screenName=", this.f70958f, ", analyticsValue=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f70959g, ")");
    }
}
