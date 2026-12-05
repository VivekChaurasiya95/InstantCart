package in.swiggy.android.web.tejas.resources;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f68621a;
    public final long b;

    public /* synthetic */ c(long j2, int i2, boolean z) {
        this.f68621a = (i2 & 1) == 0 ? false : z;
        if ((i2 & 2) == 0) {
            this.b = 15000L;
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
        return this.f68621a == cVar.f68621a && this.b == cVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Boolean.hashCode(this.f68621a) * 31);
    }

    public final String toString() {
        return "CacheResponseConfigData(isEnabled=" + this.f68621a + ", cacheTtl=" + this.b + ")";
    }

    public c() {
        this.f68621a = false;
        this.b = 15000L;
    }
}
