package org.apache.xml.security.utils;

import in.swiggy.android.dagger.j4;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public class IdResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Class f89214a;
    private static Log b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static WeakHashMap f89215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static List f89216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f89217e;

    static {
        Class clsA = f89214a;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.utils.IdResolver");
            f89214a = clsA;
        }
        b = LogFactory.getLog(clsA.getName());
        f89215c = new WeakHashMap();
        List listAsList = Arrays.asList("http://www.w3.org/2000/09/xmldsig#", "http://www.w3.org/2001/04/xmlenc#", "http://schemas.xmlsoap.org/soap/security/2000-12", "http://www.w3.org/2002/03/xkms#", "urn:oasis:names:tc:SAML:1.0:assertion", "urn:oasis:names:tc:SAML:1.0:protocol");
        f89216d = listAsList;
        f89217e = listAsList.size();
    }

    private IdResolver() {
    }

    public static int a(Element element, String str, Element[] elementArr) {
        if (!element.hasAttributes()) {
            return 0;
        }
        NamedNodeMap attributes = element.getAttributes();
        int iIndexOf = f89216d.indexOf(element.getNamespaceURI());
        if (iIndexOf < 0) {
            iIndexOf = f89217e;
        }
        int length = attributes.getLength();
        for (int i2 = 0; i2 < length; i2++) {
            Attr attr = (Attr) attributes.item(i2);
            int iIndexOf2 = attr.getNamespaceURI() == null ? iIndexOf : f89216d.indexOf(attr.getNamespaceURI());
            if (iIndexOf2 < 0) {
                iIndexOf2 = f89217e;
            }
            String localName = attr.getLocalName();
            if (localName == null) {
                localName = attr.getName();
            }
            if (localName.length() <= 2) {
                String nodeValue = attr.getNodeValue();
                if (localName.charAt(0) == 'I') {
                    char cCharAt = localName.charAt(1);
                    if (cCharAt == 'd' && nodeValue.equals(str)) {
                        elementArr[iIndexOf2] = element;
                        if (iIndexOf2 == 0) {
                            return 1;
                        }
                    } else if (cCharAt == 'D' && nodeValue.endsWith(str)) {
                        if (iIndexOf2 != 3) {
                            iIndexOf2 = f89217e;
                        }
                        elementArr[iIndexOf2] = element;
                    }
                } else if ("id".equals(localName) && nodeValue.equals(str)) {
                    if (iIndexOf2 != 2) {
                        iIndexOf2 = f89217e;
                    }
                    elementArr[iIndexOf2] = element;
                }
            }
        }
        if (iIndexOf == 3 && (element.getAttribute("OriginalRequestID").equals(str) || element.getAttribute("RequestID").equals(str) || element.getAttribute("ResponseID").equals(str))) {
            elementArr[3] = element;
        } else if (iIndexOf == 4 && element.getAttribute("AssertionID").equals(str)) {
            elementArr[4] = element;
        } else if (iIndexOf == 5 && (element.getAttribute("RequestID").equals(str) || element.getAttribute("ResponseID").equals(str))) {
            elementArr[5] = element;
        }
        return 0;
    }

    private static Element b(Document document, String str) {
        if (b.isDebugEnabled()) {
            Log log = b;
            StringBuffer stringBuffer = new StringBuffer("getElementByIdUsingDOM() Search for ID ");
            stringBuffer.append(str);
            log.debug(stringBuffer.toString());
        }
        return document.getElementById(str);
    }

    private static Element c(Document document, String str) {
        WeakHashMap weakHashMap;
        WeakReference weakReference;
        if (b.isDebugEnabled()) {
            Log log = b;
            StringBuffer stringBuffer = new StringBuffer("getElementByIdType() Search for ID ");
            stringBuffer.append(str);
            log.debug(stringBuffer.toString());
        }
        synchronized (f89215c) {
            weakHashMap = (WeakHashMap) f89215c.get(document);
        }
        if (weakHashMap == null || (weakReference = (WeakReference) weakHashMap.get(str)) == null) {
            return null;
        }
        return (Element) weakReference.get();
    }

    private static int a(Node node, String str, Element[] elementArr) {
        Node parentNode = null;
        Node nextSibling = null;
        while (true) {
            short nodeType = node.getNodeType();
            if (nodeType != 1) {
                node = (nodeType == 9 || nodeType == 11) ? node.getFirstChild() : nextSibling;
            } else {
                Element element = (Element) node;
                if (a(element, str, elementArr) == 1) {
                    return 1;
                }
                Node firstChild = node.getFirstChild();
                if (firstChild != null) {
                    parentNode = element;
                } else if (parentNode != null) {
                    node = node.getNextSibling();
                }
                node = firstChild;
            }
            while (node == null && parentNode != null) {
                node = parentNode.getNextSibling();
                parentNode = parentNode.getParentNode();
                if (parentNode != null && 1 != parentNode.getNodeType()) {
                    parentNode = null;
                }
            }
            if (node == null) {
                return 1;
            }
            nextSibling = node.getNextSibling();
        }
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    public static Element a(Document document, String str) {
        Log log;
        StringBuffer stringBuffer;
        Element elementC = c(document, str);
        if (elementC != null) {
            log = b;
            stringBuffer = new StringBuffer("I could find an Element using the simple getElementByIdType method: ");
        } else {
            elementC = b(document, str);
            if (elementC == null) {
                Element elementA = a((Node) document, str);
                if (elementA == null) {
                    return null;
                }
                a(elementA, str);
                return elementA;
            }
            log = b;
            stringBuffer = new StringBuffer("I could find an Element using the simple getElementByIdUsingDOM method: ");
        }
        stringBuffer.append(elementC.getTagName());
        log.debug(stringBuffer.toString());
        return elementC;
    }

    private static Element a(Node node, String str) {
        int i2 = f89217e + 1;
        Element[] elementArr = new Element[i2];
        a(node, str, elementArr);
        for (int i3 = 0; i3 < i2; i3++) {
            Element element = elementArr[i3];
            if (element != null) {
                return element;
            }
        }
        return null;
    }

    public static void a(Element element, String str) {
        WeakHashMap weakHashMap;
        Document ownerDocument = element.getOwnerDocument();
        synchronized (f89215c) {
            try {
                weakHashMap = (WeakHashMap) f89215c.get(ownerDocument);
                if (weakHashMap == null) {
                    weakHashMap = new WeakHashMap();
                    f89215c.put(ownerDocument, weakHashMap);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        weakHashMap.put(str, new WeakReference(element));
    }
}
