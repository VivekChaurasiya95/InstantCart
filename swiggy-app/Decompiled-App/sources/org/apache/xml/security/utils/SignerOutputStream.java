package org.apache.xml.security.utils;

import in.swiggy.android.dagger.j4;
import java.io.ByteArrayOutputStream;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.algorithms.SignatureAlgorithm;
import org.apache.xml.security.signature.XMLSignatureException;

/* JADX INFO: loaded from: classes8.dex */
public class SignerOutputStream extends ByteArrayOutputStream {
    static Log b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static Class f89223c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SignatureAlgorithm f89224a;

    static {
        Class clsA = f89223c;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.utils.SignerOutputStream");
            f89223c = clsA;
        }
        b = LogFactory.getLog(clsA.getName());
    }

    public SignerOutputStream(SignatureAlgorithm signatureAlgorithm) {
        this.f89224a = signatureAlgorithm;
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
            b.debug("Canonicalized SignedInfo:");
            StringBuffer stringBuffer = new StringBuffer(i3);
            for (int i4 = i2; i4 < i2 + i3; i4++) {
                stringBuffer.append((char) bArr[i4]);
            }
            b.debug(stringBuffer.toString());
        }
        try {
            this.f89224a.a(bArr, i2, i3);
        } catch (XMLSignatureException e2) {
            StringBuffer stringBuffer2 = new StringBuffer("");
            stringBuffer2.append(e2);
            throw new RuntimeException(stringBuffer2.toString());
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        try {
            this.f89224a.a(bArr);
        } catch (XMLSignatureException e2) {
            StringBuffer stringBuffer = new StringBuffer("");
            stringBuffer.append(e2);
            throw new RuntimeException(stringBuffer.toString());
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public void write(int i2) {
        try {
            this.f89224a.a((byte) i2);
        } catch (XMLSignatureException e2) {
            StringBuffer stringBuffer = new StringBuffer("");
            stringBuffer.append(e2);
            throw new RuntimeException(stringBuffer.toString());
        }
    }
}
