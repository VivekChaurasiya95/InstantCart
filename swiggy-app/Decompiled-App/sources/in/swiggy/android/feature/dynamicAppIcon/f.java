package in.swiggy.android.feature.dynamicAppIcon;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Long f48638a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f48639c;

    public f(Long l2, int i2, boolean z) {
        this.f48638a = l2;
        this.b = i2;
        this.f48639c = z;
    }

    public final Long a() {
        return this.f48638a;
    }

    public final int b() {
        return this.b;
    }

    public final boolean c() {
        return this.f48639c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f48638a, fVar.f48638a) && this.b == fVar.b && this.f48639c == fVar.f48639c;
    }

    public final int hashCode() {
        Long l2 = this.f48638a;
        return Boolean.hashCode(this.f48639c) + l.b(this.b, (l2 == null ? 0 : l2.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PendingUniqueWork(nextScheduleMillis=");
        sb.append(this.f48638a);
        sb.append(", runAttemptCount=");
        sb.append(this.b);
        sb.append(", isRunning=");
        return w.q(sb, this.f48639c, ")");
    }
}
