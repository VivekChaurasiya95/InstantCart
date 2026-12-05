package in.swiggy.android.composer.feature.onboarding.data;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f38122a;
    public final Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38123c;

    public e(boolean z, Long l2, String str) {
        this.f38122a = z;
        this.b = l2;
        this.f38123c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f38122a == eVar.f38122a && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f38123c, eVar.f38123c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f38122a) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.f38123c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Timer(isTimerEnabled=");
        sb.append(this.f38122a);
        sb.append(", expiryInSeconds=");
        sb.append(this.b);
        sb.append(", prefixText=");
        return l.v(sb, this.f38123c, ")");
    }
}
