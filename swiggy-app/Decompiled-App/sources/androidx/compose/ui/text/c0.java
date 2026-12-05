package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8384a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.style.p f8386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0 f8387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.text.style.i f8388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.text.style.r f8391i;

    public c0(int i2, int i3, long j2, androidx.compose.ui.text.style.p pVar, f0 f0Var, androidx.compose.ui.text.style.i iVar, int i4, int i5, androidx.compose.ui.text.style.r rVar) {
        this.f8384a = i2;
        this.b = i3;
        this.f8385c = j2;
        this.f8386d = pVar;
        this.f8387e = f0Var;
        this.f8388f = iVar;
        this.f8389g = i4;
        this.f8390h = i5;
        this.f8391i = rVar;
        if (androidx.compose.ui.unit.o.a(j2, androidx.compose.ui.unit.o.f8739c) || androidx.compose.ui.unit.o.c(j2) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        androidx.compose.ui.text.internal.a.c("lineHeight can't be negative (" + androidx.compose.ui.unit.o.c(j2) + ')');
    }

    public final c0 a(c0 c0Var) {
        return c0Var == null ? this : d0.a(this, c0Var.f8384a, c0Var.b, c0Var.f8385c, c0Var.f8386d, c0Var.f8387e, c0Var.f8388f, c0Var.f8389g, c0Var.f8390h, c0Var.f8391i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f8384a == c0Var.f8384a && this.b == c0Var.b && androidx.compose.ui.unit.o.a(this.f8385c, c0Var.f8385c) && Intrinsics.e(this.f8386d, c0Var.f8386d) && Intrinsics.e(this.f8387e, c0Var.f8387e) && Intrinsics.e(this.f8388f, c0Var.f8388f) && this.f8389g == c0Var.f8389g && this.f8390h == c0Var.f8390h && Intrinsics.e(this.f8391i, c0Var.f8391i);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f8384a) * 31, 31);
        androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
        int iC = androidx.camera.camera2.internal.l.c(iB, 31, this.f8385c);
        androidx.compose.ui.text.style.p pVar = this.f8386d;
        int iHashCode = (iC + (pVar != null ? pVar.hashCode() : 0)) * 31;
        f0 f0Var = this.f8387e;
        int iHashCode2 = (iHashCode + (f0Var != null ? f0Var.hashCode() : 0)) * 31;
        androidx.compose.ui.text.style.i iVar = this.f8388f;
        int iB2 = androidx.camera.camera2.internal.l.b(this.f8390h, androidx.camera.camera2.internal.l.b(this.f8389g, (iHashCode2 + (iVar != null ? iVar.hashCode() : 0)) * 31, 31), 31);
        androidx.compose.ui.text.style.r rVar = this.f8391i;
        return iB2 + (rVar != null ? rVar.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) androidx.compose.ui.text.style.j.a(this.f8384a)) + ", textDirection=" + ((Object) androidx.compose.ui.text.style.l.a(this.b)) + ", lineHeight=" + ((Object) androidx.compose.ui.unit.o.e(this.f8385c)) + ", textIndent=" + this.f8386d + ", platformStyle=" + this.f8387e + ", lineHeightStyle=" + this.f8388f + ", lineBreak=" + ((Object) androidx.compose.ui.text.style.e.a(this.f8389g)) + ", hyphens=" + ((Object) androidx.compose.ui.text.style.d.a(this.f8390h)) + ", textMotion=" + this.f8391i + ')';
    }

    public c0(int i2, long j2, androidx.compose.ui.text.style.p pVar, int i3) {
        this((i3 & 1) != 0 ? 0 : i2, 0, (i3 & 4) != 0 ? androidx.compose.ui.unit.o.f8739c : j2, (i3 & 8) != 0 ? null : pVar, null, null, 0, 0, null);
    }
}
