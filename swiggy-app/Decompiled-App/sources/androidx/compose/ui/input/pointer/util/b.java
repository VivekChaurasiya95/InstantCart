package androidx.compose.ui.input.pointer.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7581a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f7582c;

    public b(int i2) {
        this.f7581a = i2;
        switch (i2) {
            case 1:
                this.f7582c = new long[32];
                break;
            default:
                this.f7582c = new long[2];
                break;
        }
    }

    public final void a(long j2) {
        switch (this.f7581a) {
            case 0:
                if (!c(j2)) {
                    int i2 = this.b;
                    long[] jArrCopyOf = this.f7582c;
                    if (i2 >= jArrCopyOf.length) {
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i2 + 1, jArrCopyOf.length * 2));
                        this.f7582c = jArrCopyOf;
                    }
                    jArrCopyOf[i2] = j2;
                    if (i2 >= this.b) {
                        this.b = i2 + 1;
                    }
                }
                break;
            default:
                int i3 = this.b;
                long[] jArr = this.f7582c;
                if (i3 == jArr.length) {
                    this.f7582c = Arrays.copyOf(jArr, i3 * 2);
                }
                long[] jArr2 = this.f7582c;
                int i4 = this.b;
                this.b = i4 + 1;
                jArr2[i4] = j2;
                break;
        }
    }

    public void b() {
        this.b = 0;
    }

    public boolean c(long j2) {
        int i2 = this.b;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.f7582c[i3] == j2) {
                return true;
            }
        }
        return false;
    }

    public long d(int i2) {
        if (i2 >= 0 && i2 < this.b) {
            return this.f7582c[i2];
        }
        int i3 = this.b;
        StringBuilder sb = new StringBuilder(46);
        sb.append("Invalid index ");
        sb.append(i2);
        sb.append(", size is ");
        sb.append(i3);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public long e(int i2) {
        return this.f7582c[i2];
    }

    public int f() {
        return this.b;
    }

    public boolean g() {
        return this.b == 0;
    }

    public void h(long j2) {
        int i2 = this.b;
        int i3 = 0;
        while (i3 < i2) {
            if (j2 == this.f7582c[i3]) {
                int i4 = this.b - 1;
                while (i3 < i4) {
                    long[] jArr = this.f7582c;
                    int i5 = i3 + 1;
                    jArr[i3] = jArr[i5];
                    i3 = i5;
                }
                this.b--;
                return;
            }
            i3++;
        }
    }

    public void i(int i2) {
        int i3 = this.b;
        if (i2 < i3) {
            int i4 = i3 - 1;
            while (i2 < i4) {
                long[] jArr = this.f7582c;
                int i5 = i2 + 1;
                jArr[i2] = jArr[i5];
                i2 = i5;
            }
            this.b--;
        }
    }
}
