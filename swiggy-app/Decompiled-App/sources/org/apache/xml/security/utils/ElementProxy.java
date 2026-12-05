package org.apache.xml.security.utils;

import in.swiggy.android.dagger.j4;
import java.util.HashMap;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.Text;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ElementProxy {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static Log f89204j;
    static HashMap n;
    static HashMap o;
    static Class p;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected Element f89205k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected String f89206l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected Document f89207m;

    static {
        Class clsC = p;
        if (clsC == null) {
            clsC = c("org.apache.xml.security.utils.ElementProxy");
            p = clsC;
        }
        f89204j = LogFactory.getLog(clsC.getName());
        n = new HashMap();
        o = new HashMap();
    }

    public ElementProxy(Element element, String str) throws XMLSecurityException {
        this.f89205k = null;
        this.f89206l = null;
        this.f89207m = null;
        if (element == null) {
            throw new XMLSecurityException("ElementProxy.nullElement");
        }
        if (f89204j.isDebugEnabled()) {
            Log log = f89204j;
            StringBuffer stringBuffer = new StringBuffer("setElement(\"");
            stringBuffer.append(element.getTagName());
            stringBuffer.append("\", \"");
            stringBuffer.append(str);
            stringBuffer.append("\")");
            log.debug(stringBuffer.toString());
        }
        this.f89207m = element.getOwnerDocument();
        this.f89205k = element;
        this.f89206l = str;
        m();
    }

    public static void d(String str, String str2) throws XMLSecurityException {
        if (n.containsValue(str2)) {
            Object obj = n.get(str);
            if (!obj.equals(str2)) {
                throw new XMLSecurityException("prefix.AlreadyAssigned", new Object[]{str2, str, obj});
            }
        }
        if ("http://www.w3.org/2000/09/xmldsig#".equals(str)) {
            XMLUtils.f89231a = str2;
        }
        if ("http://www.w3.org/2001/04/xmlenc#".equals(str)) {
            XMLUtils.b = str2;
        }
        n.put(str, str2.intern());
        if (str2.length() == 0) {
            o.put(str, "xmlns");
        } else {
            o.put(str, "xmlns:".concat(str2).intern());
        }
    }

    public String b(String str, String str2) {
        return ((Text) XMLUtils.a(this.f89205k.getFirstChild(), str2, str, 0).getFirstChild()).getData();
    }

    public int c(String str, String str2) {
        int i2 = 0;
        for (Node firstChild = this.f89205k.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            if (str2.equals(firstChild.getLocalName()) && str.equals(firstChild.getNamespaceURI())) {
                i2++;
            }
        }
        return i2;
    }

    public abstract String d();

    public abstract String e();

    public final Element k() {
        return this.f89205k;
    }

    public String l() {
        return this.f89206l;
    }

    public void m() throws XMLSecurityException {
        String strE = e();
        String strD = d();
        String localName = this.f89205k.getLocalName();
        String namespaceURI = this.f89205k.getNamespaceURI();
        if (strD.equals(namespaceURI) || strE.equals(localName)) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(namespaceURI);
        stringBuffer.append(":");
        stringBuffer.append(localName);
        String string = stringBuffer.toString();
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(strD);
        stringBuffer2.append(":");
        stringBuffer2.append(strE);
        throw new XMLSecurityException("xml.WrongElement", new Object[]{string, stringBuffer2.toString()});
    }

    public byte[] n() {
        return Base64.a(XMLUtils.a(this.f89205k));
    }

    public String o() {
        return XMLUtils.a(this.f89205k);
    }

    public ElementProxy() {
        this.f89205k = null;
        this.f89206l = null;
        this.f89207m = null;
    }

    public static Class c(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }
}
