package org.apache.xml.security.algorithms.implementations;

import in.swiggy.android.dagger.j4;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import org.apache.commons.io.file.d;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.algorithms.JCEMapper;
import org.apache.xml.security.algorithms.SignatureAlgorithmSpi;
import org.apache.xml.security.signature.XMLSignatureException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class SignatureBaseRSA extends SignatureAlgorithmSpi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89028a;
    static Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static Class f89029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Signature f89030d;

    public static class SignatureRSAMD5 extends SignatureBaseRSA {
        @Override // org.apache.xml.security.algorithms.implementations.SignatureBaseRSA
        public String d() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-md5";
        }
    }

    public static class SignatureRSARIPEMD160 extends SignatureBaseRSA {
        @Override // org.apache.xml.security.algorithms.implementations.SignatureBaseRSA
        public String d() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-ripemd160";
        }
    }

    public static class SignatureRSASHA1 extends SignatureBaseRSA {
        @Override // org.apache.xml.security.algorithms.implementations.SignatureBaseRSA
        public String d() {
            return "http://www.w3.org/2000/09/xmldsig#rsa-sha1";
        }
    }

    public static class SignatureRSASHA256 extends SignatureBaseRSA {
        @Override // org.apache.xml.security.algorithms.implementations.SignatureBaseRSA
        public String d() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-sha256";
        }
    }

    public static class SignatureRSASHA384 extends SignatureBaseRSA {
        @Override // org.apache.xml.security.algorithms.implementations.SignatureBaseRSA
        public String d() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-sha384";
        }
    }

    public static class SignatureRSASHA512 extends SignatureBaseRSA {
        @Override // org.apache.xml.security.algorithms.implementations.SignatureBaseRSA
        public String d() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-sha512";
        }
    }

    static {
        Class clsA = b;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.algorithms.implementations.SignatureBaseRSA");
            b = clsA;
        }
        f89028a = LogFactory.getLog(clsA.getName());
    }

    public SignatureBaseRSA() throws XMLSignatureException {
        this.f89030d = null;
        String strA = JCEMapper.a(d());
        if (f89028a.isDebugEnabled()) {
            Log log = f89028a;
            StringBuffer stringBuffer = new StringBuffer("Created SignatureRSA using ");
            stringBuffer.append(strA);
            log.debug(stringBuffer.toString());
        }
        String strA2 = JCEMapper.a();
        try {
            this.f89030d = strA2 == null ? Signature.getInstance(strA) : Signature.getInstance(strA, strA2);
        } catch (NoSuchAlgorithmException e2) {
            throw new XMLSignatureException("algorithms.NoSuchAlgorithm", new Object[]{strA, e2.getLocalizedMessage()});
        } catch (NoSuchProviderException e3) {
            throw new XMLSignatureException("algorithms.NoSuchAlgorithm", new Object[]{strA, e3.getLocalizedMessage()});
        }
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public void a(Key key) throws Throwable {
        if (!(key instanceof PublicKey)) {
            String name = key.getClass().getName();
            Class clsA = f89029c;
            if (clsA == null) {
                clsA = a("java.security.PublicKey");
                f89029c = clsA;
            }
            throw new XMLSignatureException("algorithms.WrongKeyForThisOperation", new Object[]{name, clsA.getName()});
        }
        try {
            this.f89030d.initVerify((PublicKey) key);
        } catch (InvalidKeyException e2) {
            Signature signature = this.f89030d;
            try {
                this.f89030d = Signature.getInstance(signature.getAlgorithm());
            } catch (Exception e3) {
                if (f89028a.isDebugEnabled()) {
                    Log log = f89028a;
                    StringBuffer stringBuffer = new StringBuffer("Exception when reinstantiating Signature:");
                    stringBuffer.append(e3);
                    log.debug(stringBuffer.toString());
                }
                this.f89030d = signature;
            }
            d.h(e2);
        }
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public boolean b(byte[] bArr) throws XMLSignatureException {
        try {
            return this.f89030d.verify(bArr);
        } catch (SignatureException e2) {
            d.h(e2);
            return false;
        }
    }

    public abstract String d();

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public String a() {
        return this.f89030d.getAlgorithm();
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public String b() {
        return this.f89030d.getProvider().getName();
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public void a(byte b2) throws XMLSignatureException {
        try {
            this.f89030d.update(b2);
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
            this.f89030d.update(bArr);
        } catch (SignatureException e2) {
            d.h(e2);
        }
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public void a(byte[] bArr, int i2, int i3) throws XMLSignatureException {
        try {
            this.f89030d.update(bArr, i2, i3);
        } catch (SignatureException e2) {
            d.h(e2);
        }
    }
}
