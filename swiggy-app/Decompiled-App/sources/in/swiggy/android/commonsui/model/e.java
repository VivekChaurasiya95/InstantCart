package in.swiggy.android.commonsui.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32302a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32304d;

    public e(int i2, int i3, int i4, int i5) {
        this.f32302a = i2;
        this.b = i3;
        this.f32303c = i4;
        this.f32304d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f32302a == eVar.f32302a && this.b == eVar.b && this.f32303c == eVar.f32303c && this.f32304d == eVar.f32304d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f32304d) + l.b(this.f32303c, l.b(this.b, Integer.hashCode(this.f32302a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f32303c, this.f32304d, ", height=", ")", w.u("ViewDimensions(x=", ", y=", this.f32302a, this.b, ", width="));
    }
}
