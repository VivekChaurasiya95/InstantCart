package in.swiggy.android.widget.quick.item.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76534a;

    public c(String str) {
        str.getClass();
        this.f76534a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f76534a, ((c) obj).f76534a);
    }

    public final int hashCode() {
        return this.f76534a.hashCode();
    }

    public final String toString() {
        return w.D("DishIncrement(dishId=", this.f76534a, ")");
    }
}
