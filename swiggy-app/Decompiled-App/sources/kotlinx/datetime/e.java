package kotlinx.datetime;

import com.newrelic.agent.android.util.Streams;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g(with = kotlinx.datetime.serializers.c.class)
public final class e extends c {

    @NotNull
    public static final d Companion = new d();
    public final int b;

    public e(int i2) {
        this.b = i2;
        if (i2 > 0) {
            return;
        }
        kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Unit duration must be positive, but was ", " days."));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.b == ((e) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ Streams.DEFAULT_BUFFER_SIZE;
    }

    public final String toString() {
        int i2 = this.b;
        return i2 % 7 == 0 ? j.a(i2 / 7, "WEEK") : j.a(i2, "DAY");
    }
}
