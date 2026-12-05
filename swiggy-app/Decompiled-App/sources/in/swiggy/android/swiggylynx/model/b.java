package in.swiggy.android.swiggylynx.model;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64908a;
    public final String b;

    public b(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f64908a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f64908a, bVar.f64908a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f64908a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("RequestWrapper(portalRequestId=", this.f64908a, ", jpRequestId=", this.b, ")");
    }
}
