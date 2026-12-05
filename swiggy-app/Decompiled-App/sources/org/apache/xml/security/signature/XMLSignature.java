package org.apache.xml.security.signature;

import in.swiggy.android.dagger.j4;
import java.io.IOException;
import java.security.Key;
import org.apache.commons.io.file.d;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.algorithms.SignatureAlgorithm;
import org.apache.xml.security.exceptions.Base64DecodingException;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.keys.KeyInfo;
import org.apache.xml.security.utils.Base64;
import org.apache.xml.security.utils.SignatureElementProxy;
import org.apache.xml.security.utils.SignerOutputStream;
import org.apache.xml.security.utils.UnsyncBufferedOutputStream;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes8.dex */
public final class XMLSignature extends SignatureElementProxy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89144a;
    static Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SignedInfo f89145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private KeyInfo f89146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f89147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Element f89148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f89149g;

    static {
        Class clsA = b;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.signature.XMLSignature");
            b = clsA;
        }
        f89144a = LogFactory.getLog(clsA.getName());
    }

    public XMLSignature(Element element, String str) throws XMLSignatureException {
        super(element, str);
        this.f89145c = null;
        this.f89146d = null;
        this.f89147e = false;
        this.f89149g = 0;
        Element elementA = XMLUtils.a(element.getFirstChild());
        if (elementA == null) {
            throw new XMLSignatureException("xml.WrongContent", new Object[]{"SignedInfo", "Signature"});
        }
        this.f89145c = new SignedInfo(elementA, str);
        Element elementA2 = XMLUtils.a(XMLUtils.a(element.getFirstChild()).getNextSibling());
        this.f89148f = elementA2;
        if (elementA2 == null) {
            throw new XMLSignatureException("xml.WrongContent", new Object[]{"SignatureValue", "Signature"});
        }
        Element elementA3 = XMLUtils.a(elementA2.getNextSibling());
        if (elementA3 != null && elementA3.getNamespaceURI().equals("http://www.w3.org/2000/09/xmldsig#") && elementA3.getLocalName().equals("KeyInfo")) {
            this.f89146d = new KeyInfo(elementA3, str);
        }
        this.f89149g = 1;
    }

    public boolean a(Key key) throws XMLSignatureException {
        byte[] bArrB;
        if (key == null) {
            throw new XMLSignatureException("empty", new Object[]{"Didn't get a key"});
        }
        try {
            SignedInfo signedInfoA = a();
            SignatureAlgorithm signatureAlgorithmC = signedInfoA.c();
            if (f89144a.isDebugEnabled()) {
                Log log = f89144a;
                StringBuffer stringBuffer = new StringBuffer("SignatureMethodURI = ");
                stringBuffer.append(signatureAlgorithmC.a());
                log.debug(stringBuffer.toString());
                Log log2 = f89144a;
                StringBuffer stringBuffer2 = new StringBuffer("jceSigAlgorithm    = ");
                stringBuffer2.append(signatureAlgorithmC.b());
                log2.debug(stringBuffer2.toString());
                Log log3 = f89144a;
                StringBuffer stringBuffer3 = new StringBuffer("jceSigProvider     = ");
                stringBuffer3.append(signatureAlgorithmC.c());
                log3.debug(stringBuffer3.toString());
                Log log4 = f89144a;
                StringBuffer stringBuffer4 = new StringBuffer("PublicKey = ");
                stringBuffer4.append(key);
                log4.debug(stringBuffer4.toString());
            }
            try {
                signatureAlgorithmC.a(key);
                UnsyncBufferedOutputStream unsyncBufferedOutputStream = new UnsyncBufferedOutputStream(new SignerOutputStream(signatureAlgorithmC));
                signedInfoA.a(unsyncBufferedOutputStream);
                unsyncBufferedOutputStream.close();
                bArrB = b();
            } catch (IOException unused) {
                signatureAlgorithmC.f();
                bArrB = null;
            } catch (XMLSecurityException e2) {
                signatureAlgorithmC.f();
                throw e2;
            }
            if (signatureAlgorithmC.b(bArrB)) {
                return signedInfoA.b(this.f89147e);
            }
            f89144a.warn("Signature verification failed.");
            return false;
        } catch (XMLSignatureException e3) {
            throw e3;
        } catch (XMLSecurityException e4) {
            d.h(e4);
            return false;
        }
    }

    public byte[] b() throws XMLSignatureException {
        try {
            return Base64.a(this.f89148f);
        } catch (Base64DecodingException e2) {
            d.h(e2);
            return null;
        }
    }

    @Override // org.apache.xml.security.utils.ElementProxy
    public String e() {
        return "Signature";
    }

    public SignedInfo a() {
        return this.f89145c;
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }
}
