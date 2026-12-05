package in.swiggy.android.overlays.network;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61434a;
    public final String b;

    public j(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f61434a = str;
        this.b = str2;
    }

    public final String a() {
        return this.f61434a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f61434a, jVar.f61434a) && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f61434a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("ReturnPollInfo(parentOrderId=", this.f61434a, ", returnId=", this.b, ")");
    }
}
