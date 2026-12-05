package in.swiggy.android.widget.rdg.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76639a;

    public c(String str) {
        str.getClass();
        this.f76639a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f76639a, ((c) obj).f76639a);
    }

    public final int hashCode() {
        return this.f76639a.hashCode();
    }

    public final String toString() {
        return w.D("DishDecrementTap(dishId=", this.f76639a, ")");
    }
}
