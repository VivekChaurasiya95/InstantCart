package org.apache.xml.security.signature;

import in.swiggy.android.dagger.j4;
import java.io.IOException;
import java.io.OutputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;
import org.apache.commons.io.file.d;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.algorithms.MessageDigestAlgorithm;
import org.apache.xml.security.c14n.CanonicalizationException;
import org.apache.xml.security.c14n.InvalidCanonicalizerException;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.transforms.TransformationException;
import org.apache.xml.security.transforms.Transforms;
import org.apache.xml.security.utils.Base64;
import org.apache.xml.security.utils.DigesterOutputStream;
import org.apache.xml.security.utils.SignatureElementProxy;
import org.apache.xml.security.utils.UnsyncBufferedOutputStream;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.utils.resolver.ResourceResolver;
import org.apache.xml.security.utils.resolver.ResourceResolverException;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes8.dex */
public class Reference extends SignatureElementProxy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89134a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Class f89135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f89136e = ((Boolean) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.xml.security.signature.Reference.1
        @Override // java.security.PrivilegedAction
        public Object run() {
            return Boolean.valueOf(Boolean.getBoolean("org.apache.xml.security.useC14N11"));
        }
    })).booleanValue();
    Manifest b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    XMLSignatureInput f89137c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Transforms f89138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Element f89139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Element f89140h;

    static {
        Class clsA = f89135d;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.signature.Reference");
            f89135d = clsA;
        }
        f89134a = LogFactory.getLog(clsA.getName());
    }

    public Reference(Element element, String str, Manifest manifest) {
        super(element, str);
        this.b = null;
        this.f89206l = str;
        Element elementA = XMLUtils.a(element.getFirstChild());
        if ("Transforms".equals(elementA.getLocalName()) && "http://www.w3.org/2000/09/xmldsig#".equals(elementA.getNamespaceURI())) {
            this.f89138f = new Transforms(elementA, this.f89206l);
            elementA = XMLUtils.a(elementA.getNextSibling());
        }
        this.f89139g = elementA;
        this.f89140h = XMLUtils.a(elementA.getNextSibling());
        this.b = manifest;
    }

    private byte[] a(boolean z) throws ReferenceNotInitializedException {
        try {
            MessageDigestAlgorithm messageDigestAlgorithmA = a();
            messageDigestAlgorithmA.c();
            DigesterOutputStream digesterOutputStream = new DigesterOutputStream(messageDigestAlgorithmA);
            UnsyncBufferedOutputStream unsyncBufferedOutputStream = new UnsyncBufferedOutputStream(digesterOutputStream);
            XMLSignatureInput xMLSignatureInputA = a(unsyncBufferedOutputStream);
            if (!f89136e || z || xMLSignatureInputA.i() || xMLSignatureInputA.h()) {
                xMLSignatureInputA.a(unsyncBufferedOutputStream);
            } else {
                if (this.f89138f == null) {
                    Transforms transforms = new Transforms(this.f89207m);
                    this.f89138f = transforms;
                    this.f89205k.insertBefore(transforms.k(), this.f89139g);
                }
                this.f89138f.a("http://www.w3.org/2006/12/xml-c14n11");
                xMLSignatureInputA.a(unsyncBufferedOutputStream, true);
            }
            unsyncBufferedOutputStream.flush();
            return digesterOutputStream.a();
        } catch (IOException e2) {
            throw new ReferenceNotInitializedException("empty", e2);
        } catch (XMLSecurityException e3) {
            throw new ReferenceNotInitializedException("empty", e3);
        }
    }

    public String b() {
        return this.f89205k.getAttributeNS(null, "URI");
    }

    public String c() {
        return this.f89205k.getAttributeNS(null, "Type");
    }

    @Override // org.apache.xml.security.utils.ElementProxy
    public String e() {
        return "Reference";
    }

    public boolean f() {
        return "http://www.w3.org/2000/09/xmldsig#Manifest".equals(c());
    }

    public XMLSignatureInput g() throws ReferenceNotInitializedException {
        try {
            String nodeValue = null;
            Attr attributeNodeNS = this.f89205k.getAttributeNodeNS(null, "URI");
            if (attributeNodeNS != null) {
                nodeValue = attributeNodeNS.getNodeValue();
            }
            ResourceResolver resourceResolverA = ResourceResolver.a(attributeNodeNS, this.f89206l, this.b.f89131e);
            if (resourceResolverA == null) {
                throw new ReferenceNotInitializedException("signature.Verification.Reference.NoInput", new Object[]{nodeValue});
            }
            resourceResolverA.a(this.b.f89130d);
            return resourceResolverA.b(attributeNodeNS, this.f89206l);
        } catch (ResourceResolverException e2) {
            throw new ReferenceNotInitializedException("empty", e2);
        } catch (XMLSecurityException e3) {
            throw new ReferenceNotInitializedException("empty", e3);
        }
    }

    public Transforms h() {
        return this.f89138f;
    }

    public byte[] i() throws XMLSecurityException {
        Element element = this.f89140h;
        if (element != null) {
            return Base64.a(element);
        }
        throw new XMLSecurityException("signature.Verification.NoSignatureElement", new Object[]{"DigestValue", "http://www.w3.org/2000/09/xmldsig#"});
    }

    public boolean j() {
        byte[] bArrI = i();
        byte[] bArrA = a(true);
        boolean zA = MessageDigestAlgorithm.a(bArrI, bArrA);
        if (zA) {
            Log log = f89134a;
            StringBuffer stringBuffer = new StringBuffer("Verification successful for URI \"");
            stringBuffer.append(b());
            stringBuffer.append("\"");
            log.debug(stringBuffer.toString());
            return zA;
        }
        Log log2 = f89134a;
        StringBuffer stringBuffer2 = new StringBuffer("Verification failed for URI \"");
        stringBuffer2.append(b());
        stringBuffer2.append("\"");
        log2.warn(stringBuffer2.toString());
        Log log3 = f89134a;
        StringBuffer stringBuffer3 = new StringBuffer("Expected Digest: ");
        stringBuffer3.append(Base64.b(bArrI));
        log3.warn(stringBuffer3.toString());
        Log log4 = f89134a;
        StringBuffer stringBuffer4 = new StringBuffer("Actual Digest: ");
        stringBuffer4.append(Base64.b(bArrA));
        log4.warn(stringBuffer4.toString());
        return zA;
    }

    public MessageDigestAlgorithm a() {
        String attributeNS;
        Element element = this.f89139g;
        if (element == null || (attributeNS = element.getAttributeNS(null, "Algorithm")) == null) {
            return null;
        }
        return MessageDigestAlgorithm.a(this.f89207m, attributeNS);
    }

    public XMLSignatureInput a(OutputStream outputStream) {
        try {
            XMLSignatureInput xMLSignatureInputA = a(g(), outputStream);
            this.f89137c = xMLSignatureInputA;
            return xMLSignatureInputA;
        } catch (XMLSecurityException e2) {
            throw new ReferenceNotInitializedException("empty", e2);
        }
    }

    private XMLSignatureInput a(XMLSignatureInput xMLSignatureInput, OutputStream outputStream) throws XMLSignatureException {
        try {
            Transforms transformsH = h();
            if (transformsH == null) {
                return xMLSignatureInput;
            }
            XMLSignatureInput xMLSignatureInputA = transformsH.a(xMLSignatureInput, outputStream);
            this.f89137c = xMLSignatureInputA;
            return xMLSignatureInputA;
        } catch (CanonicalizationException e2) {
            d.h(e2);
            return null;
        } catch (InvalidCanonicalizerException e3) {
            d.h(e3);
            return null;
        } catch (TransformationException e4) {
            d.h(e4);
            return null;
        } catch (ResourceResolverException e5) {
            d.h(e5);
            return null;
        } catch (XMLSecurityException e6) {
            d.h(e6);
            return null;
        }
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }
}
