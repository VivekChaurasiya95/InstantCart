package in.swiggy.matchhours_kit.state;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.matchhours_kit.data.a f85360c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(in.swiggy.matchhours_kit.data.a aVar) {
        super("time_up", aVar);
        aVar.getClass();
        this.f85360c = aVar;
    }

    @Override // in.swiggy.matchhours_kit.state.f
    public final in.swiggy.matchhours_kit.data.a a() {
        return this.f85360c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f85360c, ((e) obj).f85360c);
    }

    public final int hashCode() {
        return this.f85360c.hashCode();
    }

    public final String toString() {
        return "TimesUp(matchStateData=" + this.f85360c + ")";
    }
}
