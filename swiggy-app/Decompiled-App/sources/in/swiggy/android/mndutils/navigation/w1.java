package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class w1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.matchhours_kit.state.f f57411a;

    public w1(in.swiggy.matchhours_kit.state.f fVar) {
        fVar.getClass();
        this.f57411a = fVar;
    }

    public final in.swiggy.matchhours_kit.state.f a() {
        return this.f57411a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w1) && Intrinsics.e(this.f57411a, ((w1) obj).f57411a);
    }

    public final int hashCode() {
        return this.f57411a.hashCode();
    }

    public final String toString() {
        return "MatchStateUpdate(state=" + this.f57411a + ")";
    }
}
