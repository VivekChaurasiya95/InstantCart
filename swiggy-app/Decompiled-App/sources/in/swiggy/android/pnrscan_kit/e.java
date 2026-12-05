package in.swiggy.android.pnrscan_kit;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class e {

    @NotNull
    public static final d Companion = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f62232a;
    public final long b;

    public /* synthetic */ e(long j2, int i2, boolean z) {
        this.f62232a = (i2 & 1) == 0 ? true : z;
        if ((i2 & 2) == 0) {
            this.b = 10L;
        } else {
            this.b = j2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f62232a == eVar.f62232a && this.b == eVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Boolean.hashCode(this.f62232a) * 31);
    }

    public final String toString() {
        return "LlmConfig(enabled=" + this.f62232a + ", timeout=" + this.b + ")";
    }

    public e() {
        this.f62232a = true;
        this.b = 10L;
    }
}
