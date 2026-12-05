package org.bouncycastle.asn1;

import com.payu.threedsbase.constants.APIConstants;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public abstract class p extends n implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c[] f89352a;

    public p(d dVar) {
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
        this.f89352a = cVarArr;
    }

    public static p p(Object obj) {
        String strE;
        if (obj == null || (obj instanceof p)) {
            return (p) obj;
        }
        if (obj instanceof a0) {
            return p(((a0) obj).c());
        }
        if (obj instanceof byte[]) {
            try {
                return p(n.l((byte[]) obj));
            } catch (IOException e2) {
                strE = com.google.android.gms.internal.ads.a.e(e2, new StringBuilder("failed to construct sequence from byte[]: "));
            }
        } else {
            if (obj instanceof c) {
                n nVarC = ((c) obj).c();
                if (nVarC instanceof p) {
                    return (p) nVarC;
                }
            }
            strE = "unknown object in getInstance: ".concat(obj.getClass().getName());
        }
        com.google.gson.internal.c.t(strE);
        return null;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (nVar instanceof p) {
            p pVar = (p) nVar;
            int size = size();
            if (pVar.size() == size) {
                for (int i2 = 0; i2 < size; i2++) {
                    n nVarC = this.f89352a[i2].c();
                    n nVarC2 = pVar.f89352a[i2].c();
                    if (nVarC == nVarC2 || nVarC.h(nVarC2)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public int hashCode() {
        int length = this.f89352a.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 257) ^ this.f89352a[length].c().hashCode();
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Cloneable, org.bouncycastle.asn1.c[]] */
    public Iterator iterator() {
        return new org.bouncycastle.util.a(this.f89352a, 0);
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return true;
    }

    @Override // org.bouncycastle.asn1.n
    public n n() {
        s0 s0Var = new s0(this.f89352a);
        s0Var.b = -1;
        return s0Var;
    }

    @Override // org.bouncycastle.asn1.n
    public n o() {
        c1 c1Var = new c1(this.f89352a);
        c1Var.b = -1;
        return c1Var;
    }

    public c q(int i2) {
        return this.f89352a[i2];
    }

    public Enumeration r() {
        return new o(this, 0);
    }

    public c[] s() {
        return this.f89352a;
    }

    public int size() {
        return this.f89352a.length;
    }

    public final String toString() {
        int size = size();
        if (size == 0) {
            return APIConstants.AUTHENTICATION_INFO_VALUE;
        }
        StringBuffer stringBuffer = new StringBuffer("[");
        int i2 = 0;
        while (true) {
            stringBuffer.append(this.f89352a[i2]);
            i2++;
            if (i2 >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public p() {
        this.f89352a = d.f89284d;
    }

    public p(c[] cVarArr) {
        this.f89352a = cVarArr;
    }
}
