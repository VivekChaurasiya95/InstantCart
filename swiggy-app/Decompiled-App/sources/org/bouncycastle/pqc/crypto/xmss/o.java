package org.bouncycastle.pqc.crypto.xmss;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends org.bouncycastle.pqc.crypto.mceliece.a implements org.bouncycastle.util.c {
    public final m b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f89968f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f89969i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f89970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f89971k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile long f89972l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile BDSStateMap f89973m;

    public o(n nVar) {
        super(true, nVar.f89961a.b.f89981e);
        m mVar = nVar.f89961a;
        this.b = mVar;
        int i2 = mVar.b.f89982f;
        this.f89972l = nVar.b;
        byte[] bArr = nVar.f89963d;
        if (bArr == null) {
            this.f89968f = new byte[i2];
        } else {
            if (bArr.length != i2) {
                com.google.gson.internal.c.t("size of secretKeySeed needs to be equal size of digest");
                throw null;
            }
            this.f89968f = bArr;
        }
        byte[] bArr2 = nVar.f89964e;
        if (bArr2 == null) {
            this.f89969i = new byte[i2];
        } else {
            if (bArr2.length != i2) {
                com.google.gson.internal.c.t("size of secretKeyPRF needs to be equal size of digest");
                throw null;
            }
            this.f89969i = bArr2;
        }
        byte[] bArr3 = nVar.f89965f;
        if (bArr3 == null) {
            this.f89970j = new byte[i2];
        } else {
            if (bArr3.length != i2) {
                com.google.gson.internal.c.t("size of publicSeed needs to be equal size of digest");
                throw null;
            }
            this.f89970j = bArr3;
        }
        byte[] bArr4 = nVar.f89966g;
        if (bArr4 == null) {
            this.f89971k = new byte[i2];
        } else {
            if (bArr4.length != i2) {
                com.google.gson.internal.c.t("size of root needs to be equal size of digest");
                throw null;
            }
            this.f89971k = bArr4;
        }
        BDSStateMap bDSStateMap = nVar.f89967h;
        if (bDSStateMap != null) {
            this.f89973m = bDSStateMap;
        } else {
            if (!in.swiggy.android.widget.rxcards.viewmodels.rig.o.D(mVar.f89959c, nVar.b) || bArr3 == null || bArr == null) {
                bDSStateMap = new BDSStateMap(nVar.f89962c + 1);
                this.f89973m = bDSStateMap;
            } else {
                this.f89973m = new BDSStateMap(mVar, nVar.b, bArr3, bArr);
            }
        }
        long j2 = nVar.f89962c;
        if (j2 < 0 || j2 == this.f89973m.b) {
            return;
        }
        com.google.gson.internal.c.t("maxIndex set but not reflected in state");
        throw null;
    }

    public final byte[] a() {
        byte[] bArrK;
        synchronized (this) {
            try {
                m mVar = this.b;
                int i2 = mVar.b.f89982f;
                int i3 = (mVar.f89959c + 7) / 8;
                int i4 = i3 + i2;
                int i5 = i4 + i2;
                int i6 = i5 + i2;
                byte[] bArr = new byte[i2 + i6];
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.u(0, bArr, in.swiggy.android.widget.rxcards.viewmodels.rig.o.a0(i3, this.f89972l));
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.u(i3, bArr, this.f89968f);
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.u(i4, bArr, this.f89969i);
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.u(i5, bArr, this.f89970j);
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.u(i6, bArr, this.f89971k);
                try {
                    BDSStateMap bDSStateMap = this.f89973m;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(bDSStateMap);
                    objectOutputStream.flush();
                    bArrK = in.swiggy.android.widget.multisizemxn.item.n.k(bArr, byteArrayOutputStream.toByteArray());
                } catch (IOException e2) {
                    throw new IllegalStateException("error serializing bds state: " + e2.getMessage(), e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrK;
    }

    @Override // org.bouncycastle.util.c
    public final byte[] getEncoded() {
        byte[] bArrA;
        synchronized (this) {
            bArrA = a();
        }
        return bArrA;
    }
}
