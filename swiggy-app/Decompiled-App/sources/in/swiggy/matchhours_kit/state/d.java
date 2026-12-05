package in.swiggy.matchhours_kit.state;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.matchhours_kit.data.a f85359c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(in.swiggy.matchhours_kit.data.a aVar) {
        super("six_hit", aVar);
        aVar.getClass();
        this.f85359c = aVar;
    }

    @Override // in.swiggy.matchhours_kit.state.f
    public final in.swiggy.matchhours_kit.data.a a() {
        return this.f85359c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f85359c, ((d) obj).f85359c);
    }

    public final int hashCode() {
        return this.f85359c.hashCode();
    }

    public final String toString() {
        return "SixHit(matchStateData=" + this.f85359c + ")";
    }
}
