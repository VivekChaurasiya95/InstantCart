package kotlinx.datetime;

import j$.time.ZoneId;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g(with = kotlinx.datetime.serializers.j.class)
public class t {

    @NotNull
    public static final s Companion = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ZoneId f88426a;

    static {
        UtcOffset.Companion.getClass();
        UtcOffset utcOffset = UtcOffset.b;
        ZoneId zoneIdOf = ZoneId.of("UTC");
        zoneIdOf.getClass();
        utcOffset.getClass();
        zoneIdOf.getClass();
        new l(zoneIdOf);
    }

    public t(ZoneId zoneId) {
        zoneId.getClass();
        this.f88426a = zoneId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return Intrinsics.e(this.f88426a, ((t) obj).f88426a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f88426a.hashCode();
    }

    public final String toString() {
        String string = this.f88426a.toString();
        string.getClass();
        return string;
    }
}
