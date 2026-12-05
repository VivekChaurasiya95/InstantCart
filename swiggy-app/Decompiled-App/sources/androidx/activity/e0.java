package androidx.activity;

import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends androidx.navigationevent.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f161a;
    public final LifecycleOwner b;

    public e0(d0 d0Var, LifecycleOwner lifecycleOwner) {
        d0Var.getClass();
        this.f161a = d0Var;
        this.b = lifecycleOwner;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.f161a, e0Var.f161a) && Intrinsics.e(this.b, e0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.f161a.hashCode() * 31;
        LifecycleOwner lifecycleOwner = this.b;
        return iHashCode + (lifecycleOwner == null ? 0 : lifecycleOwner.hashCode());
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.f161a + ", owner=" + this.b + ')';
    }
}
