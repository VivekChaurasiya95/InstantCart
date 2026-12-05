package in.swiggy.android.dodigitalmenu.model.response;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f46027a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f46029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46030e;

    public e(d dVar, int i2, String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f46027a = dVar;
        this.b = i2;
        this.f46028c = str;
        this.f46029d = str2;
        this.f46030e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f46027a, eVar.f46027a) && this.b == eVar.b && Intrinsics.e(this.f46028c, eVar.f46028c) && Intrinsics.e(this.f46029d, eVar.f46029d) && Intrinsics.e(this.f46030e, eVar.f46030e);
    }

    public final int hashCode() {
        d dVar = this.f46027a;
        return this.f46030e.hashCode() + w.b(w.b(l.b(this.b, (dVar == null ? 0 : dVar.hashCode()) * 31, 31), 31, this.f46028c), 31, this.f46029d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TablePinResponse(data=");
        sb.append(this.f46027a);
        sb.append(", statusCode=");
        sb.append(this.b);
        sb.append(", statusMessage=");
        androidx.compose.ui.unit.a.z(sb, this.f46028c, ", statusTitle=", this.f46029d, ", ctaText=");
        return l.v(sb, this.f46030e, ")");
    }
}
