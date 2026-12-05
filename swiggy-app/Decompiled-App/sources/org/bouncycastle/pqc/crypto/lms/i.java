package org.bouncycastle.pqc.crypto.lms;

import defpackage.w;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f89869a;
    public final d b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f89870f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f89871i;

    public i(k kVar, d dVar, byte[] bArr, byte[] bArr2) {
        super(false);
        this.f89869a = kVar;
        this.b = dVar;
        this.f89870f = n.g(bArr2);
        this.f89871i = n.g(bArr);
    }

    public static i a(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int i2 = dataInputStream.readInt();
            k kVar = (k) ((HashMap) k.f89875d).get(Integer.valueOf(i2));
            int i3 = dataInputStream.readInt();
            d dVar = (d) ((HashMap) d.f89855e).get(Integer.valueOf(i3));
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            kVar.getClass();
            byte[] bArr2 = new byte[32];
            dataInputStream.readFully(bArr2);
            return new i(kVar, dVar, bArr2, bArr);
        }
        DataInputStream dataInputStream2 = null;
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return a(in.swiggy.android.widget.rxcards.viewmodels.rdg.h.D((InputStream) obj));
            }
            com.google.gson.internal.c.t(w.j(obj, "cannot parse "));
            return null;
        }
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                i iVarA = a(dataInputStream3);
                dataInputStream3.close();
                return iVarA;
            } catch (Throwable th) {
                th = th;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 != null) {
                    dataInputStream2.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f89869a.equals(iVar.f89869a) && this.b.equals(iVar.b) && Arrays.equals(this.f89870f, iVar.f89870f)) {
            return Arrays.equals(this.f89871i, iVar.f89871i);
        }
        return false;
    }

    @Override // org.bouncycastle.util.c
    public final byte[] getEncoded() {
        in.swiggy.dls.dodigitalmenu.databinding.f fVar = new in.swiggy.dls.dodigitalmenu.databinding.f();
        fVar.h(this.f89869a.f89876a);
        fVar.h(this.b.f89856a);
        fVar.f(this.f89870f);
        fVar.f(this.f89871i);
        return ((ByteArrayOutputStream) fVar.f83356a).toByteArray();
    }

    public final int hashCode() {
        return n.x(this.f89871i) + ((n.x(this.f89870f) + ((this.b.hashCode() + (this.f89869a.hashCode() * 31)) * 31)) * 31);
    }
}
