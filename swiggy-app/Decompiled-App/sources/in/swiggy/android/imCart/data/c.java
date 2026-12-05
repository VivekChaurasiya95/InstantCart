package in.swiggy.android.imCart.data;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52247a;

    public c(String str) {
        this.f52247a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f52247a, ((c) obj).f52247a);
    }

    public final int hashCode() {
        String str = this.f52247a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("Failure(message=", this.f52247a, ")");
    }
}
