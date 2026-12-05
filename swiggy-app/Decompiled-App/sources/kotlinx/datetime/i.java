package kotlinx.datetime;

import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.internal.MathMethodsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g(with = kotlinx.datetime.serializers.i.class)
public final class i extends j {

    @NotNull
    public static final h Companion = new h();
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f88355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f88356d;

    public i(long j2) {
        this.b = j2;
        if (j2 <= 0) {
            kotlinx.io.a.q(defpackage.w.h(j2, "Unit duration must be positive, but was ", " ns."));
            throw null;
        }
        if (j2 % 3600000000000L == 0) {
            this.f88355c = "HOUR";
            this.f88356d = j2 / 3600000000000L;
            return;
        }
        if (j2 % 60000000000L == 0) {
            this.f88355c = "MINUTE";
            this.f88356d = j2 / 60000000000L;
            return;
        }
        if (j2 % MathMethodsKt.NANOS_PER_SECOND == 0) {
            this.f88355c = "SECOND";
            this.f88356d = j2 / MathMethodsKt.NANOS_PER_SECOND;
        } else if (j2 % Constants.Network.MAX_PAYLOAD_SIZE == 0) {
            this.f88355c = "MILLISECOND";
            this.f88356d = j2 / Constants.Network.MAX_PAYLOAD_SIZE;
        } else if (j2 % 1000 == 0) {
            this.f88355c = "MICROSECOND";
            this.f88356d = j2 / 1000;
        } else {
            this.f88355c = "NANOSECOND";
            this.f88356d = j2;
        }
    }

    public final i b(int i2) {
        return new i(Math.multiplyExact(this.b, i2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            return this.b == ((i) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.b;
        return ((int) j2) ^ ((int) (j2 >> 32));
    }

    public final String toString() {
        String str = this.f88355c;
        str.getClass();
        long j2 = this.f88356d;
        if (j2 == 1) {
            return str;
        }
        return j2 + '-' + str;
    }
}
