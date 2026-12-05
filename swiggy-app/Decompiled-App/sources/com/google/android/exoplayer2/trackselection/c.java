package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import androidx.camera.camera2.internal.d2;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.l1;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f19240a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f19241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o0[] f19242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f19243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19244f;

    public c(l1 l1Var, int[] iArr) {
        o0[] o0VarArr;
        int i2 = 0;
        com.google.android.exoplayer2.util.c.i(iArr.length > 0);
        l1Var.getClass();
        this.f19240a = l1Var;
        int length = iArr.length;
        this.b = length;
        this.f19242d = new o0[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            o0VarArr = this.f19242d;
            if (i3 >= length2) {
                break;
            }
            o0VarArr[i3] = l1Var.f18630c[iArr[i3]];
            i3++;
        }
        Arrays.sort(o0VarArr, new d2(12));
        this.f19241c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.f19243e = new long[i4];
                return;
            } else {
                this.f19241c[i2] = l1Var.a(this.f19242d[i2]);
                i2++;
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public final boolean b(int i2, long j2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zC = c(i2, jElapsedRealtime);
        int i3 = 0;
        while (i3 < this.b && !zC) {
            zC = (i3 == i2 || c(i3, jElapsedRealtime)) ? false : true;
            i3++;
        }
        if (!zC) {
            return false;
        }
        long[] jArr = this.f19243e;
        long j3 = jArr[i2];
        int i4 = com.google.android.exoplayer2.util.x.f19759a;
        long j4 = jElapsedRealtime + j2;
        if (((j2 ^ j4) & (jElapsedRealtime ^ j4)) < 0) {
            j4 = Long.MAX_VALUE;
        }
        jArr[i2] = Math.max(j3, j4);
        return true;
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public final boolean c(int i2, long j2) {
        return this.f19243e[i2] > j2;
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public void disable() {
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public final o0 e(int i2) {
        return this.f19242d[i2];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f19240a == cVar.f19240a && Arrays.equals(this.f19241c, cVar.f19241c)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public final int f(int i2) {
        return this.f19241c[i2];
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public void g(float f2) {
    }

    public final int hashCode() {
        if (this.f19244f == 0) {
            this.f19244f = Arrays.hashCode(this.f19241c) + (System.identityHashCode(this.f19240a) * 31);
        }
        return this.f19244f;
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public final int j(int i2) {
        for (int i3 = 0; i3 < this.b; i3++) {
            if (this.f19241c[i3] == i2) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public final l1 k() {
        return this.f19240a;
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public final int length() {
        return this.f19241c.length;
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public void m() {
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public int n(long j2, List list) {
        return list.size();
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public final int o(o0 o0Var) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.f19242d[i2] == o0Var) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public final int q() {
        return this.f19241c[a()];
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public final o0 r() {
        return this.f19242d[a()];
    }
}
