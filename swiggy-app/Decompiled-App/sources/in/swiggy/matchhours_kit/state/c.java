package in.swiggy.matchhours_kit.state;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.matchhours_kit.data.a f85358c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(in.swiggy.matchhours_kit.data.a aVar) {
        super("match_hours", aVar);
        aVar.getClass();
        this.f85358c = aVar;
    }

    @Override // in.swiggy.matchhours_kit.state.f
    public final in.swiggy.matchhours_kit.data.a a() {
        return this.f85358c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f85358c, ((c) obj).f85358c);
    }

    public final int hashCode() {
        return this.f85358c.hashCode();
    }

    public final String toString() {
        return "MatchHour(matchStateData=" + this.f85358c + ")";
    }
}
