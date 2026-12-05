package org.bouncycastle.pqc.crypto.xmss;

import androidx.compose.animation.n1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends l implements org.bouncycastle.util.c {
    public final q b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f89984f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f89985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f89986j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f89987k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile BDS f89988l;

    public r(n1 n1Var) {
        super(true, ((q) n1Var.f2815c).f89981e);
        q qVar = (q) n1Var.f2815c;
        this.b = qVar;
        int i2 = qVar.f89982f;
        byte[] bArr = (byte[]) n1Var.f2816d;
        if (bArr == null) {
            this.f89984f = new byte[i2];
        } else {
            if (bArr.length != i2) {
                com.google.gson.internal.c.t("size of secretKeySeed needs to be equal size of digest");
                throw null;
            }
            this.f89984f = bArr;
        }
        byte[] bArr2 = (byte[]) n1Var.f2817e;
        if (bArr2 == null) {
            this.f89985i = new byte[i2];
        } else {
            if (bArr2.length != i2) {
                com.google.gson.internal.c.t("size of secretKeyPRF needs to be equal size of digest");
                throw null;
            }
            this.f89985i = bArr2;
        }
        byte[] bArr3 = (byte[]) n1Var.f2818f;
        if (bArr3 == null) {
            this.f89986j = new byte[i2];
        } else {
            if (bArr3.length != i2) {
                com.google.gson.internal.c.t("size of publicSeed needs to be equal size of digest");
                throw null;
            }
            this.f89986j = bArr3;
        }
        byte[] bArr4 = (byte[]) n1Var.f2819g;
        if (bArr4 == null) {
            this.f89987k = new byte[i2];
        } else {
            if (bArr4.length != i2) {
                com.google.gson.internal.c.t("size of root needs to be equal size of digest");
                throw null;
            }
            this.f89987k = bArr4;
        }
        BDS bds = (BDS) n1Var.f2820h;
        if (bds != null) {
            this.f89988l = bds;
        } else {
            int i3 = n1Var.f2814a;
            int i4 = 1 << qVar.b;
            if (i3 >= i4 - 2 || bArr3 == null || bArr == null) {
                BDS bds2 = new BDS(new in.swiggy.klytics.transformer.c(qVar.f89983g), qVar.b, qVar.f89979c, i3);
                bds2.f89923k = i4 - 1;
                bds2.f89921i = i3;
                bds2.f89922j = true;
                this.f89988l = bds2;
            } else {
                h hVar = new h(new f(1));
                in.swiggy.klytics.transformer.c cVar = new in.swiggy.klytics.transformer.c(qVar.f89983g);
                int i5 = qVar.b;
                BDS bds3 = new BDS(cVar, i5, qVar.f89979c, (1 << i5) - 1);
                bds3.a(bArr3, bArr, hVar);
                while (bds3.f89921i < i3) {
                    bds3.b(bArr3, bArr, hVar);
                    bds3.f89922j = false;
                }
                this.f89988l = bds3;
            }
        }
        int i6 = n1Var.b;
        if (i6 < 0 || i6 == this.f89988l.f89923k) {
            return;
        }
        com.google.gson.internal.c.t("maxIndex set but not reflected in state");
        throw null;
    }

    public final byte[] a() {
        byte[] bArrK;
        synchronized (this) {
            try {
                int i2 = this.b.f89982f;
                int i3 = i2 + 4;
                int i4 = i3 + i2;
                int i5 = i4 + i2;
                byte[] bArr = new byte[i2 + i5];
                u.B(this.f89988l.f89921i, bArr, 0);
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.u(4, bArr, this.f89984f);
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.u(i3, bArr, this.f89985i);
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.u(i4, bArr, this.f89986j);
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.u(i5, bArr, this.f89987k);
                try {
                    BDS bds = this.f89988l;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(bds);
                    objectOutputStream.flush();
                    bArrK = in.swiggy.android.widget.multisizemxn.item.n.k(bArr, byteArrayOutputStream.toByteArray());
                } catch (IOException e2) {
                    throw new RuntimeException("error serializing bds state: " + e2.getMessage());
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
