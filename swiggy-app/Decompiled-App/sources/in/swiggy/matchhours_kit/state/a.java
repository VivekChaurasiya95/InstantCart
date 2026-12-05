package in.swiggy.matchhours_kit.state;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.matchhours_kit.data.a f85356c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(in.swiggy.matchhours_kit.data.a aVar) {
        super("consecutive_six", aVar);
        aVar.getClass();
        this.f85356c = aVar;
    }

    @Override // in.swiggy.matchhours_kit.state.f
    public final in.swiggy.matchhours_kit.data.a a() {
        return this.f85356c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f85356c, ((a) obj).f85356c);
    }

    public final int hashCode() {
        return this.f85356c.hashCode();
    }

    public final String toString() {
        return "ConsecutiveSixHit(matchStateData=" + this.f85356c + ")";
    }
}
