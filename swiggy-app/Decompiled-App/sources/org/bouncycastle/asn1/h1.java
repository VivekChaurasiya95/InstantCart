package org.bouncycastle.asn1;

import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class h1 extends p {
    public byte[] b;

    @Override // org.bouncycastle.asn1.p, org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final synchronized int hashCode() {
        t();
        return super.hashCode();
    }

    @Override // org.bouncycastle.asn1.n
    public final synchronized void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) {
        try {
            byte[] bArr = this.b;
            if (bArr != null) {
                dVar.o(48, z, bArr);
            } else {
                super.o().i(dVar, z);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // org.bouncycastle.asn1.p, java.lang.Iterable
    public final synchronized Iterator iterator() {
        t();
        return super.iterator();
    }

    @Override // org.bouncycastle.asn1.n
    public final synchronized int j() {
        byte[] bArr = this.b;
        if (bArr != null) {
            return j1.a(bArr.length) + 1 + this.b.length;
        }
        return super.o().j();
    }

    @Override // org.bouncycastle.asn1.p, org.bouncycastle.asn1.n
    public final synchronized n n() {
        t();
        return super.n();
    }

    @Override // org.bouncycastle.asn1.p, org.bouncycastle.asn1.n
    public final synchronized n o() {
        t();
        return super.o();
    }

    @Override // org.bouncycastle.asn1.p
    public final synchronized c q(int i2) {
        t();
        return this.f89352a[i2];
    }

    @Override // org.bouncycastle.asn1.p
    public final synchronized Enumeration r() {
        byte[] bArr = this.b;
        if (bArr != null) {
            return new g1(bArr);
        }
        return new o(this, 0);
    }

    @Override // org.bouncycastle.asn1.p
    public final c[] s() {
        t();
        return this.f89352a;
    }

    @Override // org.bouncycastle.asn1.p
    public final synchronized int size() {
        t();
        return this.f89352a.length;
    }

    public final void t() {
        byte[] bArr = this.b;
        if (bArr != null) {
            c[] cVarArr = new c[10];
            g1 g1Var = new g1(bArr);
            int i2 = 0;
            while (g1Var.hasMoreElements()) {
                n nVar = (n) g1Var.nextElement();
                int i3 = i2 + 1;
                if (i3 > cVarArr.length) {
                    c[] cVarArr2 = new c[Math.max(cVarArr.length, (i3 >> 1) + i3)];
                    System.arraycopy(cVarArr, 0, cVarArr2, 0, i2);
                    cVarArr = cVarArr2;
                }
                cVarArr[i2] = nVar;
                i2 = i3;
            }
            if (i2 == 0) {
                cVarArr = d.f89284d;
            } else if (cVarArr.length != i2) {
                c[] cVarArr3 = new c[i2];
                System.arraycopy(cVarArr, 0, cVarArr3, 0, i2);
                cVarArr = cVarArr3;
            }
            this.f89352a = cVarArr;
            this.b = null;
        }
    }
}
