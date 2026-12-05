package in.swiggy.android.analytics.mixpanel;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@kotlinx.serialization.g
public final class e {

    @NotNull
    public static final d Companion = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30079a;
    public final boolean b;

    public /* synthetic */ e(int i2, int i3, boolean z) {
        this.f30079a = (i2 & 1) == 0 ? 20 : i3;
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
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
        return this.f30079a == eVar.f30079a && this.b == eVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.f30079a) * 31);
    }

    public final String toString() {
        return "ReplayWpConfigDto(flushInterval=" + this.f30079a + ", wifiOnly=" + this.b + ")";
    }

    public e() {
        this.f30079a = 20;
        this.b = false;
    }
}
