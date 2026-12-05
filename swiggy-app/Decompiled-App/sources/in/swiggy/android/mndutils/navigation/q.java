package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mndutils.model.i f57357a;

    public q(in.swiggy.android.mndutils.model.i iVar) {
        this.f57357a = iVar;
    }

    public final in.swiggy.android.mndutils.model.i a() {
        return this.f57357a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && Intrinsics.e(this.f57357a, ((q) obj).f57357a);
    }

    public final int hashCode() {
        in.swiggy.android.mndutils.model.i iVar = this.f57357a;
        if (iVar == null) {
            return 0;
        }
        return iVar.hashCode();
    }

    public final String toString() {
        return "DineoutLoyaltyUpdateConfigData(lottieConfigData=" + this.f57357a + ")";
    }
}
