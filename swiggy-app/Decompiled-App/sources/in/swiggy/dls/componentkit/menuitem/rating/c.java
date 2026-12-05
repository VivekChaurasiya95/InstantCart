package in.swiggy.dls.componentkit.menuitem.rating;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f81134a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f81135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f81136d;

    public /* synthetic */ c(int i2, int i3, int i4, int i5, int i6) {
        this((i6 & 1) != 0 ? in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp : i2, (i6 & 2) != 0 ? in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp : i3, (i6 & 4) != 0 ? in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp : i4, (i6 & 8) != 0 ? in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp : i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f81134a == cVar.f81134a && this.b == cVar.b && this.f81135c == cVar.f81135c && this.f81136d == cVar.f81136d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f81136d) + l.b(this.f81135c, l.b(this.b, Integer.hashCode(this.f81134a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f81135c, this.f81136d, ", marginBottom=", ")", w.u("MarginConfig(marginStart=", ", marginEnd=", this.f81134a, this.b, ", marginTop="));
    }

    public c(int i2, int i3, int i4, int i5) {
        this.f81134a = i2;
        this.b = i3;
        this.f81135c = i4;
        this.f81136d = i5;
    }
}
