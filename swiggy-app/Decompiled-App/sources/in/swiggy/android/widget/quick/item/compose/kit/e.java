package in.swiggy.android.widget.quick.item.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76536a;

    public e(String str) {
        str.getClass();
        this.f76536a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f76536a, ((e) obj).f76536a);
    }

    public final int hashCode() {
        return this.f76536a.hashCode();
    }

    public final String toString() {
        return w.D("DishTap(dishId=", this.f76536a, ")");
    }
}
