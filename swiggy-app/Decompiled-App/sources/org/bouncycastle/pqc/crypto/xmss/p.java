package org.bouncycastle.pqc.crypto.xmss;

import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends org.bouncycastle.pqc.crypto.mceliece.a implements org.bouncycastle.util.c {
    public final m b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f89974f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f89975i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f89976j;

    /* JADX WARN: Illegal instructions before constructor call */
    public p(in.swiggy.klytics.transformer.c cVar) {
        m mVar = (m) cVar.f84681a;
        super(false, mVar.b.f89981e);
        this.b = mVar;
        if (mVar == null) {
            com.google.gson.internal.c.s("params == null");
            throw null;
        }
        int i2 = mVar.b.f89982f;
        byte[] bArr = (byte[]) cVar.f84683d;
        if (bArr != null) {
            if (bArr.length == i2 + i2) {
                this.f89974f = 0;
                this.f89975i = in.swiggy.android.widget.rxcards.viewmodels.rig.o.y(0, bArr, i2);
                this.f89976j = in.swiggy.android.widget.rxcards.viewmodels.rig.o.y(i2, bArr, i2);
                return;
            }
            int i3 = i2 + 4;
            if (bArr.length != i3 + i2) {
                com.google.gson.internal.c.t("public key has wrong size");
                throw null;
            }
            this.f89974f = u.n(bArr, 0);
            this.f89975i = in.swiggy.android.widget.rxcards.viewmodels.rig.o.y(4, bArr, i2);
            this.f89976j = in.swiggy.android.widget.rxcards.viewmodels.rig.o.y(i3, bArr, i2);
            return;
        }
        a aVar = mVar.f89958a;
        if (aVar != null) {
            this.f89974f = aVar.f89932a;
        } else {
            this.f89974f = 0;
        }
        byte[] bArr2 = (byte[]) cVar.b;
        if (bArr2 == null) {
            this.f89975i = new byte[i2];
        } else {
            if (bArr2.length != i2) {
                com.google.gson.internal.c.t("length of root must be equal to length of digest");
                throw null;
            }
            this.f89975i = bArr2;
        }
        byte[] bArr3 = (byte[]) cVar.f84682c;
        if (bArr3 == null) {
            this.f89976j = new byte[i2];
        } else if (bArr3.length == i2) {
            this.f89976j = bArr3;
        } else {
            com.google.gson.internal.c.t("length of publicSeed must be equal to length of digest");
            throw null;
        }
    }

    public final byte[] a() {
        byte[] bArr;
        int i2 = this.b.b.f89982f;
        int i3 = 0;
        int i4 = this.f89974f;
        if (i4 != 0) {
            bArr = new byte[i2 + 4 + i2];
            u.B(i4, bArr, 0);
            i3 = 4;
        } else {
            bArr = new byte[i2 + i2];
        }
        in.swiggy.android.widget.rxcards.viewmodels.rig.o.u(i3, bArr, this.f89975i);
        in.swiggy.android.widget.rxcards.viewmodels.rig.o.u(i3 + i2, bArr, this.f89976j);
        return bArr;
    }

    @Override // org.bouncycastle.util.c
    public final byte[] getEncoded() {
        return a();
    }
}
