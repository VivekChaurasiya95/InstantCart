package org.apache.xml.security.signature;

import in.swiggy.android.dagger.j4;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.xml.parsers.ParserConfigurationException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.utils.I18n;
import org.apache.xml.security.utils.SignatureElementProxy;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.DOMException;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes8.dex */
public class Manifest extends SignatureElementProxy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89127a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static Class f89128f;
    List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Element[] f89129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    HashMap f89130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    List f89131e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean[] f89132g;

    static {
        Class clsA = f89128f;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.signature.Manifest");
            f89128f = clsA;
        }
        f89127a = LogFactory.getLog(clsA.getName());
    }

    public Manifest(Element element, String str) {
        super(element, str);
        this.f89132g = null;
        this.f89130d = null;
        this.f89131e = null;
        Element[] elementArrA = XMLUtils.a(this.f89205k.getFirstChild(), "Reference");
        this.f89129c = elementArrA;
        int length = elementArrA.length;
        if (length == 0) {
            throw new DOMException((short) 4, I18n.a("xml.WrongContent", new Object[]{"Reference", "Manifest"}));
        }
        this.b = new ArrayList(length);
        for (int i2 = 0; i2 < length; i2++) {
            this.b.add(null);
        }
    }

    public boolean a(boolean z) throws XMLSecurityException {
        if (this.f89129c == null) {
            this.f89129c = XMLUtils.a(this.f89205k.getFirstChild(), "Reference");
        }
        if (f89127a.isDebugEnabled()) {
            Log log = f89127a;
            StringBuffer stringBuffer = new StringBuffer("verify ");
            stringBuffer.append(this.f89129c.length);
            stringBuffer.append(" References");
            log.debug(stringBuffer.toString());
            Log log2 = f89127a;
            StringBuffer stringBuffer2 = new StringBuffer("I am ");
            stringBuffer2.append(z ? "" : "not");
            stringBuffer2.append(" requested to follow nested Manifests");
            log2.debug(stringBuffer2.toString());
        }
        Element[] elementArr = this.f89129c;
        if (elementArr.length == 0) {
            throw new XMLSecurityException("empty");
        }
        this.f89132g = new boolean[elementArr.length];
        boolean z2 = true;
        for (int i2 = 0; i2 < this.f89129c.length; i2++) {
            Reference reference = new Reference(this.f89129c[i2], this.f89206l, this);
            this.b.set(i2, reference);
            try {
                boolean zJ = reference.j();
                a(i2, zJ);
                if (!zJ) {
                    z2 = false;
                }
                if (f89127a.isDebugEnabled()) {
                    Log log3 = f89127a;
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("The Reference has Type ");
                    stringBuffer3.append(reference.c());
                    log3.debug(stringBuffer3.toString());
                }
                if (z2 && z && reference.f()) {
                    f89127a.debug("We have to follow a nested Manifest");
                    Manifest manifest = null;
                    try {
                        try {
                            try {
                                XMLSignatureInput xMLSignatureInputA = reference.a((OutputStream) null);
                                for (Node node : xMLSignatureInputA.b()) {
                                    if (node.getNodeType() == 1 && ((Element) node).getNamespaceURI().equals("http://www.w3.org/2000/09/xmldsig#") && ((Element) node).getLocalName().equals("Manifest")) {
                                        try {
                                            manifest = new Manifest((Element) node, xMLSignatureInputA.k());
                                            break;
                                        } catch (XMLSecurityException unused) {
                                            continue;
                                        }
                                    }
                                }
                                if (manifest == null) {
                                    throw new MissingResourceFailureException("empty", reference);
                                }
                                manifest.f89131e = this.f89131e;
                                manifest.f89130d = this.f89130d;
                                if (manifest.a(z)) {
                                    f89127a.debug("The nested Manifest was valid (good)");
                                } else {
                                    f89127a.warn("The nested Manifest was invalid (bad)");
                                    z2 = false;
                                }
                            } catch (IOException e2) {
                                throw new ReferenceNotInitializedException("empty", e2);
                            }
                        } catch (SAXException e3) {
                            throw new ReferenceNotInitializedException("empty", e3);
                        }
                    } catch (ParserConfigurationException e4) {
                        throw new ReferenceNotInitializedException("empty", e4);
                    }
                }
            } catch (ReferenceNotInitializedException e5) {
                throw new MissingResourceFailureException("signature.Verification.Reference.NoInput", new Object[]{reference.b()}, e5, reference);
            }
        }
        return z2;
    }

    @Override // org.apache.xml.security.utils.ElementProxy
    public String e() {
        return "Manifest";
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    private void a(int i2, boolean z) {
        if (this.f89132g == null) {
            this.f89132g = new boolean[a()];
        }
        this.f89132g[i2] = z;
    }

    public int a() {
        return this.b.size();
    }
}
