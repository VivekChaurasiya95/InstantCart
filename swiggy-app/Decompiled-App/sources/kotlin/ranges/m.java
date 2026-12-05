package kotlin.ranges;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class m implements Iterable, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final l f87492d = new l(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f87493a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f87494c;

    public m(long j2, long j3, long j4) {
        if (j4 == 0) {
            com.google.gson.internal.c.t("Step must be non-zero.");
            throw null;
        }
        if (j4 == Long.MIN_VALUE) {
            com.google.gson.internal.c.t("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.f87493a = j2;
        if (j4 > 0) {
            if (j2 < j3) {
                long j5 = j3 % j4;
                long j6 = j2 % j4;
                long j7 = ((j5 < 0 ? j5 + j4 : j5) - (j6 < 0 ? j6 + j4 : j6)) % j4;
                j3 -= j7 < 0 ? j7 + j4 : j7;
            }
        } else {
            if (j4 >= 0) {
                com.google.gson.internal.c.t("Step is zero.");
                throw null;
            }
            if (j2 > j3) {
                long j8 = -j4;
                long j9 = j2 % j8;
                long j10 = j3 % j8;
                long j11 = ((j9 < 0 ? j9 + j8 : j9) - (j10 < 0 ? j10 + j8 : j10)) % j8;
                j3 += j11 < 0 ? j11 + j8 : j11;
            }
        }
        this.b = j3;
        this.f87494c = j4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        if (isEmpty() && ((m) obj).isEmpty()) {
            return true;
        }
        m mVar = (m) obj;
        return this.f87493a == mVar.f87493a && this.b == mVar.b && this.f87494c == mVar.f87494c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Long.hashCode(this.f87494c) + androidx.camera.camera2.internal.l.c(Long.hashCode(this.f87493a) * 31, 31, this.b);
    }

    public boolean isEmpty() {
        long j2 = this.f87494c;
        long j3 = this.b;
        long j4 = this.f87493a;
        if (j2 > 0) {
            return j4 > j3;
        }
        return j4 < j3;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new n(this.f87493a, this.b, this.f87494c);
    }

    public String toString() {
        StringBuilder sb;
        long j2 = this.f87494c;
        long j3 = this.b;
        long j4 = this.f87493a;
        if (j2 > 0) {
            sb = new StringBuilder();
            sb.append(j4);
            sb.append("..");
            sb.append(j3);
            sb.append(" step ");
            sb.append(j2);
        } else {
            sb = new StringBuilder();
            sb.append(j4);
            sb.append(" downTo ");
            sb.append(j3);
            sb.append(" step ");
            sb.append(-j2);
        }
        return sb.toString();
    }
}
