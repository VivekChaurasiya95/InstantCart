package androidx.collection;

import java.util.Arrays;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f2114a;
    public int b;

    public d0(int i2) {
        this.f2114a = i2 == 0 ? t.f2196a : new long[i2];
    }

    public final void a(long j2) {
        int i2 = this.b + 1;
        long[] jArr = this.f2114a;
        if (jArr.length < i2) {
            this.f2114a = Arrays.copyOf(jArr, Math.max(i2, (jArr.length * 3) / 2));
        }
        long[] jArr2 = this.f2114a;
        int i3 = this.b;
        jArr2[i3] = j2;
        this.b = i3 + 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d0) {
            d0 d0Var = (d0) obj;
            int i2 = d0Var.b;
            int i3 = this.b;
            if (i2 == i3) {
                long[] jArr = this.f2114a;
                long[] jArr2 = d0Var.f2114a;
                IntRange intRangeK = kotlin.ranges.r.k(0, i3);
                int i4 = intRangeK.f87487a;
                int i5 = intRangeK.b;
                if (i4 > i5) {
                    return true;
                }
                while (jArr[i4] == jArr2[i4]) {
                    if (i4 == i5) {
                        return true;
                    }
                    i4++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        long[] jArr = this.f2114a;
        int i2 = this.b;
        int iHashCode = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iHashCode += Long.hashCode(jArr[i3]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        long[] jArr = this.f2114a;
        int i2 = this.b;
        for (int i3 = 0; i3 < i2; i3++) {
            long j2 = jArr[i3];
            if (i3 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i3 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(j2);
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public /* synthetic */ d0() {
        this(16);
    }
}
