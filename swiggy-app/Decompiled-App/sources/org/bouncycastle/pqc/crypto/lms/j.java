package org.bouncycastle.pqc.crypto.lms;

import defpackage.w;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements org.bouncycastle.util.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89872a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f89873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[][] f89874d;

    public j(int i2, e eVar, k kVar, byte[][] bArr) {
        this.f89872a = i2;
        this.b = eVar;
        this.f89873c = kVar;
        this.f89874d = bArr;
    }

    public static j a(Object obj) throws Throwable {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int i2 = dataInputStream.readInt();
            e eVarA = e.a(obj);
            int i3 = dataInputStream.readInt();
            k kVar = (k) ((HashMap) k.f89875d).get(Integer.valueOf(i3));
            int i4 = kVar.b;
            byte[][] bArr = new byte[i4][];
            for (int i5 = 0; i5 < i4; i5++) {
                byte[] bArr2 = new byte[32];
                bArr[i5] = bArr2;
                dataInputStream.readFully(bArr2);
            }
            return new j(i2, eVarA, kVar, bArr);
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
                j jVarA = a(dataInputStream3);
                dataInputStream3.close();
                return jVarA;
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
        if (obj != null && j.class == obj.getClass()) {
            j jVar = (j) obj;
            if (this.f89872a == jVar.f89872a) {
                e eVar = jVar.b;
                e eVar2 = this.b;
                if (eVar2 == null ? eVar == null : eVar2.equals(eVar)) {
                    if (this.f89873c != jVar.f89873c) {
                        return false;
                    }
                    return Arrays.deepEquals(this.f89874d, jVar.f89874d);
                }
            }
        }
        return false;
    }

    @Override // org.bouncycastle.util.c
    public final byte[] getEncoded() {
        in.swiggy.dls.dodigitalmenu.databinding.f fVar = new in.swiggy.dls.dodigitalmenu.databinding.f();
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) fVar.f83356a;
        fVar.h(this.f89872a);
        fVar.f(this.b.getEncoded());
        fVar.h(this.f89873c.f89876a);
        try {
            for (byte[] bArr : this.f89874d) {
                byteArrayOutputStream.write(bArr);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e2) {
            retrofit2.b.c(e2.getMessage(), e2);
            return null;
        }
    }

    public final int hashCode() {
        int i2 = this.f89872a * 31;
        e eVar = this.b;
        return Arrays.deepHashCode(this.f89874d) + ((this.f89873c.hashCode() + ((i2 + (eVar != null ? eVar.hashCode() : 0)) * 31)) * 31);
    }
}
