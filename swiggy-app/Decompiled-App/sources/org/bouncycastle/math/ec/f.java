package org.bouncycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f89727j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f89728k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f89729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f89730m;
    public o n;

    public f(int i2, int i3, int i4, int i5, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        super(i2, i3, i4, i5);
        this.f89727j = i2;
        this.f89728k = i3;
        this.f89729l = i4;
        this.f89730m = i5;
        this.f89736d = bigInteger3;
        this.f89737e = bigInteger4;
        this.n = new o(this, null, null, 0);
        this.b = j(bigInteger);
        this.f89735c = j(bigInteger2);
        this.f89738f = 6;
    }

    @Override // org.bouncycastle.math.ec.h
    public final h a() {
        int i2 = this.f89727j;
        int i3 = this.f89728k;
        int i4 = this.f89729l;
        int i5 = this.f89730m;
        m mVar = this.b;
        m mVar2 = this.f89735c;
        BigInteger bigInteger = this.f89736d;
        BigInteger bigInteger2 = this.f89737e;
        f fVar = new f(i2, i3, i4, i5);
        fVar.f89727j = i2;
        fVar.f89728k = i3;
        fVar.f89729l = i4;
        fVar.f89730m = i5;
        fVar.f89736d = bigInteger;
        fVar.f89737e = bigInteger2;
        fVar.n = new o(fVar, null, null, 0);
        fVar.b = mVar;
        fVar.f89735c = mVar2;
        fVar.f89738f = 6;
        return fVar;
    }

    @Override // org.bouncycastle.math.ec.h
    public final b0 b(q[] qVarArr, int i2) {
        int i3 = this.f89728k;
        int i4 = this.f89730m;
        int i5 = (this.f89727j + 63) >>> 6;
        int i6 = this.f89729l;
        int[] iArr = (i6 == 0 && i4 == 0) ? new int[]{i3} : new int[]{i3, i6, i4};
        long[] jArr = new long[i2 * i5 * 2];
        int i7 = 0;
        for (int i8 = 0; i8 < i2; i8++) {
            q qVar = qVarArr[i8];
            long[] jArr2 = ((k) qVar.b).f89744j.f89778a;
            System.arraycopy(jArr2, 0, jArr, i7, jArr2.length);
            int i9 = i7 + i5;
            long[] jArr3 = ((k) qVar.f89752c).f89744j.f89778a;
            System.arraycopy(jArr3, 0, jArr, i9, jArr3.length);
            i7 = i9 + i5;
        }
        return new e(this, i2, i5, jArr, iArr);
    }

    @Override // org.bouncycastle.math.ec.h
    public final n c() {
        return t() ? new r(2) : super.c();
    }

    @Override // org.bouncycastle.math.ec.h
    public final q e(m mVar, m mVar2) {
        return new o(this, mVar, mVar2, 0);
    }

    @Override // org.bouncycastle.math.ec.h
    public final q f(m mVar, m mVar2, m[] mVarArr) {
        return new o(this, mVar, mVar2, mVarArr, 0);
    }

    @Override // org.bouncycastle.math.ec.h
    public final m j(BigInteger bigInteger) {
        int i2 = this.f89727j;
        int i3 = this.f89728k;
        int i4 = this.f89729l;
        int i5 = this.f89730m;
        k kVar = new k();
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > i2) {
            com.google.gson.internal.c.t("x value invalid in F2m field element");
            return null;
        }
        if (i4 == 0 && i5 == 0) {
            kVar.f89741g = 2;
            kVar.f89743i = new int[]{i3};
        } else {
            if (i4 >= i5) {
                com.google.gson.internal.c.t("k2 must be smaller than k3");
                return null;
            }
            if (i4 <= 0) {
                com.google.gson.internal.c.t("k2 must be larger than 0");
                return null;
            }
            kVar.f89741g = 3;
            kVar.f89743i = new int[]{i3, i4, i5};
        }
        kVar.f89742h = i2;
        u uVar = new u();
        if (bigInteger.signum() < 0) {
            com.google.gson.internal.c.t("invalid F2m field value");
            return null;
        }
        int i6 = 1;
        if (bigInteger.signum() == 0) {
            uVar.f89778a = new long[]{0};
        } else {
            byte[] byteArray = bigInteger.toByteArray();
            int length = byteArray.length;
            if (byteArray[0] == 0) {
                length--;
            } else {
                i6 = 0;
            }
            int i7 = (length + 7) / 8;
            uVar.f89778a = new long[i7];
            int i8 = i7 - 1;
            int i9 = (length % 8) + i6;
            if (i6 < i9) {
                long j2 = 0;
                while (i6 < i9) {
                    j2 = (j2 << 8) | ((long) (byteArray[i6] & 255));
                    i6++;
                }
                uVar.f89778a[i8] = j2;
                i8 = i7 - 2;
            }
            while (i8 >= 0) {
                int i10 = 0;
                long j3 = 0;
                while (i10 < 8) {
                    j3 = (j3 << 8) | ((long) (byteArray[i6] & 255));
                    i10++;
                    i6++;
                }
                uVar.f89778a[i8] = j3;
                i8--;
            }
        }
        kVar.f89744j = uVar;
        return kVar;
    }

    @Override // org.bouncycastle.math.ec.h
    public final int k() {
        return this.f89727j;
    }

    @Override // org.bouncycastle.math.ec.h
    public final q l() {
        return this.n;
    }

    @Override // org.bouncycastle.math.ec.h
    public final boolean r(int i2) {
        return i2 == 0 || i2 == 1 || i2 == 6;
    }

    public f(int i2, int i3, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this(i2, i3, 0, 0, bigInteger, bigInteger2, bigInteger3, bigInteger4);
    }
}
