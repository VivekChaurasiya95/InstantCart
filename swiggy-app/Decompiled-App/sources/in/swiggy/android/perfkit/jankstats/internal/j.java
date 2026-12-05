package in.swiggy.android.perfkit.jankstats.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61906a;
    public final io.ktor.client.plugins.api.c b;

    public j(String str) {
        io.ktor.client.plugins.api.c cVar = new io.ktor.client.plugins.api.c(29);
        this.f61906a = str;
        this.b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f61906a, jVar.f61906a) && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f61906a.hashCode() * 31);
    }

    public final String toString() {
        return "ActiveVisit(token=" + this.f61906a + ", counters=" + this.b + ")";
    }
}
