package org.bouncycastle.asn1;

import com.payu.threedsbase.constants.APIConstants;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q extends n implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c[] f89382a;
    public final boolean b;

    public q(d dVar) {
        c[] cVarArr;
        if (dVar == null) {
            com.google.gson.internal.c.s("'elementVector' cannot be null");
            throw null;
        }
        int i2 = dVar.b;
        if (i2 == 0) {
            cVarArr = d.f89284d;
        } else {
            c[] cVarArr2 = dVar.f89285a;
            if (cVarArr2.length == i2) {
                dVar.f89286c = true;
                cVarArr = cVarArr2;
            } else {
                cVarArr = new c[i2];
                System.arraycopy(cVarArr2, 0, cVarArr, 0, i2);
            }
        }
        this.f89382a = cVarArr;
        this.b = cVarArr.length < 2;
    }

    public static byte[] p(c cVar) {
        try {
            return cVar.c().g("DER");
        } catch (IOException unused) {
            com.google.gson.internal.c.t("cannot encode object added to SET");
            return null;
        }
    }

    public static boolean q(byte[] bArr, byte[] bArr2) {
        int i2 = bArr[0] & (-33);
        int i3 = bArr2[0] & (-33);
        if (i2 != i3) {
            return i2 < i3;
        }
        int iMin = Math.min(bArr.length, bArr2.length) - 1;
        for (int i4 = 1; i4 < iMin; i4++) {
            byte b = bArr[i4];
            byte b2 = bArr2[i4];
            if (b != b2) {
                return (b & 255) < (b2 & 255);
            }
        }
        return (bArr[iMin] & 255) <= (bArr2[iMin] & 255);
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (nVar instanceof q) {
            q qVar = (q) nVar;
            int length = this.f89382a.length;
            if (qVar.f89382a.length == length) {
                t0 t0Var = (t0) n();
                t0 t0Var2 = (t0) qVar.n();
                for (int i2 = 0; i2 < length; i2++) {
                    n nVarC = t0Var.f89382a[i2].c();
                    n nVarC2 = t0Var2.f89382a[i2].c();
                    if (nVarC == nVarC2 || nVarC.h(nVarC2)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        c[] cVarArr = this.f89382a;
        int length = cVarArr.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode += cVarArr[length].c().hashCode();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Cloneable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // java.lang.Iterable
    public final Iterator iterator() {
        c[] cVarArr = this.f89382a;
        return new org.bouncycastle.util.a(cVarArr.length < 1 ? d.f89284d : (c[]) cVarArr.clone(), 0);
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return true;
    }

    @Override // org.bouncycastle.asn1.n
    public n n() {
        int i2;
        boolean z = this.b;
        c[] cVarArr = this.f89382a;
        if (!z) {
            cVarArr = (c[]) cVarArr.clone();
            int length = cVarArr.length;
            if (length >= 2) {
                c cVar = cVarArr[0];
                c cVar2 = cVarArr[1];
                byte[] bArrP = p(cVar);
                byte[] bArrP2 = p(cVar2);
                if (q(bArrP2, bArrP)) {
                    cVar2 = cVar;
                    cVar = cVar2;
                    bArrP2 = bArrP;
                    bArrP = bArrP2;
                }
                for (int i3 = 2; i3 < length; i3++) {
                    c cVar3 = cVarArr[i3];
                    byte[] bArrP3 = p(cVar3);
                    if (q(bArrP2, bArrP3)) {
                        cVarArr[i3 - 2] = cVar;
                        cVar = cVar2;
                        bArrP = bArrP2;
                        cVar2 = cVar3;
                        bArrP2 = bArrP3;
                    } else if (q(bArrP, bArrP3)) {
                        cVarArr[i3 - 2] = cVar;
                        cVar = cVar3;
                        bArrP = bArrP3;
                    } else {
                        int i4 = i3 - 1;
                        while (true) {
                            i2 = i4 - 1;
                            if (i2 <= 0) {
                                break;
                            }
                            c cVar4 = cVarArr[i4 - 2];
                            if (q(p(cVar4), bArrP3)) {
                                break;
                            }
                            cVarArr[i2] = cVar4;
                            i4 = i2;
                        }
                        cVarArr[i2] = cVar3;
                    }
                }
                cVarArr[length - 2] = cVar;
                cVarArr[length - 1] = cVar2;
            }
        }
        t0 t0Var = new t0(0, true, cVarArr);
        t0Var.f89415d = -1;
        return t0Var;
    }

    @Override // org.bouncycastle.asn1.n
    public n o() {
        return new t0(1, this.b, this.f89382a);
    }

    public final String toString() {
        c[] cVarArr = this.f89382a;
        int length = cVarArr.length;
        if (length == 0) {
            return APIConstants.AUTHENTICATION_INFO_VALUE;
        }
        StringBuffer stringBuffer = new StringBuffer("[");
        int i2 = 0;
        while (true) {
            stringBuffer.append(cVarArr[i2]);
            i2++;
            if (i2 >= length) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public q() {
        this.f89382a = d.f89284d;
        this.b = true;
    }

    public q(n nVar) {
        if (nVar == null) {
            com.google.gson.internal.c.s("'element' cannot be null");
            throw null;
        }
        this.f89382a = new c[]{nVar};
        this.b = true;
    }

    public q(boolean z, c[] cVarArr) {
        this.f89382a = cVarArr;
        this.b = z || cVarArr.length < 2;
    }
}
