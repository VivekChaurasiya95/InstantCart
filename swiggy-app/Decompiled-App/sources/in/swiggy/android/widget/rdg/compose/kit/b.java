package in.swiggy.android.widget.rdg.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76638a;

    public b(String str) {
        str.getClass();
        this.f76638a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f76638a, ((b) obj).f76638a);
    }

    public final int hashCode() {
        return this.f76638a.hashCode();
    }

    public final String toString() {
        return w.D("DishAddTap(dishId=", this.f76638a, ")");
    }
}
