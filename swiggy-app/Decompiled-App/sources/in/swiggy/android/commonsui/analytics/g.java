package in.swiggy.android.commonsui.analytics;

import defpackage.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32114a;
    public final int b;

    public /* synthetic */ g(int i2, int i3, int i4) {
        if ((i2 & 1) == 0) {
            this.f32114a = 100;
        } else {
            this.f32114a = i3;
        }
        if ((i2 & 2) == 0) {
            this.b = 100;
        } else {
            this.b = i4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f32114a == gVar.f32114a && this.b == gVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f32114a) * 31);
    }

    public final String toString() {
        return w.l("PercTrackerConfig(hPerc=", ", vPerc=", this.f32114a, this.b, ")");
    }

    public g() {
        this.f32114a = 100;
        this.b = 100;
    }
}
