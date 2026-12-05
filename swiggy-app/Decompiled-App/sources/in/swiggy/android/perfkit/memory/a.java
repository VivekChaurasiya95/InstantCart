package in.swiggy.android.perfkit.memory;

import androidx.camera.camera2.internal.l;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f61926a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f61927c;

    public a(long j2, int i2, boolean z) {
        this.f61926a = j2;
        this.b = i2;
        this.f61927c = z;
    }

    public final Map a() {
        return p0.g(new Pair("totalRamMb", Long.valueOf(this.f61926a)), new Pair("memoryClassMb", Integer.valueOf(this.b)), new Pair("isLowRamDevice", Boolean.valueOf(this.f61927c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f61926a == aVar.f61926a && this.b == aVar.b && this.f61927c == aVar.f61927c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f61927c) + l.b(this.b, Long.hashCode(this.f61926a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceMemoryInfo(totalRamMb=");
        sb.append(this.f61926a);
        sb.append(", memoryClassMb=");
        sb.append(this.b);
        return com.airbnb.lottie.compose.a.q(sb, ", isLowRamDevice=", this.f61927c, ")");
    }
}
