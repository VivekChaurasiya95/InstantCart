package in.swiggy.android.feature.print.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49736a;

    public d(String str) {
        str.getClass();
        this.f49736a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f49736a, ((d) obj).f49736a);
    }

    public final int hashCode() {
        return this.f49736a.hashCode();
    }

    public final String toString() {
        return w.D("ChangeOrientation(orientation=", this.f49736a, ")");
    }
}
