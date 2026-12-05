package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final class a2 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f16858a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f16861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.exoplayer2.source.ads.b f16863g = com.google.android.exoplayer2.source.ads.b.f18165f;

    public final long a(int i2, int i3) {
        com.google.android.exoplayer2.source.ads.a aVarA = this.f16863g.a(i2);
        if (aVarA.b != -1) {
            return aVarA.f18162e[i3];
        }
        return -9223372036854775807L;
    }

    public final int b(long j2) {
        com.google.android.exoplayer2.source.ads.a aVarA;
        int i2;
        com.google.android.exoplayer2.source.ads.b bVar = this.f16863g;
        long j3 = this.f16860d;
        int i3 = bVar.f18168a;
        if (j2 != Long.MIN_VALUE && (j3 == -9223372036854775807L || j2 < j3)) {
            int i4 = bVar.f18170d;
            while (i4 < i3 && ((bVar.a(i4).f18159a != Long.MIN_VALUE && bVar.a(i4).f18159a <= j2) || ((i2 = (aVarA = bVar.a(i4)).b) != -1 && aVarA.a(-1) >= i2))) {
                i4++;
            }
            if (i4 < i3) {
                return i4;
            }
        }
        return -1;
    }

    public final int c(long j2) {
        com.google.android.exoplayer2.source.ads.b bVar = this.f16863g;
        long j3 = this.f16860d;
        int i2 = bVar.f18168a - 1;
        while (i2 >= 0 && j2 != Long.MIN_VALUE) {
            long j4 = bVar.a(i2).f18159a;
            if (j4 != Long.MIN_VALUE) {
                if (j2 >= j4) {
                    break;
                }
                i2--;
            } else {
                if (j3 != -9223372036854775807L && j2 >= j3) {
                    break;
                }
                i2--;
            }
        }
        if (i2 >= 0) {
            com.google.android.exoplayer2.source.ads.a aVarA = bVar.a(i2);
            int i3 = aVarA.b;
            if (i3 != -1) {
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = aVarA.f18161d[i4];
                    if (i5 != 0 && i5 != 1) {
                    }
                }
            }
            return i2;
        }
        return -1;
    }

    public final long d(int i2) {
        return this.f16863g.a(i2).f18159a;
    }

    public final int e(int i2, int i3) {
        com.google.android.exoplayer2.source.ads.a aVarA = this.f16863g.a(i2);
        if (aVarA.b != -1) {
            return aVarA.f18161d[i3];
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a2.class.equals(obj.getClass())) {
            a2 a2Var = (a2) obj;
            if (com.google.android.exoplayer2.util.x.a(this.f16858a, a2Var.f16858a) && com.google.android.exoplayer2.util.x.a(this.b, a2Var.b) && this.f16859c == a2Var.f16859c && this.f16860d == a2Var.f16860d && this.f16861e == a2Var.f16861e && this.f16862f == a2Var.f16862f && com.google.android.exoplayer2.util.x.a(this.f16863g, a2Var.f16863g)) {
                return true;
            }
        }
        return false;
    }

    public final int f(int i2) {
        return this.f16863g.a(i2).a(-1);
    }

    public final boolean g(int i2) {
        return this.f16863g.a(i2).f18164g;
    }

    public final void h(Object obj, Object obj2, int i2, long j2, long j3, com.google.android.exoplayer2.source.ads.b bVar, boolean z) {
        this.f16858a = obj;
        this.b = obj2;
        this.f16859c = i2;
        this.f16860d = j2;
        this.f16861e = j3;
        this.f16863g = bVar;
        this.f16862f = z;
    }

    public final int hashCode() {
        Object obj = this.f16858a;
        int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.b;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f16859c) * 31;
        long j2 = this.f16860d;
        int i2 = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f16861e;
        return this.f16863g.hashCode() + ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f16862f ? 1 : 0)) * 31);
    }
}
