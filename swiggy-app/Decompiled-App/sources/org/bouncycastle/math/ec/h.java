package org.bouncycastle.math.ec;

import androidx.core.view.d2;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.bouncycastle.math.field.a f89734a;
    public m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f89735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f89736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f89737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f89738f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public org.bouncycastle.math.ec.endo.b f89739g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f89740h = null;

    public h(org.bouncycastle.math.field.a aVar) {
        this.f89734a = aVar;
    }

    public abstract h a();

    public b0 b(q[] qVarArr, int i2) {
        int iK = (k() + 7) >>> 3;
        byte[] bArr = new byte[i2 * iK * 2];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            q qVar = qVarArr[i4];
            byte[] byteArray = qVar.b.t().toByteArray();
            byte[] byteArray2 = qVar.f89752c.t().toByteArray();
            int i5 = 1;
            int i6 = byteArray.length > iK ? 1 : 0;
            int length = byteArray.length - i6;
            if (byteArray2.length <= iK) {
                i5 = 0;
            }
            int length2 = byteArray2.length - i5;
            int i7 = i3 + iK;
            System.arraycopy(byteArray, i6, bArr, i7 - length, length);
            i3 = i7 + iK;
            System.arraycopy(byteArray2, i5, bArr, i3 - length2, length2);
        }
        return new b(this, i2, iK, bArr);
    }

    public n c() {
        org.bouncycastle.math.ec.endo.b bVar = this.f89739g;
        return bVar instanceof org.bouncycastle.math.ec.endo.b ? new t(this, bVar) : new r(1);
    }

    public q d(BigInteger bigInteger, BigInteger bigInteger2) {
        return e(j(bigInteger), j(bigInteger2));
    }

    public abstract q e(m mVar, m mVar2);

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof h) && i((h) obj);
        }
        return true;
    }

    public abstract q f(m mVar, m mVar2, m[] mVarArr);

    public final q g(byte[] bArr) {
        q qVarL;
        int iK = (k() + 7) / 8;
        byte b = bArr[0];
        if (b != 0) {
            if (b == 2 || b == 3) {
                if (bArr.length != iK + 1) {
                    com.google.gson.internal.c.t("Incorrect length for compressed encoding");
                    return null;
                }
                qVarL = h(org.bouncycastle.util.b.h(1, bArr, iK), b & 1);
                if (!qVarL.i(true, true)) {
                    com.google.gson.internal.c.t("Invalid point");
                    return null;
                }
            } else if (b != 4) {
                if (b != 6 && b != 7) {
                    d2.q(Integer.toString(b, 16), "Invalid point encoding 0x");
                    return null;
                }
                if (bArr.length != (iK * 2) + 1) {
                    com.google.gson.internal.c.t("Incorrect length for hybrid encoding");
                    return null;
                }
                BigInteger bigIntegerH = org.bouncycastle.util.b.h(1, bArr, iK);
                BigInteger bigIntegerH2 = org.bouncycastle.util.b.h(iK + 1, bArr, iK);
                if (bigIntegerH2.testBit(0) != (b == 7)) {
                    com.google.gson.internal.c.t("Inconsistent Y coordinate in hybrid encoding");
                    return null;
                }
                qVarL = s(bigIntegerH, bigIntegerH2);
            } else {
                if (bArr.length != (iK * 2) + 1) {
                    com.google.gson.internal.c.t("Incorrect length for uncompressed encoding");
                    return null;
                }
                qVarL = s(org.bouncycastle.util.b.h(1, bArr, iK), org.bouncycastle.util.b.h(iK + 1, bArr, iK));
            }
        } else {
            if (bArr.length != 1) {
                com.google.gson.internal.c.t("Incorrect length for infinity encoding");
                return null;
            }
            qVarL = l();
        }
        if (b == 0 || !qVarL.j()) {
            return qVarL;
        }
        com.google.gson.internal.c.t("Invalid infinity encoding");
        return null;
    }

    public abstract q h(BigInteger bigInteger, int i2);

    public final int hashCode() {
        return Integer.rotateLeft(this.f89735c.t().hashCode(), 16) ^ (this.f89734a.hashCode() ^ Integer.rotateLeft(this.b.t().hashCode(), 8));
    }

    public final boolean i(h hVar) {
        if (this != hVar) {
            return hVar != null && this.f89734a.equals(hVar.f89734a) && this.b.t().equals(hVar.b.t()) && this.f89735c.t().equals(hVar.f89735c.t());
        }
        return true;
    }

    public abstract m j(BigInteger bigInteger);

    public abstract int k();

    public abstract q l();

    public q m(q qVar) {
        if (this == qVar.f89751a) {
            return qVar;
        }
        if (qVar.j()) {
            return l();
        }
        q qVarN = qVar.n();
        return d(qVarN.b.t(), qVarN.g().t());
    }

    public abstract boolean n(BigInteger bigInteger);

    public final void o(q[] qVarArr, int i2, int i3, m mVar) {
        if (i2 < 0 || i3 < 0 || i2 > qVarArr.length - i3) {
            com.google.gson.internal.c.t("invalid range specified for 'points'");
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            q qVar = qVarArr[i2 + i4];
            if (qVar != null && this != qVar.f89751a) {
                com.google.gson.internal.c.t("'points' entries must be null or on this curve");
                return;
            }
        }
        int i5 = this.f89738f;
        if (i5 == 0 || i5 == 5) {
            if (mVar == null) {
                return;
            }
            com.google.gson.internal.c.t("'iso' not valid for affine coordinates");
            return;
        }
        m[] mVarArr = new m[i3];
        int[] iArr = new int[i3];
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = i2 + i7;
            q qVar2 = qVarArr[i8];
            if (qVar2 != null && (mVar != null || !qVar2.k())) {
                mVarArr[i6] = qVar2.h();
                iArr[i6] = i8;
                i6++;
            }
        }
        if (i6 == 0) {
            return;
        }
        m[] mVarArr2 = new m[i6];
        mVarArr2[0] = mVarArr[0];
        int i9 = 0;
        while (true) {
            int i10 = i9 + 1;
            if (i10 >= i6) {
                break;
            }
            mVarArr2[i10] = mVarArr2[i9].j(mVarArr[i10]);
            i9 = i10;
        }
        if (mVar != null) {
            mVarArr2[i9] = mVarArr2[i9].j(mVar);
        }
        m mVarG = mVarArr2[i9].g();
        while (i9 > 0) {
            int i11 = i9 - 1;
            m mVar2 = mVarArr[i9];
            mVarArr[i9] = mVarArr2[i11].j(mVarG);
            mVarG = mVarG.j(mVar2);
            i9 = i11;
        }
        mVarArr[0] = mVarG;
        for (int i12 = 0; i12 < i6; i12++) {
            int i13 = iArr[i12];
            qVarArr[i13] = qVarArr[i13].o(mVarArr[i12]);
        }
    }

    public final w p(q qVar, String str, v vVar) {
        Hashtable hashtable;
        w wVarI;
        if (qVar == null || this != qVar.f89751a) {
            com.google.gson.internal.c.t("'point' must be non-null and on this curve");
            return null;
        }
        synchronized (qVar) {
            try {
                hashtable = qVar.f89754e;
                if (hashtable == null) {
                    hashtable = new Hashtable(4);
                    qVar.f89754e = hashtable;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (hashtable) {
            try {
                w wVar = (w) hashtable.get(str);
                wVarI = vVar.i(wVar);
                if (wVarI != wVar) {
                    hashtable.put(str, wVarI);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return wVarI;
    }

    public abstract m q(SecureRandom secureRandom);

    public abstract boolean r(int i2);

    public final q s(BigInteger bigInteger, BigInteger bigInteger2) {
        q qVarD = d(bigInteger, bigInteger2);
        if (qVarD.i(false, true)) {
            return qVarD;
        }
        com.google.gson.internal.c.t("Invalid point coordinates");
        return null;
    }
}
