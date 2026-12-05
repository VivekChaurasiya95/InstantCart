package in.swiggy.android.accounts.caching;

import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29263a;
    public final long b;

    public /* synthetic */ c(long j2, int i2, boolean z) {
        this.f29263a = (i2 & 1) == 0 ? false : z;
        if ((i2 & 2) == 0) {
            this.b = 60000L;
        } else {
            this.b = j2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f29263a == cVar.f29263a && this.b == cVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Boolean.hashCode(this.f29263a) * 31);
    }

    public final String toString() {
        return "ProfileAPICacheConfig(isEnabled=" + this.f29263a + ", ttl=" + this.b + ")";
    }

    public c() {
        this.f29263a = false;
        this.b = 60000L;
    }
}
