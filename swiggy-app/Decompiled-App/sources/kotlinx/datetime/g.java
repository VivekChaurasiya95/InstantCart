package kotlinx.datetime;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g(with = kotlinx.datetime.serializers.h.class)
public final class g extends c {

    @NotNull
    public static final f Companion = new f();
    public final int b;

    public g(int i2) {
        this.b = i2;
        if (i2 > 0) {
            return;
        }
        kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Unit duration must be positive, but was ", " months."));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            return this.b == ((g) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ 131072;
    }

    public final String toString() {
        int i2 = this.b;
        if (i2 % 1200 == 0) {
            return j.a(i2 / 1200, "CENTURY");
        }
        if (i2 % 12 == 0) {
            return j.a(i2 / 12, "YEAR");
        }
        return i2 % 3 == 0 ? j.a(i2 / 3, "QUARTER") : j.a(i2, "MONTH");
    }
}
