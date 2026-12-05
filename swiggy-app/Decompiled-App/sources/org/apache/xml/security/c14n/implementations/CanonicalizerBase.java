package org.apache.xml.security.c14n.implementations;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.apache.xml.security.c14n.CanonicalizationException;
import org.apache.xml.security.c14n.CanonicalizerSpi;
import org.apache.xml.security.c14n.helper.AttrCompare;
import org.apache.xml.security.signature.NodeFilter;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.utils.UnsyncByteArrayOutputStream;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Attr;
import org.w3c.dom.Comment;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.ProcessingInstruction;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class CanonicalizerBase extends CanonicalizerSpi {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final Attr f89063i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    List f89064j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f89065k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Set f89066l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    Node f89067m = null;
    OutputStream n = new UnsyncByteArrayOutputStream();
    private static final byte[] b = {63, 62};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f89057c = {60, 63};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f89058d = {45, 45, 62};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f89059e = {60, 33, 45, 45};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f89060f = {38, 35, 120, 65, 59};
    private static final byte[] o = {38, 35, 120, 57, 59};
    private static final byte[] p = {38, 113, 117, 111, 116, 59};
    private static final byte[] q = {38, 35, 120, 68, 59};
    private static final byte[] r = {38, 103, 116, 59};
    private static final byte[] s = {38, 108, 116, 59};
    private static final byte[] t = {60, 47};
    private static final byte[] u = {38, 97, 109, 112, 59};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final AttrCompare f89061g = new AttrCompare();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final byte[] f89062h = {61, 34};

    static {
        try {
            Attr attrCreateAttributeNS = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument().createAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns");
            f89063i = attrCreateAttributeNS;
            attrCreateAttributeNS.setValue("");
        } catch (Exception e2) {
            StringBuffer stringBuffer = new StringBuffer("Unable to create nullNode");
            stringBuffer.append(e2);
            throw new RuntimeException(stringBuffer.toString());
        }
    }

    public CanonicalizerBase(boolean z) {
        this.f89065k = z;
    }

    public abstract Iterator a(Element element, NameSpaceSymbTable nameSpaceSymbTable);

    public abstract void a(XMLSignatureInput xMLSignatureInput);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:32:0x00ab
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void a(org.w3c.dom.Node r17, org.apache.xml.security.c14n.implementations.NameSpaceSymbTable r18, org.w3c.dom.Node r19, int r20) throws org.apache.xml.security.c14n.CanonicalizationException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.security.c14n.implementations.CanonicalizerBase.a(org.w3c.dom.Node, org.apache.xml.security.c14n.implementations.NameSpaceSymbTable, org.w3c.dom.Node, int):void");
    }

    public abstract Iterator b(Element element, NameSpaceSymbTable nameSpaceSymbTable);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:62:0x0111
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void b(org.w3c.dom.Node r17, org.w3c.dom.Node r18) throws org.apache.xml.security.c14n.CanonicalizationException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.security.c14n.implementations.CanonicalizerBase.b(org.w3c.dom.Node, org.w3c.dom.Node):void");
    }

    public void c(Element element, NameSpaceSymbTable nameSpaceSymbTable) {
        if (element.hasAttributes()) {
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
                }
            }
        }
    }

    public final void d(Element element, NameSpaceSymbTable nameSpaceSymbTable) {
        ArrayList arrayList = new ArrayList(10);
        Node parentNode = element.getParentNode();
        if (parentNode == null || 1 != parentNode.getNodeType()) {
            return;
        }
        do {
            Element element2 = (Element) parentNode;
            arrayList.add(element2);
            parentNode = element2.getParentNode();
            if (parentNode == null) {
                break;
            }
        } while (1 == parentNode.getNodeType());
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (listIterator.hasPrevious()) {
            c((Element) listIterator.previous(), nameSpaceSymbTable);
        }
        Attr attrB = nameSpaceSymbTable.b("xmlns");
        if (attrB == null || !"".equals(attrB.getValue())) {
            return;
        }
        nameSpaceSymbTable.b("xmlns", "", f89063i);
    }

    private byte[] d(Node node) throws CanonicalizationException {
        try {
            b(node, node);
            this.n.close();
            OutputStream outputStream = this.n;
            if (outputStream instanceof ByteArrayOutputStream) {
                byte[] byteArray = ((ByteArrayOutputStream) outputStream).toByteArray();
                if (!this.f89039a) {
                    return byteArray;
                }
                ((ByteArrayOutputStream) this.n).reset();
                return byteArray;
            }
            if (!(outputStream instanceof UnsyncByteArrayOutputStream)) {
                return null;
            }
            byte[] bArrA = ((UnsyncByteArrayOutputStream) outputStream).a();
            if (this.f89039a) {
                ((UnsyncByteArrayOutputStream) this.n).b();
            }
            return bArrA;
        } catch (UnsupportedEncodingException e2) {
            throw new CanonicalizationException("empty", e2);
        } catch (IOException e3) {
            throw new CanonicalizationException("empty", e3);
        }
    }

    @Override // org.apache.xml.security.c14n.CanonicalizerSpi
    public void a(OutputStream outputStream) {
        this.n = outputStream;
    }

    public int b(Node node) {
        List list = this.f89064j;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iA = ((NodeFilter) it.next()).a(node);
                if (iA != 1) {
                    return iA;
                }
            }
        }
        Set set = this.f89066l;
        return (set == null || set.contains(node)) ? 1 : 0;
    }

    public boolean c(Node node) {
        List list = this.f89064j;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((NodeFilter) it.next()).a(node) != 1) {
                    return false;
                }
            }
        }
        Set set = this.f89066l;
        return set == null || set.contains(node);
    }

    public static final void a(String str, OutputStream outputStream) throws IOException {
        byte[] bArr;
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\r') {
                bArr = q;
            } else if (cCharAt == '&') {
                bArr = u;
            } else if (cCharAt != '<') {
                if (cCharAt == '>') {
                    bArr = r;
                } else if (cCharAt < 128) {
                    outputStream.write(cCharAt);
                } else {
                    UtfHelpper.a(cCharAt, outputStream);
                }
            } else {
                bArr = s;
            }
            outputStream.write(bArr);
        }
    }

    public byte[] b(XMLSignatureInput xMLSignatureInput) throws CanonicalizationException {
        try {
            if (xMLSignatureInput.n()) {
                this.f89065k = false;
            }
            if (xMLSignatureInput.h()) {
                return a(xMLSignatureInput.e());
            }
            if (xMLSignatureInput.g()) {
                return a(xMLSignatureInput.m(), xMLSignatureInput.l());
            }
            if (!xMLSignatureInput.f()) {
                return null;
            }
            this.f89064j = xMLSignatureInput.p();
            a(xMLSignatureInput);
            return xMLSignatureInput.m() != null ? d(xMLSignatureInput.m()) : a(xMLSignatureInput.b());
        } catch (IOException e2) {
            throw new CanonicalizationException("empty", e2);
        } catch (ParserConfigurationException e3) {
            throw new CanonicalizationException("empty", e3);
        } catch (CanonicalizationException e4) {
            throw new CanonicalizationException("empty", e4);
        } catch (SAXException e5) {
            throw new CanonicalizationException("empty", e5);
        }
    }

    public static final void a(String str, String str2, OutputStream outputStream, Map map) throws IOException {
        byte[] bArr;
        outputStream.write(32);
        UtfHelpper.a(str, outputStream, map);
        outputStream.write(f89062h);
        int length = str2.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char cCharAt = str2.charAt(i2);
            if (cCharAt == '\t') {
                bArr = o;
            } else if (cCharAt == '\n') {
                bArr = f89060f;
            } else if (cCharAt == '\r') {
                bArr = q;
            } else if (cCharAt == '\"') {
                bArr = p;
            } else if (cCharAt != '&') {
                if (cCharAt == '<') {
                    bArr = s;
                } else if (cCharAt < 128) {
                    outputStream.write(cCharAt);
                } else {
                    UtfHelpper.a(cCharAt, outputStream);
                }
                i2 = i3;
            } else {
                bArr = u;
            }
            outputStream.write(bArr);
            i2 = i3;
        }
        outputStream.write(34);
    }

    public static final void a(Comment comment, OutputStream outputStream, int i2) throws IOException {
        if (i2 == 1) {
            outputStream.write(10);
        }
        outputStream.write(f89059e);
        String data = comment.getData();
        int length = data.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = data.charAt(i3);
            if (cCharAt == '\r') {
                outputStream.write(q);
            } else if (cCharAt < 128) {
                outputStream.write(cCharAt);
            } else {
                UtfHelpper.a(cCharAt, outputStream);
            }
        }
        outputStream.write(f89058d);
        if (i2 == -1) {
            outputStream.write(10);
        }
    }

    public int a(Node node, int i2) {
        List list = this.f89064j;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iA = ((NodeFilter) it.next()).a(node, i2);
                if (iA != 1) {
                    return iA;
                }
            }
        }
        Set set = this.f89066l;
        return (set == null || set.contains(node)) ? 1 : 0;
    }

    public static final void a(ProcessingInstruction processingInstruction, OutputStream outputStream, int i2) throws IOException {
        if (i2 == 1) {
            outputStream.write(10);
        }
        outputStream.write(f89057c);
        String target = processingInstruction.getTarget();
        int length = target.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = target.charAt(i3);
            if (cCharAt == '\r') {
                outputStream.write(q);
            } else if (cCharAt < 128) {
                outputStream.write(cCharAt);
            } else {
                UtfHelpper.a(cCharAt, outputStream);
            }
        }
        String data = processingInstruction.getData();
        int length2 = data.length();
        if (length2 > 0) {
            outputStream.write(32);
            for (int i4 = 0; i4 < length2; i4++) {
                char cCharAt2 = data.charAt(i4);
                if (cCharAt2 == '\r') {
                    outputStream.write(q);
                } else {
                    UtfHelpper.a(cCharAt2, outputStream);
                }
            }
        }
        outputStream.write(b);
        if (i2 == -1) {
            outputStream.write(10);
        }
    }

    public byte[] a(Set set) {
        this.f89066l = set;
        return d(XMLUtils.a(set));
    }

    @Override // org.apache.xml.security.c14n.CanonicalizerSpi
    public byte[] a(Node node) {
        return a(node, (Node) null);
    }

    public byte[] a(Node node, Node node2) throws CanonicalizationException {
        int i2;
        this.f89067m = node2;
        try {
            NameSpaceSymbTable nameSpaceSymbTable = new NameSpaceSymbTable();
            if (node == null || 1 != node.getNodeType()) {
                i2 = -1;
            } else {
                d((Element) node, nameSpaceSymbTable);
                i2 = 0;
            }
            a(node, nameSpaceSymbTable, node, i2);
            this.n.close();
            OutputStream outputStream = this.n;
            if (outputStream instanceof ByteArrayOutputStream) {
                byte[] byteArray = ((ByteArrayOutputStream) outputStream).toByteArray();
                if (this.f89039a) {
                    ((ByteArrayOutputStream) this.n).reset();
                }
                return byteArray;
            }
            if (!(outputStream instanceof UnsyncByteArrayOutputStream)) {
                return null;
            }
            byte[] bArrA = ((UnsyncByteArrayOutputStream) outputStream).a();
            if (this.f89039a) {
                ((UnsyncByteArrayOutputStream) this.n).b();
            }
            return bArrA;
        } catch (UnsupportedEncodingException e2) {
            throw new CanonicalizationException("empty", e2);
        } catch (IOException e3) {
            throw new CanonicalizationException("empty", e3);
        }
    }
}
