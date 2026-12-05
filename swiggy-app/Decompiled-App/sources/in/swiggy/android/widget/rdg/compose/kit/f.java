package in.swiggy.android.widget.rdg.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76642a;

    public f(String str) {
        str.getClass();
        this.f76642a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f76642a, ((f) obj).f76642a);
    }

    public final int hashCode() {
        return this.f76642a.hashCode();
    }

    public final String toString() {
        return w.D("DishVisible(dishId=", this.f76642a, ")");
    }
}
