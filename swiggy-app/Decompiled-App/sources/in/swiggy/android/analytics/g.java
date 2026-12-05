package in.swiggy.android.analytics;

import defpackage.w;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class g {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30006a;
    public final int b;

    public /* synthetic */ g(int i2, int i3, int i4) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, e.f29997a.getDescriptor());
            throw null;
        }
        this.f30006a = i3;
        this.b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f30006a == gVar.f30006a && this.b == gVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f30006a) * 31);
    }

    public final String toString() {
        return w.l("SwiggylyticsEventConfig(realTimeMaxPersistEventsLimit=", ", nonRealTimeMaxPersistEventsLimit=", this.f30006a, this.b, ")");
    }

    public g() {
        this.f30006a = 2000;
        this.b = 2000;
    }
}
