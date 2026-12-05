package org.apache.xml.security.c14n.implementations;

import androidx.camera.camera2.internal.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import org.apache.xml.security.c14n.CanonicalizationException;
import org.apache.xml.security.c14n.helper.C14nHelper;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public abstract class Canonicalizer20010315 extends CanonicalizerBase {
    boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final SortedSet f89049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    XmlAttrStack f89050d;

    public static class XmlAttrStack {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        XmlsStackElement f89052c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f89051a = 0;
        int b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        List f89053d = new ArrayList();

        public static class XmlsStackElement {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f89054a;
            boolean b = false;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            List f89055c = new ArrayList();
        }

        public void a(Collection collection) {
            int size = this.f89053d.size() - 1;
            if (this.f89052c == null) {
                XmlsStackElement xmlsStackElement = new XmlsStackElement();
                this.f89052c = xmlsStackElement;
                int i2 = this.f89051a;
                xmlsStackElement.f89054a = i2;
                this.b = i2;
                this.f89053d.add(xmlsStackElement);
            }
            if (size != -1) {
                XmlsStackElement xmlsStackElement2 = (XmlsStackElement) this.f89053d.get(size);
                if (!xmlsStackElement2.b || xmlsStackElement2.f89054a + 1 != this.f89051a) {
                    HashMap map = new HashMap();
                    while (size >= 0) {
                        for (Attr attr : ((XmlsStackElement) this.f89053d.get(size)).f89055c) {
                            if (!map.containsKey(attr.getName())) {
                                map.put(attr.getName(), attr);
                            }
                        }
                        size--;
                    }
                    this.f89052c.b = true;
                    collection.addAll(map.values());
                    return;
                }
            }
            collection.addAll(this.f89052c.f89055c);
            this.f89052c.b = true;
        }

        public void a(int i2) {
            this.f89051a = i2;
            if (i2 == -1) {
                return;
            }
            this.f89052c = null;
            while (this.b >= this.f89051a) {
                List list = this.f89053d;
                list.remove(list.size() - 1);
                if (this.f89053d.size() == 0) {
                    this.b = 0;
                    return;
                }
                this.b = ((XmlsStackElement) l.h(1, this.f89053d)).f89054a;
            }
        }

        public void a(Attr attr) {
            if (this.f89052c == null) {
                XmlsStackElement xmlsStackElement = new XmlsStackElement();
                this.f89052c = xmlsStackElement;
                xmlsStackElement.f89054a = this.f89051a;
                this.f89053d.add(xmlsStackElement);
                this.b = this.f89051a;
            }
            this.f89052c.f89055c.add(attr);
        }
    }

    public Canonicalizer20010315(boolean z) {
        super(z);
        this.b = true;
        this.f89049c = new TreeSet(CanonicalizerBase.f89061g);
        this.f89050d = new XmlAttrStack();
    }

    @Override // org.apache.xml.security.c14n.implementations.CanonicalizerBase
    public Iterator a(Element element, NameSpaceSymbTable nameSpaceSymbTable) throws CanonicalizationException {
        Node nodeB;
        if (!element.hasAttributes() && !this.b) {
            return null;
        }
        SortedSet sortedSet = this.f89049c;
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
            this.f89050d.a(sortedSet);
            this.b = false;
        }
        return sortedSet.iterator();
    }

    @Override // org.apache.xml.security.c14n.implementations.CanonicalizerBase
    public Iterator b(Element element, NameSpaceSymbTable nameSpaceSymbTable) throws CanonicalizationException {
        int length;
        NamedNodeMap attributes;
        Node nodeB;
        this.f89050d.a(nameSpaceSymbTable.f());
        boolean z = a(element, nameSpaceSymbTable.f()) == 1;
        Node nodeB2 = null;
        if (element.hasAttributes()) {
            attributes = element.getAttributes();
            length = attributes.getLength();
        } else {
            length = 0;
            attributes = null;
        }
        SortedSet sortedSet = this.f89049c;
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
                this.f89050d.a(attr);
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
            this.f89050d.a(sortedSet);
            nameSpaceSymbTable.a(sortedSet);
        }
        return sortedSet.iterator();
    }

    @Override // org.apache.xml.security.c14n.implementations.CanonicalizerBase
    public void c(Element element, NameSpaceSymbTable nameSpaceSymbTable) {
        if (element.hasAttributes()) {
            this.f89050d.a(-1);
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
                } else if ("http://www.w3.org/XML/1998/namespace".equals(attr.getNamespaceURI())) {
                    this.f89050d.a(attr);
                }
            }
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
