package org.bouncycastle.pqc.crypto.lms;

import defpackage.w;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements org.bouncycastle.util.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f89859a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f89860c;

    public e(d dVar, byte[] bArr, byte[] bArr2) {
        this.f89859a = dVar;
        this.b = bArr;
        this.f89860c = bArr2;
    }

    public static e a(Object obj) throws Throwable {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int i2 = dataInputStream.readInt();
            d dVar = (d) ((HashMap) d.f89855e).get(Integer.valueOf(i2));
            dVar.getClass();
            byte[] bArr = new byte[32];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[dVar.f89857c * 32];
            dataInputStream.readFully(bArr2);
            return new e(dVar, bArr, bArr2);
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
                e eVarA = a(dataInputStream3);
                dataInputStream3.close();
                return eVarA;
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
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (this.f89859a == eVar.f89859a && Arrays.equals(this.b, eVar.b)) {
                return Arrays.equals(this.f89860c, eVar.f89860c);
            }
        }
        return false;
    }

    @Override // org.bouncycastle.util.c
    public final byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = this.f89859a.f89856a;
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write((byte) i2);
        try {
            byteArrayOutputStream.write(this.b);
            byteArrayOutputStream.write(this.f89860c);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e2) {
            retrofit2.b.c(e2.getMessage(), e2);
            return null;
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f89860c) + ((Arrays.hashCode(this.b) + (this.f89859a.hashCode() * 31)) * 31);
    }
}
