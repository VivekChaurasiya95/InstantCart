package in.swiggy.android.discovery.offer.halfcard;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42013a;

    public a(String str) {
        str.getClass();
        this.f42013a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f42013a, ((a) obj).f42013a);
    }

    public final int hashCode() {
        return this.f42013a.hashCode();
    }

    public final String toString() {
        return w.D("CopyState(text=", this.f42013a, ")");
    }
}
