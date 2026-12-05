package in.swiggy.android.dodigitalmenu.usecase;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f46256a;
    public final in.swiggy.android.dodigitalmenu.model.response.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f46259e;

    public i(boolean z, in.swiggy.android.dodigitalmenu.model.response.d dVar, String str, int i2, boolean z2) {
        this.f46256a = z;
        this.b = dVar;
        this.f46257c = str;
        this.f46258d = i2;
        this.f46259e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f46256a == iVar.f46256a && Intrinsics.e(this.b, iVar.b) && this.f46257c.equals(iVar.f46257c) && this.f46258d == iVar.f46258d && this.f46259e == iVar.f46259e;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f46256a) * 31;
        in.swiggy.android.dodigitalmenu.model.response.d dVar = this.b;
        return Boolean.hashCode(this.f46259e) + androidx.camera.camera2.internal.l.b(this.f46258d, w.b((iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31, 31, this.f46257c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TablePinResult(isSuccess=");
        sb.append(this.f46256a);
        sb.append(", pinData=");
        sb.append(this.b);
        sb.append(", message=");
        androidx.compose.ui.unit.a.y(sb, this.f46257c, ", statusCode=", this.f46258d, ", requiresPinEntry=");
        return w.q(sb, this.f46259e, ")");
    }
}
