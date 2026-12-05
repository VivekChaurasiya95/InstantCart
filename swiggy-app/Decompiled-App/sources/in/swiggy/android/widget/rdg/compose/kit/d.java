package in.swiggy.android.widget.rdg.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76640a;

    public d(String str) {
        str.getClass();
        this.f76640a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f76640a, ((d) obj).f76640a);
    }

    public final int hashCode() {
        return this.f76640a.hashCode();
    }

    public final String toString() {
        return w.D("DishImageTap(dishId=", this.f76640a, ")");
    }
}
