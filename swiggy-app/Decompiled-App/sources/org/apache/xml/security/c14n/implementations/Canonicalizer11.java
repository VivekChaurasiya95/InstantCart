package org.apache.xml.security.c14n.implementations;

import androidx.camera.camera2.internal.l;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.dagger.j4;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.c14n.CanonicalizationException;
import org.apache.xml.security.c14n.helper.C14nHelper;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.utils.XMLUtils;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public abstract class Canonicalizer11 extends CanonicalizerBase {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Log f89040d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static Class f89041f;
    boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final SortedSet f89042c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    XmlAttrStack f89043e;

    public static class XmlAttrStack {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        XmlsStackElement f89045c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f89044a = 0;
        int b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        List f89046d = new ArrayList();

        public static class XmlsStackElement {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f89047a;
            boolean b = false;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            List f89048c = new ArrayList();
        }

        public void a(Collection collection) {
            Attr attr;
            String value;
            if (this.f89045c == null) {
                XmlsStackElement xmlsStackElement = new XmlsStackElement();
                this.f89045c = xmlsStackElement;
                int i2 = this.f89044a;
                xmlsStackElement.f89047a = i2;
                this.b = i2;
                this.f89046d.add(xmlsStackElement);
            }
            int size = this.f89046d.size() - 2;
            if (size != -1) {
                XmlsStackElement xmlsStackElement2 = (XmlsStackElement) this.f89046d.get(size);
                if (!xmlsStackElement2.b || xmlsStackElement2.f89047a + 1 != this.f89044a) {
                    HashMap map = new HashMap();
                    ArrayList<Attr> arrayList = new ArrayList();
                    boolean z = true;
                    while (size >= 0) {
                        XmlsStackElement xmlsStackElement3 = (XmlsStackElement) this.f89046d.get(size);
                        if (xmlsStackElement3.b) {
                            z = false;
                        }
                        Iterator it = xmlsStackElement3.f89048c.iterator();
                        while (it.hasNext() && z) {
                            Attr attr2 = (Attr) it.next();
                            if (attr2.getLocalName().equals("base")) {
                                if (!xmlsStackElement3.b) {
                                    arrayList.add(attr2);
                                }
                            } else if (!map.containsKey(attr2.getName())) {
                                map.put(attr2.getName(), attr2);
                            }
                        }
                        size--;
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = this.f89045c.f89048c.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                attr = (Attr) it2.next();
                                if (attr.getLocalName().equals("base")) {
                                    value = attr.getValue();
                                    break;
                                }
                            } else {
                                attr = null;
                                value = null;
                                break;
                            }
                        }
                        for (Attr attr3 : arrayList) {
                            if (value == null) {
                                value = attr3.getValue();
                                attr = attr3;
                            } else {
                                try {
                                    value = Canonicalizer11.a(attr3.getValue(), value);
                                } catch (URISyntaxException e2) {
                                    e2.printStackTrace();
                                }
                            }
                        }
                        if (value != null && value.length() != 0) {
                            attr.setValue(value);
                            collection.add(attr);
                        }
                    }
                    this.f89045c.b = true;
                    collection.addAll(map.values());
                    return;
                }
            }
            collection.addAll(this.f89045c.f89048c);
            this.f89045c.b = true;
        }

        public void a(int i2) {
            this.f89044a = i2;
            if (i2 == -1) {
                return;
            }
            this.f89045c = null;
            while (this.b >= this.f89044a) {
                List list = this.f89046d;
                list.remove(list.size() - 1);
                if (this.f89046d.size() == 0) {
                    this.b = 0;
                    return;
                }
                this.b = ((XmlsStackElement) l.h(1, this.f89046d)).f89047a;
            }
        }

        public void a(Attr attr) {
            if (this.f89045c == null) {
                XmlsStackElement xmlsStackElement = new XmlsStackElement();
                this.f89045c = xmlsStackElement;
                xmlsStackElement.f89047a = this.f89044a;
                this.f89046d.add(xmlsStackElement);
                this.b = this.f89044a;
            }
            this.f89045c.f89048c.add(attr);
        }
    }

    static {
        Class clsA = f89041f;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.c14n.implementations.Canonicalizer11");
            f89041f = clsA;
        }
        f89040d = LogFactory.getLog(clsA.getName());
    }

    public Canonicalizer11(boolean z) {
        super(z);
        this.b = true;
        this.f89042c = new TreeSet(CanonicalizerBase.f89061g);
        this.f89043e = new XmlAttrStack();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a9 A[PHI: r13
  0x00a9: PHI (r13v13 java.lang.String) = (r13v12 java.lang.String), (r13v20 java.lang.String) binds: [B:31:0x00a7, B:49:0x00fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7 A[PHI: r13
  0x00b7: PHI (r13v14 java.lang.String) = (r13v12 java.lang.String), (r13v20 java.lang.String) binds: [B:34:0x00b5, B:52:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5 A[PHI: r13
  0x00c5: PHI (r13v15 java.lang.String) = (r13v12 java.lang.String), (r13v20 java.lang.String) binds: [B:37:0x00c3, B:55:0x0114] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00da A[PHI: r0 r13
  0x00da: PHI (r0v6 java.lang.StringBuffer) = (r0v5 java.lang.StringBuffer), (r0v9 java.lang.StringBuffer) binds: [B:42:0x00d8, B:60:0x0126] A[DONT_GENERATE, DONT_INLINE]
  0x00da: PHI (r13v16 java.lang.String) = (r13v12 java.lang.String), (r13v20 java.lang.String) binds: [B:42:0x00d8, B:60:0x0126] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00df A[PHI: r4 r13
  0x00df: PHI (r4v14 int) = (r4v11 int), (r4v18 int) binds: [B:40:0x00cd, B:58:0x011b] A[DONT_GENERATE, DONT_INLINE]
  0x00df: PHI (r13v19 java.lang.String) = (r13v12 java.lang.String), (r13v20 java.lang.String) binds: [B:40:0x00cd, B:58:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
    private static String b(String str) {
        int iLastIndexOf;
        int i2;
        String strSubstring;
        f89040d.debug("STEP   OUTPUT BUFFER\t\tINPUT BUFFER");
        while (str.indexOf("//") > -1) {
            str = str.replaceAll("//", RemoteSettings.FORWARD_SLASH_STRING);
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (str.charAt(0) == '/') {
            stringBuffer.append(RemoteSettings.FORWARD_SLASH_STRING);
            str = str.substring(1);
        }
        a("1 ", stringBuffer.toString(), str);
        while (str.length() != 0) {
            if (str.startsWith("./")) {
                str = str.substring(2);
            } else if (str.startsWith("../")) {
                str = str.substring(3);
                if (!stringBuffer.toString().equals(RemoteSettings.FORWARD_SLASH_STRING)) {
                    stringBuffer.append("../");
                }
            } else {
                if (str.startsWith("/./")) {
                    str = str.substring(2);
                } else if (str.equals("/.")) {
                    str = str.replaceFirst("/.", RemoteSettings.FORWARD_SLASH_STRING);
                } else if (str.startsWith("/../")) {
                    str = str.substring(3);
                    if (stringBuffer.length() == 0) {
                        stringBuffer.append(RemoteSettings.FORWARD_SLASH_STRING);
                    } else if (stringBuffer.toString().endsWith("../")) {
                        stringBuffer.append("..");
                    } else if (stringBuffer.toString().endsWith("..")) {
                        stringBuffer.append("/..");
                    } else {
                        iLastIndexOf = stringBuffer.lastIndexOf(RemoteSettings.FORWARD_SLASH_STRING);
                        if (iLastIndexOf == -1) {
                            stringBuffer = new StringBuffer();
                            if (str.charAt(0) == '/') {
                                str = str.substring(1);
                            }
                        } else {
                            stringBuffer = stringBuffer.delete(iLastIndexOf, stringBuffer.length());
                        }
                    }
                    a("2C", stringBuffer.toString(), str);
                } else if (str.equals("/..")) {
                    str = str.replaceFirst("/..", RemoteSettings.FORWARD_SLASH_STRING);
                    if (stringBuffer.length() == 0) {
                        stringBuffer.append(RemoteSettings.FORWARD_SLASH_STRING);
                    } else if (stringBuffer.toString().endsWith("../")) {
                        stringBuffer.append("..");
                    } else if (stringBuffer.toString().endsWith("..")) {
                        stringBuffer.append("/..");
                    } else {
                        iLastIndexOf = stringBuffer.lastIndexOf(RemoteSettings.FORWARD_SLASH_STRING);
                        if (iLastIndexOf == -1) {
                            stringBuffer = new StringBuffer();
                            if (str.charAt(0) == '/') {
                                str = str.substring(1);
                            }
                        } else {
                            stringBuffer = stringBuffer.delete(iLastIndexOf, stringBuffer.length());
                        }
                    }
                    a("2C", stringBuffer.toString(), str);
                } else {
                    String strSubstring2 = "";
                    if (str.equals(CLConstants.DOT_SALT_DELIMETER)) {
                        a("2D", stringBuffer.toString(), "");
                    } else if (str.equals("..")) {
                        if (!stringBuffer.toString().equals(RemoteSettings.FORWARD_SLASH_STRING)) {
                            stringBuffer.append("..");
                        }
                        a("2D", stringBuffer.toString(), "");
                    } else {
                        int iIndexOf = str.indexOf(47);
                        if (iIndexOf == 0) {
                            i2 = iIndexOf;
                            iIndexOf = str.indexOf(47, 1);
                        } else {
                            i2 = 0;
                        }
                        if (iIndexOf == -1) {
                            strSubstring = str.substring(i2);
                        } else {
                            String strSubstring3 = str.substring(i2, iIndexOf);
                            strSubstring2 = str.substring(iIndexOf);
                            strSubstring = strSubstring3;
                        }
                        stringBuffer.append(strSubstring);
                        a("2E", stringBuffer.toString(), strSubstring2);
                    }
                    str = strSubstring2;
                }
                a("2B", stringBuffer.toString(), str);
            }
            a("2A", stringBuffer.toString(), str);
        }
        if (stringBuffer.toString().endsWith("..")) {
            stringBuffer.append(RemoteSettings.FORWARD_SLASH_STRING);
            a("3 ", stringBuffer.toString(), str);
        }
        return stringBuffer.toString();
    }

    @Override // org.apache.xml.security.c14n.implementations.CanonicalizerBase
    public Iterator a(Element element, NameSpaceSymbTable nameSpaceSymbTable) throws CanonicalizationException {
        Node nodeB;
        if (!element.hasAttributes() && !this.b) {
            return null;
        }
        SortedSet sortedSet = this.f89042c;
        sortedSet.clear();
        NamedNodeMap attributes = element.getAttributes();
        int length = attributes.getLength();
        for (int i2 = 0; i2 < length; i2++) {
            Attr attr = (Attr) attributes.item(i2);
            if ("http://www.w3.org/2000/xmlns/".equals(attr.getNamespaceURI())) {
                String localName = attr.getLocalName();
                String value = attr.getValue();
                if ((!"xml".equals(localName) || !"http://www.w3.org/XML/1998/namespace".equals(value)) && (nodeB = nameSpaceSymbTable.b(localName, value, attr)) != null) {
                    sortedSet.add(nodeB);
                    if (C14nHelper.a(attr)) {
                        throw new CanonicalizationException("c14n.Canonicalizer.RelativeNamespace", new Object[]{element.getTagName(), localName, attr.getNodeValue()});
                    }
                }
            } else {
                sortedSet.add(attr);
            }
        }
        if (this.b) {
            nameSpaceSymbTable.a(sortedSet);
            this.f89043e.a(sortedSet);
            this.b = false;
        }
        return sortedSet.iterator();
    }

    @Override // org.apache.xml.security.c14n.implementations.CanonicalizerBase
    public void c(Element element, NameSpaceSymbTable nameSpaceSymbTable) {
        if (element.hasAttributes()) {
            this.f89043e.a(-1);
            NamedNodeMap attributes = element.getAttributes();
            int length = attributes.getLength();
            for (int i2 = 0; i2 < length; i2++) {
                Attr attr = (Attr) attributes.item(i2);
                if ("http://www.w3.org/2000/xmlns/".equals(attr.getNamespaceURI())) {
                    String localName = attr.getLocalName();
                    String nodeValue = attr.getNodeValue();
                    if (!"xml".equals(localName) || !"http://www.w3.org/XML/1998/namespace".equals(nodeValue)) {
                        nameSpaceSymbTable.a(localName, nodeValue, attr);
                    }
                } else if (!"http://www.w3.org/XML/1998/namespace".equals(attr.getNamespaceURI())) {
                    this.f89043e.a(attr);
                }
            }
        }
    }

    public static String a(String str, String str2) {
        return b(str, str2);
    }

    private static String b(String str, String str2) {
        String strB;
        Object scheme;
        String authority;
        String query;
        String strB2;
        String str3;
        String strB3;
        if (str != null) {
            if (str.endsWith("..")) {
                str = str.concat(RemoteSettings.FORWARD_SLASH_STRING);
            }
            URI uri = new URI(str);
            scheme = uri.getScheme();
            authority = uri.getAuthority();
            strB = uri.getPath();
            query = uri.getQuery();
            uri.getFragment();
        } else {
            strB = "";
            scheme = null;
            authority = null;
            query = null;
        }
        URI uri2 = new URI(str2);
        String scheme2 = uri2.getScheme();
        String authority2 = uri2.getAuthority();
        String path = uri2.getPath();
        String query2 = uri2.getQuery();
        String str4 = (scheme2 == null || !scheme2.equals(scheme)) ? scheme2 : null;
        if (str4 != null) {
            strB3 = b(path);
            str3 = str4;
        } else {
            if (authority2 != null) {
                strB2 = b(path);
                authority = authority2;
            } else {
                if (path.length() == 0) {
                    if (query2 != null) {
                    }
                    strB2 = strB;
                    query2 = query;
                } else {
                    if (!path.startsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
                        if (authority == null || strB.length() != 0) {
                            int iLastIndexOf = strB.lastIndexOf(47);
                            if (iLastIndexOf != -1) {
                                path = strB.substring(0, iLastIndexOf + 1).concat(path);
                            }
                        } else {
                            path = RemoteSettings.FORWARD_SLASH_STRING.concat(path);
                        }
                    }
                    strB = b(path);
                }
                query = query2;
                strB2 = strB;
                query2 = query;
            }
            str3 = scheme;
            strB3 = strB2;
            authority2 = authority;
        }
        return new URI(str3, authority2, strB3, query2, null).toString();
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    @Override // org.apache.xml.security.c14n.implementations.CanonicalizerBase
    public Iterator b(Element element, NameSpaceSymbTable nameSpaceSymbTable) throws CanonicalizationException {
        int length;
        NamedNodeMap attributes;
        Node nodeB;
        this.f89043e.a(nameSpaceSymbTable.f());
        boolean z = a(element, nameSpaceSymbTable.f()) == 1;
        Node nodeB2 = null;
        if (element.hasAttributes()) {
            attributes = element.getAttributes();
            length = attributes.getLength();
        } else {
            length = 0;
            attributes = null;
        }
        SortedSet sortedSet = this.f89042c;
        sortedSet.clear();
        for (int i2 = 0; i2 < length; i2++) {
            Attr attr = (Attr) attributes.item(i2);
            String namespaceURI = attr.getNamespaceURI();
            if ("http://www.w3.org/2000/xmlns/".equals(namespaceURI)) {
                String localName = attr.getLocalName();
                String value = attr.getValue();
                if (!"xml".equals(localName) || !"http://www.w3.org/XML/1998/namespace".equals(value)) {
                    if (c(attr)) {
                        if ((z || !nameSpaceSymbTable.e(localName)) && (nodeB = nameSpaceSymbTable.b(localName, value, attr)) != null) {
                            sortedSet.add(nodeB);
                            if (C14nHelper.a(attr)) {
                                throw new CanonicalizationException("c14n.Canonicalizer.RelativeNamespace", new Object[]{element.getTagName(), localName, attr.getNodeValue()});
                            }
                        }
                    } else if (!z || "xmlns".equals(localName)) {
                        nameSpaceSymbTable.a(localName, value, attr);
                    } else {
                        nameSpaceSymbTable.c(localName);
                    }
                }
            } else if ("http://www.w3.org/XML/1998/namespace".equals(namespaceURI)) {
                if (!attr.getLocalName().equals("id")) {
                    this.f89043e.a(attr);
                } else if (z) {
                    sortedSet.add(attr);
                }
            } else if (z) {
                sortedSet.add(attr);
            }
        }
        if (z) {
            Node attributeNodeNS = element.getAttributeNodeNS("http://www.w3.org/2000/xmlns/", "xmlns");
            if (attributeNodeNS == null) {
                nodeB2 = nameSpaceSymbTable.a("xmlns");
            } else if (!c(attributeNodeNS)) {
                nodeB2 = nameSpaceSymbTable.b("xmlns", "", CanonicalizerBase.f89063i);
            }
            if (nodeB2 != null) {
                sortedSet.add(nodeB2);
            }
            this.f89043e.a(sortedSet);
            nameSpaceSymbTable.a(sortedSet);
        }
        return sortedSet.iterator();
    }

    private static void a(String str, String str2, String str3) {
        Log log;
        StringBuffer stringBuffer;
        if (f89040d.isDebugEnabled()) {
            Log log2 = f89040d;
            StringBuffer stringBuffer2 = new StringBuffer(" ");
            stringBuffer2.append(str);
            stringBuffer2.append(":   ");
            stringBuffer2.append(str2);
            log2.debug(stringBuffer2.toString());
            if (str2.length() == 0) {
                log = f89040d;
                stringBuffer = new StringBuffer("\t\t\t\t");
            } else {
                log = f89040d;
                stringBuffer = new StringBuffer("\t\t\t");
            }
            stringBuffer.append(str3);
            log.debug(stringBuffer.toString());
        }
    }

    @Override // org.apache.xml.security.c14n.implementations.CanonicalizerBase
    public void a(XMLSignatureInput xMLSignatureInput) {
        if (xMLSignatureInput.a()) {
            XMLUtils.a(xMLSignatureInput.m() != null ? XMLUtils.b(xMLSignatureInput.m()) : XMLUtils.a(xMLSignatureInput.b()));
        }
    }

    @Override // org.apache.xml.security.c14n.CanonicalizerSpi
    public byte[] a(Node node, String str) throws CanonicalizationException {
        throw new CanonicalizationException("c14n.Canonicalizer.UnsupportedOperation");
    }
}
