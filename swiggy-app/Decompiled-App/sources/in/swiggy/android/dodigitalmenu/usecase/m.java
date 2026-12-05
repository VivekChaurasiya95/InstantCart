package in.swiggy.android.dodigitalmenu.usecase;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f46264a;
    public final in.swiggy.android.dodigitalmenu.model.response.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46267e;

    public m(boolean z, in.swiggy.android.dodigitalmenu.model.response.j jVar, String str, int i2, String str2) {
        str.getClass();
        this.f46264a = z;
        this.b = jVar;
        this.f46265c = str;
        this.f46266d = i2;
        this.f46267e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f46264a == mVar.f46264a && Intrinsics.e(this.b, mVar.b) && Intrinsics.e(this.f46265c, mVar.f46265c) && this.f46266d == mVar.f46266d && this.f46267e.equals(mVar.f46267e);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f46264a) * 31;
        in.swiggy.android.dodigitalmenu.model.response.j jVar = this.b;
        return this.f46267e.hashCode() + androidx.camera.camera2.internal.l.b(this.f46266d, w.b((iHashCode + (jVar == null ? 0 : jVar.hashCode())) * 31, 31, this.f46265c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerifyPinResult(isSuccess=");
        sb.append(this.f46264a);
        sb.append(", pinData=");
        sb.append(this.b);
        sb.append(", message=");
        androidx.compose.ui.unit.a.y(sb, this.f46265c, ", statusCode=", this.f46266d, ", parentOrderId=");
        return androidx.camera.camera2.internal.l.v(sb, this.f46267e, ")");
    }
}
