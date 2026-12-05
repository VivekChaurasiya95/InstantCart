package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class gf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34984a;
    public final int b;

    public gf(int i2, int i3) {
        this.f34984a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gf)) {
            return false;
        }
        gf gfVar = (gf) obj;
        return this.f34984a == gfVar.f34984a && this.b == gfVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f34984a) * 31);
    }

    public final String toString() {
        return defpackage.w.l("MenuProgressiveProfilingTriggerConfig(enableFilterTriggerCount=", ", disableFilterTriggerCount=", this.f34984a, this.b, ")");
    }
}
