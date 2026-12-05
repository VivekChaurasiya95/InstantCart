package in.swiggy.address.formV2.data;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27844a;
    public final String b;

    public e(String str, String str2) {
        str2.getClass();
        this.f27844a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f27844a.equals(eVar.f27844a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f27844a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("ExitWithResult(addressId=", this.f27844a, ", addressJson=", this.b, ")");
    }
}
