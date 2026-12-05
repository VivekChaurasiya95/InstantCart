package in.swiggy.android.dodigitalmenu.model.response;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46036a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f46037c;

    public k(int i2, String str, j jVar) {
        str.getClass();
        this.f46036a = i2;
        this.b = str;
        this.f46037c = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f46036a == kVar.f46036a && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f46037c, kVar.f46037c);
    }

    public final int hashCode() {
        int iB = w.b(Integer.hashCode(this.f46036a) * 31, 31, this.b);
        j jVar = this.f46037c;
        return iB + (jVar == null ? 0 : jVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f46036a, "VerifyPinResponse(statusCode=", ", statusMessage=", this.b, ", verifyPin=");
        sbN.append(this.f46037c);
        sbN.append(")");
        return sbN.toString();
    }
}
