package androidx.compose.ui.text;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f8684a;
    public final b1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f8685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.unit.d f8689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LayoutDirection f8690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.text.font.h f8691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f8692j;

    public w0(h hVar, b1 b1Var, List list, int i2, boolean z, int i3, androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection, androidx.compose.ui.text.font.h hVar2, long j2) {
        this.f8684a = hVar;
        this.b = b1Var;
        this.f8685c = list;
        this.f8686d = i2;
        this.f8687e = z;
        this.f8688f = i3;
        this.f8689g = dVar;
        this.f8690h = layoutDirection;
        this.f8691i = hVar2;
        this.f8692j = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return Intrinsics.e(this.f8684a, w0Var.f8684a) && Intrinsics.e(this.b, w0Var.b) && Intrinsics.e(this.f8685c, w0Var.f8685c) && this.f8686d == w0Var.f8686d && this.f8687e == w0Var.f8687e && this.f8688f == w0Var.f8688f && Intrinsics.e(this.f8689g, w0Var.f8689g) && this.f8690h == w0Var.f8690h && Intrinsics.e(this.f8691i, w0Var.f8691i) && androidx.compose.ui.unit.b.c(this.f8692j, w0Var.f8692j);
    }

    public final int hashCode() {
        return Long.hashCode(this.f8692j) + ((this.f8691i.hashCode() + ((this.f8690h.hashCode() + ((this.f8689g.hashCode() + androidx.camera.camera2.internal.l.b(this.f8688f, defpackage.w.c((androidx.camera.camera2.internal.l.d(androidx.appcompat.widget.a1.f(this.b, this.f8684a.hashCode() * 31, 31), 31, this.f8685c) + this.f8686d) * 31, 31, this.f8687e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.f8684a);
        sb.append(", style=");
        sb.append(this.b);
        sb.append(", placeholders=");
        sb.append(this.f8685c);
        sb.append(", maxLines=");
        sb.append(this.f8686d);
        sb.append(", softWrap=");
        sb.append(this.f8687e);
        sb.append(", overflow=");
        int i2 = this.f8688f;
        if (i2 == 1) {
            str = "Clip";
        } else if (i2 == 2) {
            str = "Ellipsis";
        } else if (i2 == 5) {
            str = "MiddleEllipsis";
        } else if (i2 == 3) {
            str = "Visible";
        } else {
            str = i2 == 4 ? "StartEllipsis" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", density=");
        sb.append(this.f8689g);
        sb.append(", layoutDirection=");
        sb.append(this.f8690h);
        sb.append(", fontFamilyResolver=");
        sb.append(this.f8691i);
        sb.append(", constraints=");
        sb.append((Object) androidx.compose.ui.unit.b.m(this.f8692j));
        sb.append(')');
        return sb.toString();
    }
}
