package org.apache.xml.security.utils.resolver.implementations;

import defpackage.w;
import in.swiggy.android.dagger.j4;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.utils.IdResolver;
import org.apache.xml.security.utils.resolver.ResourceResolverException;
import org.apache.xml.security.utils.resolver.ResourceResolverSpi;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public class ResolverXPointer extends ResourceResolverSpi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Log f89252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static Class f89253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f89254f;

    static {
        Class clsC = f89253e;
        if (clsC == null) {
            clsC = c("org.apache.xml.security.utils.resolver.implementations.ResolverXPointer");
            f89253e = clsC;
        }
        f89252d = LogFactory.getLog(clsC.getName());
        f89254f = 13;
    }

    public static Class c(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    private static boolean d(String str) {
        return str.equals("#xpointer(/)");
    }

    private static boolean e(String str) {
        if (str.startsWith("#xpointer(id(") && str.endsWith("))")) {
            String strF = w.f(2, f89254f, str);
            int length = strF.length() - 1;
            if ((strF.charAt(0) == '\"' && strF.charAt(length) == '\"') || (strF.charAt(0) == '\'' && strF.charAt(length) == '\'')) {
                if (f89252d.isDebugEnabled()) {
                    f89252d.debug("Id=".concat(strF.substring(1, length)));
                }
                return true;
            }
        }
        return false;
    }

    private static String f(String str) {
        if (!str.startsWith("#xpointer(id(") || !str.endsWith("))")) {
            return null;
        }
        String strF = w.f(2, f89254f, str);
        int length = strF.length() - 1;
        if ((strF.charAt(0) == '\"' && strF.charAt(length) == '\"') || (strF.charAt(0) == '\'' && strF.charAt(length) == '\'')) {
            return strF.substring(1, length);
        }
        return null;
    }

    @Override // org.apache.xml.security.utils.resolver.ResourceResolverSpi
    public XMLSignatureInput a(Attr attr, String str) throws ResourceResolverException {
        Document ownerDocument = attr.getOwnerElement().getOwnerDocument();
        String nodeValue = attr.getNodeValue();
        Node node = ownerDocument;
        if (!d(nodeValue)) {
            if (e(nodeValue)) {
                String strF = f(nodeValue);
                Element elementA = IdResolver.a(ownerDocument, strF);
                node = elementA;
                if (elementA == null) {
                    throw new ResourceResolverException("signature.Verification.MissingID", new Object[]{strF}, attr, str);
                }
            } else {
                node = null;
            }
        }
        XMLSignatureInput xMLSignatureInput = new XMLSignatureInput(node);
        xMLSignatureInput.a("text/xml");
        xMLSignatureInput.b((str == null || str.length() <= 0) ? attr.getNodeValue() : str.concat(attr.getNodeValue()));
        return xMLSignatureInput;
    }

    @Override // org.apache.xml.security.utils.resolver.ResourceResolverSpi
    public boolean b(Attr attr, String str) {
        if (attr == null) {
            return false;
        }
        String nodeValue = attr.getNodeValue();
        return d(nodeValue) || e(nodeValue);
    }

    @Override // org.apache.xml.security.utils.resolver.ResourceResolverSpi
    public boolean a() {
        return true;
    }
}
