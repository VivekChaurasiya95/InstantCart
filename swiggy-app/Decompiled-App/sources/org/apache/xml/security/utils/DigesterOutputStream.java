package org.apache.xml.security.utils;

import in.swiggy.android.dagger.j4;
import java.io.ByteArrayOutputStream;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.algorithms.MessageDigestAlgorithm;

/* JADX INFO: loaded from: classes8.dex */
public class DigesterOutputStream extends ByteArrayOutputStream {
    static Log b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static Class f89202c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final MessageDigestAlgorithm f89203a;

    static {
        Class clsA = f89202c;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.utils.DigesterOutputStream");
            f89202c = clsA;
        }
        b = LogFactory.getLog(clsA.getName());
    }

    public DigesterOutputStream(MessageDigestAlgorithm messageDigestAlgorithm) {
        this.f89203a = messageDigestAlgorithm;
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) {
        if (b.isDebugEnabled()) {
            b.debug("Pre-digested input:");
            StringBuffer stringBuffer = new StringBuffer(i3);
            for (int i4 = i2; i4 < i2 + i3; i4++) {
                stringBuffer.append((char) bArr[i4]);
            }
            b.debug(stringBuffer.toString());
        }
        this.f89203a.a(bArr, i2, i3);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public void write(int i2) {
        this.f89203a.a((byte) i2);
    }

    public byte[] a() {
        return this.f89203a.b();
    }
}
