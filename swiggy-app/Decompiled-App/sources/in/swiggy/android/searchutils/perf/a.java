package in.swiggy.android.searchutils.perf;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64238a;

    public a(String str) {
        str.getClass();
        this.f64238a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f64238a, ((a) obj).f64238a);
    }

    public final int hashCode() {
        return this.f64238a.hashCode();
    }

    public final String toString() {
        return w.D("Session(submitSource=", this.f64238a, ")");
    }
}
