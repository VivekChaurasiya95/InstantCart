package org.apache.xml.security.algorithms.implementations;

import in.swiggy.android.dagger.j4;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import kotlinx.io.a;
import org.apache.commons.io.file.d;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.algorithms.JCEMapper;
import org.apache.xml.security.algorithms.SignatureAlgorithmSpi;
import org.apache.xml.security.signature.XMLSignatureException;
import org.apache.xml.security.utils.Base64;

/* JADX INFO: loaded from: classes8.dex */
public class SignatureDSA extends SignatureAlgorithmSpi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89031a;
    static Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static Class f89032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Signature f89033d;

    static {
        Class clsA = b;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.algorithms.implementations.SignatureDSA");
            b = clsA;
        }
        f89031a = LogFactory.getLog(clsA.getName());
    }

    public SignatureDSA() throws XMLSignatureException {
        this.f89033d = null;
        String strA = JCEMapper.a("http://www.w3.org/2000/09/xmldsig#dsa-sha1");
        if (f89031a.isDebugEnabled()) {
            Log log = f89031a;
            StringBuffer stringBuffer = new StringBuffer("Created SignatureDSA using ");
            stringBuffer.append(strA);
            log.debug(stringBuffer.toString());
        }
        String strA2 = JCEMapper.a();
        try {
            this.f89033d = strA2 == null ? Signature.getInstance(strA) : Signature.getInstance(strA, strA2);
        } catch (NoSuchAlgorithmException e2) {
            throw new XMLSignatureException("algorithms.NoSuchAlgorithm", new Object[]{strA, e2.getLocalizedMessage()});
        } catch (NoSuchProviderException e3) {
            throw new XMLSignatureException("algorithms.NoSuchAlgorithm", new Object[]{strA, e3.getLocalizedMessage()});
        }
    }

    private static byte[] c(byte[] bArr) throws IOException {
        if (bArr.length != 40) {
            a.B("Invalid XMLDSIG format of DSA signature");
            return null;
        }
        int i2 = 20;
        int i3 = 20;
        while (i3 > 0 && bArr[20 - i3] == 0) {
            i3--;
        }
        int i4 = 20 - i3;
        int i5 = bArr[i4] < 0 ? i3 + 1 : i3;
        while (i2 > 0 && bArr[40 - i2] == 0) {
            i2--;
        }
        int i6 = 40 - i2;
        int i7 = bArr[i6] < 0 ? i2 + 1 : i2;
        int i8 = i5 + 6 + i7;
        byte[] bArr2 = new byte[i8];
        bArr2[0] = 48;
        int i9 = i5 + 4;
        bArr2[1] = (byte) (i9 + i7);
        bArr2[2] = 2;
        bArr2[3] = (byte) i5;
        System.arraycopy(bArr, i4, bArr2, i9 - i3, i3);
        bArr2[i9] = 2;
        bArr2[i5 + 5] = (byte) i7;
        System.arraycopy(bArr, i6, bArr2, i8 - i2, i2);
        return bArr2;
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public void a(Key key) throws Throwable {
        if (!(key instanceof PublicKey)) {
            String name = key.getClass().getName();
            Class clsA = f89032c;
            if (clsA == null) {
                clsA = a("java.security.PublicKey");
                f89032c = clsA;
            }
            throw new XMLSignatureException("algorithms.WrongKeyForThisOperation", new Object[]{name, clsA.getName()});
        }
        try {
            this.f89033d.initVerify((PublicKey) key);
        } catch (InvalidKeyException e2) {
            Signature signature = this.f89033d;
            try {
                this.f89033d = Signature.getInstance(signature.getAlgorithm());
            } catch (Exception e3) {
                if (f89031a.isDebugEnabled()) {
                    Log log = f89031a;
                    StringBuffer stringBuffer = new StringBuffer("Exception when reinstantiating Signature:");
                    stringBuffer.append(e3);
                    log.debug(stringBuffer.toString());
                }
                this.f89033d = signature;
            }
            d.h(e2);
        }
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public boolean b(byte[] bArr) throws XMLSignatureException {
        try {
            if (f89031a.isDebugEnabled()) {
                Log log = f89031a;
                StringBuffer stringBuffer = new StringBuffer("Called DSA.verify() on ");
                stringBuffer.append(Base64.b(bArr));
                log.debug(stringBuffer.toString());
            }
            return this.f89033d.verify(c(bArr));
        } catch (IOException | SignatureException e2) {
            d.h(e2);
            return false;
        }
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public String a() {
        return this.f89033d.getAlgorithm();
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public String b() {
        return this.f89033d.getProvider().getName();
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public void a(byte b2) throws XMLSignatureException {
        try {
            this.f89033d.update(b2);
        } catch (SignatureException e2) {
            d.h(e2);
        }
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public void a(byte[] bArr) throws XMLSignatureException {
        try {
            this.f89033d.update(bArr);
        } catch (SignatureException e2) {
            d.h(e2);
        }
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public void a(byte[] bArr, int i2, int i3) throws XMLSignatureException {
        try {
            this.f89033d.update(bArr, i2, i3);
        } catch (SignatureException e2) {
            d.h(e2);
        }
    }
}
