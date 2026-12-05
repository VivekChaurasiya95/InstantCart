package in.swiggy.android.dodigitalmenu.model.response;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46035a;
    public final String b;

    public j(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f46035a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f46035a, jVar.f46035a) && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f46035a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("VerifyPinData(status=", this.f46035a, ", parentOrderId=", this.b, ")");
    }
}
