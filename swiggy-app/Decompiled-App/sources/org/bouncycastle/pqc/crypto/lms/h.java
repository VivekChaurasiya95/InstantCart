package org.bouncycastle.pqc.crypto.lms;

import defpackage.w;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.bouncycastle.crypto.ExtendedDigest;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends f {
    public static final g s;
    public static final g[] t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f89862a;
    public final k b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f89863f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f89864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f89865j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final WeakHashMap f89866k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f89867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ExtendedDigest f89868m;
    public final int o;
    public i r;

    static {
        g gVar = new g(1);
        s = gVar;
        g[] gVarArr = new g[129];
        t = gVarArr;
        gVarArr[1] = gVar;
        int i2 = 2;
        while (true) {
            g[] gVarArr2 = t;
            if (i2 >= gVarArr2.length) {
                return;
            }
            gVarArr2[i2] = new g(i2);
            i2++;
        }
    }

    public h(k kVar, d dVar, int i2, byte[] bArr, int i3, byte[] bArr2) {
        super(true);
        this.b = kVar;
        this.f89863f = dVar;
        this.o = i2;
        this.f89862a = n.g(bArr);
        this.f89864i = i3;
        this.f89865j = n.g(bArr2);
        this.f89867l = 1 << (kVar.b + 1);
        this.f89866k = new WeakHashMap();
        this.f89868m = a.a(kVar.f89877c);
    }

    public static h c(Object obj) {
        Throwable th;
        if (obj instanceof h) {
            return (h) obj;
        }
        DataInputStream dataInputStream = null;
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream2 = (DataInputStream) obj;
            if (dataInputStream2.readInt() != 0) {
                defpackage.e.f("expected version 0 lms private key");
                return null;
            }
            int i2 = dataInputStream2.readInt();
            k kVar = (k) ((HashMap) k.f89875d).get(Integer.valueOf(i2));
            int i3 = dataInputStream2.readInt();
            d dVar = (d) ((HashMap) d.f89855e).get(Integer.valueOf(i3));
            byte[] bArr = new byte[16];
            dataInputStream2.readFully(bArr);
            int i4 = dataInputStream2.readInt();
            int i5 = dataInputStream2.readInt();
            int i6 = dataInputStream2.readInt();
            if (i6 < 0) {
                defpackage.e.f("secret length less than zero");
                return null;
            }
            if (i6 > dataInputStream2.available()) {
                com.google.gson.internal.c.r(dataInputStream2.available(), "secret length exceeded ");
                return null;
            }
            byte[] bArr2 = new byte[i6];
            dataInputStream2.readFully(bArr2);
            return new h(kVar, dVar, i4, bArr, i5, bArr2);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return c(in.swiggy.android.widget.rxcards.viewmodels.rdg.h.D((InputStream) obj));
            }
            com.google.gson.internal.c.t(w.j(obj, "cannot parse "));
            return null;
        }
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                h hVarC = c(dataInputStream3);
                dataInputStream3.close();
                return hVarC;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream = dataInputStream3;
                if (dataInputStream == null) {
                    throw th;
                }
                dataInputStream.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final byte[] a(int i2) {
        byte[] bArrA;
        byte[] bArrA2;
        int i3 = 1 << this.b.b;
        byte[] bArr = this.f89862a;
        ExtendedDigest extendedDigest = this.f89868m;
        if (i2 < i3) {
            int i4 = i2 * 2;
            g[] gVarArr = t;
            int i5 = this.f89867l;
            if (i4 < i5) {
                bArrA = b(i4 < 129 ? gVarArr[i4] : new g(i4));
            } else {
                bArrA = a(i4);
            }
            int i6 = i4 + 1;
            if (i6 < i5) {
                bArrA2 = b(i6 < 129 ? gVarArr[i6] : new g(i6));
            } else {
                bArrA2 = a(i6);
            }
            byte[] bArrG = n.g(bArr);
            extendedDigest.update(bArrG, 0, bArrG.length);
            in.swiggy.android.widget.grid.rxcards.view.di.b.t0(extendedDigest, i2);
            extendedDigest.update((byte) -125);
            extendedDigest.update((byte) -125);
            extendedDigest.update(bArrA, 0, bArrA.length);
            extendedDigest.update(bArrA2, 0, bArrA2.length);
            byte[] bArr2 = new byte[extendedDigest.getDigestSize()];
            extendedDigest.doFinal(bArr2, 0);
            return bArr2;
        }
        byte[] bArrG2 = n.g(bArr);
        extendedDigest.update(bArrG2, 0, bArrG2.length);
        in.swiggy.android.widget.grid.rxcards.view.di.b.t0(extendedDigest, i2);
        extendedDigest.update((byte) -126);
        extendedDigest.update((byte) -126);
        byte[] bArrG3 = n.g(bArr);
        int i7 = i2 - i3;
        byte[] bArrG4 = n.g(this.f89865j);
        d dVar = this.f89863f;
        org.bouncycastle.asn1.k kVar = dVar.f89858d;
        ExtendedDigest extendedDigestA = a.a(kVar);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(bArrG3);
            byte b = (byte) (i7 >>> 24);
            byteArrayOutputStream.write(b);
            byte b2 = (byte) (i7 >>> 16);
            byteArrayOutputStream.write(b2);
            byte b3 = (byte) (i7 >>> 8);
            byteArrayOutputStream.write(b3);
            byte b4 = (byte) i7;
            byteArrayOutputStream.write(b4);
            byteArrayOutputStream.write(-128);
            byteArrayOutputStream.write(-128);
            while (byteArrayOutputStream.size() < 22) {
                byteArrayOutputStream.write(0);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            extendedDigestA.update(byteArray, 0, byteArray.length);
            ExtendedDigest extendedDigestA2 = a.a(kVar);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream2.write(bArrG3);
                byteArrayOutputStream2.write(b);
                byteArrayOutputStream2.write(b2);
                byteArrayOutputStream2.write(b3);
                byteArrayOutputStream2.write(b4);
                int digestSize = extendedDigestA2.getDigestSize() + 23;
                while (byteArrayOutputStream2.size() < digestSize) {
                    byteArrayOutputStream2.write(0);
                }
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                ExtendedDigest extendedDigestA3 = a.a(kVar);
                int i8 = dVar.f89857c;
                int i9 = (1 << dVar.b) - 1;
                int i10 = 0;
                int i11 = 0;
                while (i11 < i8) {
                    boolean z = i11 < i8 + (-1);
                    int i12 = i8;
                    if (byteArray2.length < extendedDigestA3.getDigestSize()) {
                        com.google.gson.internal.c.t("target length is less than digest size.");
                        return null;
                    }
                    extendedDigestA3.update(bArrG3, 0, bArrG3.length);
                    extendedDigestA3.update(b);
                    extendedDigestA3.update(b2);
                    extendedDigestA3.update(b3);
                    extendedDigestA3.update(b4);
                    extendedDigestA3.update((byte) (i10 >>> 8));
                    extendedDigestA3.update((byte) i10);
                    extendedDigestA3.update((byte) -1);
                    extendedDigestA3.update(bArrG4, 0, bArrG4.length);
                    extendedDigestA3.doFinal(byteArray2, 23);
                    if (z) {
                        i10++;
                    }
                    short s2 = (short) i11;
                    byteArray2[20] = (byte) (s2 >>> 8);
                    byteArray2[21] = (byte) s2;
                    int i13 = 0;
                    while (i13 < i9) {
                        byteArray2[22] = (byte) i13;
                        extendedDigestA2.update(byteArray2, 0, byteArray2.length);
                        extendedDigestA2.doFinal(byteArray2, 23);
                        i13++;
                        i9 = i9;
                    }
                    extendedDigestA.update(byteArray2, 23, 32);
                    i11++;
                    i9 = i9;
                    i8 = i12;
                }
                int digestSize2 = extendedDigestA.getDigestSize();
                byte[] bArr3 = new byte[digestSize2];
                extendedDigestA.doFinal(bArr3, 0);
                extendedDigest.update(bArr3, 0, digestSize2);
                byte[] bArr4 = new byte[extendedDigest.getDigestSize()];
                extendedDigest.doFinal(bArr4, 0);
                return bArr4;
            } catch (Exception e2) {
                retrofit2.b.c(e2.getMessage(), e2);
                return null;
            }
        } catch (Exception e3) {
            retrofit2.b.c(e3.getMessage(), e3);
            return null;
        }
    }

    public final byte[] b(g gVar) {
        synchronized (this.f89866k) {
            try {
                byte[] bArr = (byte[]) this.f89866k.get(gVar);
                if (bArr != null) {
                    return bArr;
                }
                byte[] bArrA = a(gVar.f89861a);
                this.f89866k.put(gVar, bArrA);
                return bArrA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final i d() {
        i iVar;
        synchronized (this) {
            try {
                if (this.r == null) {
                    this.r = new i(this.b, this.f89863f, b(s), this.f89862a);
                }
                iVar = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    public final boolean equals(Object obj) {
        i iVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (this.o != hVar.o || this.f89864i != hVar.f89864i || !Arrays.equals(this.f89862a, hVar.f89862a)) {
            return false;
        }
        k kVar = hVar.b;
        k kVar2 = this.b;
        if (kVar2 == null ? kVar != null : !kVar2.equals(kVar)) {
            return false;
        }
        d dVar = hVar.f89863f;
        d dVar2 = this.f89863f;
        if (dVar2 == null ? dVar != null : !dVar2.equals(dVar)) {
            return false;
        }
        if (!Arrays.equals(this.f89865j, hVar.f89865j)) {
            return false;
        }
        i iVar2 = this.r;
        if (iVar2 == null || (iVar = hVar.r) == null) {
            return true;
        }
        return iVar2.equals(iVar);
    }

    @Override // org.bouncycastle.util.c
    public final byte[] getEncoded() {
        in.swiggy.dls.dodigitalmenu.databinding.f fVar = new in.swiggy.dls.dodigitalmenu.databinding.f();
        fVar.h(0);
        fVar.h(this.b.f89876a);
        fVar.h(this.f89863f.f89856a);
        fVar.f(this.f89862a);
        fVar.h(this.o);
        fVar.h(this.f89864i);
        byte[] bArr = this.f89865j;
        fVar.h(bArr.length);
        fVar.f(bArr);
        return ((ByteArrayOutputStream) fVar.f83356a).toByteArray();
    }

    public final int hashCode() {
        int iX = (n.x(this.f89862a) + (this.o * 31)) * 31;
        k kVar = this.b;
        int iHashCode = (iX + (kVar != null ? kVar.hashCode() : 0)) * 31;
        d dVar = this.f89863f;
        int iX2 = (n.x(this.f89865j) + ((((iHashCode + (dVar != null ? dVar.hashCode() : 0)) * 31) + this.f89864i) * 31)) * 31;
        i iVar = this.r;
        return iX2 + (iVar != null ? iVar.hashCode() : 0);
    }
}
