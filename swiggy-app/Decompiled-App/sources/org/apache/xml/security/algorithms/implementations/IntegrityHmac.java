package org.apache.xml.security.algorithms.implementations;

import com.google.gson.internal.c;
import in.swiggy.android.dagger.j4;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import org.apache.commons.io.file.d;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.algorithms.JCEMapper;
import org.apache.xml.security.algorithms.MessageDigestAlgorithm;
import org.apache.xml.security.algorithms.SignatureAlgorithmSpi;
import org.apache.xml.security.signature.XMLSignatureException;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Element;
import org.w3c.dom.Text;

/* JADX INFO: loaded from: classes8.dex */
public abstract class IntegrityHmac extends SignatureAlgorithmSpi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89023a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static Class f89024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Class f89025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Mac f89026e;
    int b = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f89027f = false;

    public static class IntegrityHmacMD5 extends IntegrityHmac {
        @Override // org.apache.xml.security.algorithms.implementations.IntegrityHmac
        public String d() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-md5";
        }

        @Override // org.apache.xml.security.algorithms.implementations.IntegrityHmac
        public int e() {
            return 128;
        }
    }

    public static class IntegrityHmacRIPEMD160 extends IntegrityHmac {
        @Override // org.apache.xml.security.algorithms.implementations.IntegrityHmac
        public String d() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-ripemd160";
        }

        @Override // org.apache.xml.security.algorithms.implementations.IntegrityHmac
        public int e() {
            return 160;
        }
    }

    public static class IntegrityHmacSHA1 extends IntegrityHmac {
        @Override // org.apache.xml.security.algorithms.implementations.IntegrityHmac
        public String d() {
            return "http://www.w3.org/2000/09/xmldsig#hmac-sha1";
        }

        @Override // org.apache.xml.security.algorithms.implementations.IntegrityHmac
        public int e() {
            return 160;
        }
    }

    public static class IntegrityHmacSHA256 extends IntegrityHmac {
        @Override // org.apache.xml.security.algorithms.implementations.IntegrityHmac
        public String d() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-sha256";
        }

        @Override // org.apache.xml.security.algorithms.implementations.IntegrityHmac
        public int e() {
            return 256;
        }
    }

    public static class IntegrityHmacSHA384 extends IntegrityHmac {
        @Override // org.apache.xml.security.algorithms.implementations.IntegrityHmac
        public String d() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-sha384";
        }

        @Override // org.apache.xml.security.algorithms.implementations.IntegrityHmac
        public int e() {
            return 384;
        }
    }

    public static class IntegrityHmacSHA512 extends IntegrityHmac {
        @Override // org.apache.xml.security.algorithms.implementations.IntegrityHmac
        public String d() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-sha512";
        }

        @Override // org.apache.xml.security.algorithms.implementations.IntegrityHmac
        public int e() {
            return 512;
        }
    }

    static {
        Class clsA = f89024c;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.algorithms.implementations.IntegrityHmac$IntegrityHmacSHA1");
            f89024c = clsA;
        }
        f89023a = LogFactory.getLog(clsA.getName());
    }

    public IntegrityHmac() throws XMLSignatureException {
        this.f89026e = null;
        String strA = JCEMapper.a(d());
        if (f89023a.isDebugEnabled()) {
            Log log = f89023a;
            StringBuffer stringBuffer = new StringBuffer("Created IntegrityHmacSHA1 using ");
            stringBuffer.append(strA);
            log.debug(stringBuffer.toString());
        }
        try {
            this.f89026e = Mac.getInstance(strA);
        } catch (NoSuchAlgorithmException e2) {
            throw new XMLSignatureException("algorithms.NoSuchAlgorithm", new Object[]{strA, e2.getLocalizedMessage()});
        }
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public void a(Key key) throws Throwable {
        if (!(key instanceof SecretKey)) {
            String name = key.getClass().getName();
            Class clsA = f89025d;
            if (clsA == null) {
                clsA = a("javax.crypto.SecretKey");
                f89025d = clsA;
            }
            throw new XMLSignatureException("algorithms.WrongKeyForThisOperation", new Object[]{name, clsA.getName()});
        }
        try {
            this.f89026e.init(key);
        } catch (InvalidKeyException e2) {
            Mac mac = this.f89026e;
            try {
                this.f89026e = Mac.getInstance(mac.getAlgorithm());
            } catch (Exception e3) {
                if (f89023a.isDebugEnabled()) {
                    Log log = f89023a;
                    StringBuffer stringBuffer = new StringBuffer("Exception when reinstantiating Mac:");
                    stringBuffer.append(e3);
                    log.debug(stringBuffer.toString());
                }
                this.f89026e = mac;
            }
            d.h(e2);
        }
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public boolean b(byte[] bArr) throws XMLSignatureException {
        try {
            if (!this.f89027f || this.b >= e()) {
                return MessageDigestAlgorithm.a(this.f89026e.doFinal(), bArr);
            }
            if (f89023a.isDebugEnabled()) {
                Log log = f89023a;
                StringBuffer stringBuffer = new StringBuffer("HMACOutputLength must not be less than ");
                stringBuffer.append(e());
                log.debug(stringBuffer.toString());
            }
            throw new XMLSignatureException("algorithms.HMACOutputLengthMin", new Object[]{String.valueOf(e())});
        } catch (IllegalStateException e2) {
            d.h(e2);
            return false;
        }
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public void c() {
        this.b = 0;
        this.f89027f = false;
        this.f89026e.reset();
    }

    public abstract String d();

    public abstract int e();

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public String a() {
        f89023a.debug("engineGetJCEAlgorithmString()");
        return this.f89026e.getAlgorithm();
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public String b() {
        return this.f89026e.getProvider().getName();
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public void a(byte b) throws XMLSignatureException {
        try {
            this.f89026e.update(b);
        } catch (IllegalStateException e2) {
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
    public void a(Element element) {
        super.a(element);
        if (element == null) {
            c.t("element null");
            return;
        }
        Text textB = XMLUtils.b(element.getFirstChild(), "HMACOutputLength", 0);
        if (textB != null) {
            this.b = Integer.parseInt(textB.getData());
            this.f89027f = true;
        }
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public void a(byte[] bArr) throws XMLSignatureException {
        try {
            this.f89026e.update(bArr);
        } catch (IllegalStateException e2) {
            d.h(e2);
        }
    }

    @Override // org.apache.xml.security.algorithms.SignatureAlgorithmSpi
    public void a(byte[] bArr, int i2, int i3) throws XMLSignatureException {
        try {
            this.f89026e.update(bArr, i2, i3);
        } catch (IllegalStateException e2) {
            d.h(e2);
        }
    }
}
