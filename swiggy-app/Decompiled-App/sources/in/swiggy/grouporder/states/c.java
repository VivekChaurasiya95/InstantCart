package in.swiggy.grouporder.states;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84550a;
    public final in.swiggy.grouporder.e b;

    public c(String str, in.swiggy.grouporder.e eVar) {
        str.getClass();
        this.f84550a = str;
        this.b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return Intrinsics.e(this.f84550a, cVar.f84550a) && this.b == cVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84550a.hashCode() * 31);
    }

    public final String toString() {
        return "CreateGroupFullScreenQRState(qrCode=" + this.f84550a + ", goBack=" + this.b + ")";
    }
}
