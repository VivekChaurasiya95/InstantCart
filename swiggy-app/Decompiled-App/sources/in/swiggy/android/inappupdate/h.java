package in.swiggy.android.inappupdate;

import defpackage.w;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class h {

    @NotNull
    public static final g Companion = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53403a;
    public final int b;

    public /* synthetic */ h(int i2, int i3, int i4) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, f.f53402a.getDescriptor());
            throw null;
        }
        this.f53403a = i3;
        this.b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f53403a == hVar.f53403a && this.b == hVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f53403a) * 31);
    }

    public final String toString() {
        return w.l("InAppUpdateFrequencyConfig(maxCount=", ", windowDays=", this.f53403a, this.b, ")");
    }

    public h(int i2, int i3) {
        this.f53403a = i2;
        this.b = i3;
    }
}
