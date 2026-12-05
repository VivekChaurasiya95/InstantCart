package in.swiggy.dls.componentkit.bindingadapter;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80236a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f80237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f80238d;

    public a(int i2, int i3, int i4, int i5) {
        this.f80236a = i2;
        this.b = i3;
        this.f80237c = i4;
        this.f80238d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f80236a == aVar.f80236a && this.b == aVar.b && this.f80237c == aVar.f80237c && this.f80238d == aVar.f80238d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f80238d) + l.b(this.f80237c, l.b(this.b, Integer.hashCode(this.f80236a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f80237c, this.f80238d, ", bottom=", ")", w.u("InitialPadding(left=", ", top=", this.f80236a, this.b, ", right="));
    }
}
