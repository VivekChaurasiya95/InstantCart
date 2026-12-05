package in.swiggy.android.search.query.compose;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63445a;

    public g(String str) {
        str.getClass();
        this.f63445a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f63445a, ((g) obj).f63445a);
    }

    public final int hashCode() {
        return this.f63445a.hashCode();
    }

    public final String toString() {
        return w.D("TextChanged(raw=", this.f63445a, ")");
    }
}
