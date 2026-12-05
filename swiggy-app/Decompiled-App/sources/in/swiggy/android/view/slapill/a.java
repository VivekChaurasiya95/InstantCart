package in.swiggy.android.view.slapill;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f68299a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f68300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f68301d;

    public a(int i2, int i3, int i4, int i5) {
        this.f68299a = i2;
        this.b = i3;
        this.f68300c = i4;
        this.f68301d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f68299a == aVar.f68299a && this.b == aVar.b && this.f68300c == aVar.f68300c && this.f68301d == aVar.f68301d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f68301d) + l.b(this.f68300c, l.b(this.b, Integer.hashCode(this.f68299a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f68300c, this.f68301d, ", end=", ")", w.u("Padding(top=", ", bottom=", this.f68299a, this.b, ", start="));
    }
}
