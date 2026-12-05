package in.swiggy.dls.im.componentkit.croutons.cart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends in.swiggy.android.swiggylynx.utils.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83482a;

    public b(String str) {
        str.getClass();
        this.f83482a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f83482a, ((b) obj).f83482a);
    }

    public final int hashCode() {
        return this.f83482a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Decrement(productId=", this.f83482a, ")");
    }
}
