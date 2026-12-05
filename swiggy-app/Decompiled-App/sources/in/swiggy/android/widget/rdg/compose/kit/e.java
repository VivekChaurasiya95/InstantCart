package in.swiggy.android.widget.rdg.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76641a;

    public e(String str) {
        str.getClass();
        this.f76641a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f76641a, ((e) obj).f76641a);
    }

    public final int hashCode() {
        return this.f76641a.hashCode();
    }

    public final String toString() {
        return w.D("DishTap(dishId=", this.f76641a, ")");
    }
}
