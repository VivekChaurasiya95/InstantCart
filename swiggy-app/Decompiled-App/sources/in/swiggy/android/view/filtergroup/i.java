package in.swiggy.android.view.filtergroup;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68236a;

    public i(String str) {
        str.getClass();
        this.f68236a = str;
    }

    @Override // in.swiggy.android.view.filtergroup.r
    public final String b() {
        return this.f68236a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.f68236a, ((i) obj).f68236a);
    }

    public final int hashCode() {
        return this.f68236a.hashCode();
    }

    public final String toString() {
        return w.D("Divider(id=", this.f68236a, ")");
    }
}
