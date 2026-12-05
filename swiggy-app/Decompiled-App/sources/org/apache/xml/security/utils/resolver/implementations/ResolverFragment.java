package org.apache.xml.security.utils.resolver.implementations;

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
public class ResolverFragment extends ResourceResolverSpi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Log f89247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static Class f89248e;

    static {
        Class clsC = f89248e;
        if (clsC == null) {
            clsC = c("org.apache.xml.security.utils.resolver.implementations.ResolverFragment");
            f89248e = clsC;
        }
        f89247d = LogFactory.getLog(clsC.getName());
    }

    public static Class c(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    @Override // org.apache.xml.security.utils.resolver.ResourceResolverSpi
    public XMLSignatureInput a(Attr attr, String str) throws ResourceResolverException {
        Node node;
        String nodeValue = attr.getNodeValue();
        Document ownerDocument = attr.getOwnerElement().getOwnerDocument();
        if (nodeValue.equals("")) {
            f89247d.debug("ResolverFragment with empty URI (means complete document)");
            node = ownerDocument;
        } else {
            String strSubstring = nodeValue.substring(1);
            Element elementA = IdResolver.a(ownerDocument, strSubstring);
            if (elementA == null) {
                throw new ResourceResolverException("signature.Verification.MissingID", new Object[]{strSubstring}, attr, str);
            }
            node = elementA;
            if (f89247d.isDebugEnabled()) {
                Log log = f89247d;
                StringBuffer stringBuffer = new StringBuffer("Try to catch an Element with ID ");
                stringBuffer.append(strSubstring);
                stringBuffer.append(" and Element was ");
                stringBuffer.append(elementA);
                log.debug(stringBuffer.toString());
                node = elementA;
            }
        }
        XMLSignatureInput xMLSignatureInput = new XMLSignatureInput(node);
        xMLSignatureInput.c(true);
        xMLSignatureInput.a("text/xml");
        String nodeValue2 = attr.getNodeValue();
        if (str != null) {
            nodeValue2 = str.concat(nodeValue2);
        }
        xMLSignatureInput.b(nodeValue2);
        return xMLSignatureInput;
    }

    @Override // org.apache.xml.security.utils.resolver.ResourceResolverSpi
    public boolean b(Attr attr, String str) {
        if (attr == null) {
            f89247d.debug("Quick fail for null uri");
            return false;
        }
        String nodeValue = attr.getNodeValue();
        if (nodeValue.equals("") || (nodeValue.charAt(0) == '#' && !(nodeValue.charAt(1) == 'x' && nodeValue.startsWith("#xpointer(")))) {
            if (f89247d.isDebugEnabled()) {
                Log log = f89247d;
                StringBuffer stringBuffer = new StringBuffer("State I can resolve reference: \"");
                stringBuffer.append(nodeValue);
                stringBuffer.append("\"");
                log.debug(stringBuffer.toString());
            }
            return true;
        }
        if (f89247d.isDebugEnabled()) {
            Log log2 = f89247d;
            StringBuffer stringBuffer2 = new StringBuffer("Do not seem to be able to resolve reference: \"");
            stringBuffer2.append(nodeValue);
            stringBuffer2.append("\"");
            log2.debug(stringBuffer2.toString());
        }
        return false;
    }

    @Override // org.apache.xml.security.utils.resolver.ResourceResolverSpi
    public boolean a() {
        return true;
    }
}
