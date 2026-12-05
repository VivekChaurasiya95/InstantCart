package in.swiggy.android.commonsui.exoplayer;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32241a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32242c;

    public e(int i2, String str, String str2) {
        this.f32241a = i2;
        this.b = str;
        this.f32242c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f32241a == eVar.f32241a && this.b.equals(eVar.b) && this.f32242c.equals(eVar.f32242c);
    }

    public final int hashCode() {
        return this.f32242c.hashCode() + w.b(Integer.hashCode(this.f32241a) * 31, 31, this.b);
    }

    public final String toString() {
        return l.v(androidx.compose.ui.unit.a.n(this.f32241a, "ReportedVideoError(code=", ", name=", this.b, ", message="), this.f32242c, ")");
    }
}
