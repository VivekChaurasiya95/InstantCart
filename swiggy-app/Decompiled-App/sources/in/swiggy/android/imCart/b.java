package in.swiggy.android.imCart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52003a;

    public b(String str) {
        str.getClass();
        this.f52003a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f52003a, ((b) obj).f52003a);
    }

    public final int hashCode() {
        return this.f52003a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Failure(message=", this.f52003a, ")");
    }
}
