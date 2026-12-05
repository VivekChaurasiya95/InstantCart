package org.apache.xml.security.signature;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.dagger.j4;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import kotlinx.io.a;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.c14n.CanonicalizationException;
import org.apache.xml.security.c14n.implementations.Canonicalizer11_OmitComments;
import org.apache.xml.security.c14n.implementations.Canonicalizer20010315OmitComments;
import org.apache.xml.security.c14n.implementations.CanonicalizerBase;
import org.apache.xml.security.exceptions.XMLSecurityRuntimeException;
import org.apache.xml.security.utils.IgnoreAllErrorHandler;
import org.apache.xml.security.utils.JavaUtils;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes8.dex */
public class XMLSignatureInput implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89150a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static Class f89151l;
    InputStream b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Set f89152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Node f89153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Node f89154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f89155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f89156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    byte[] f89157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    List f89158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f89159j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    OutputStream f89160k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f89161m;
    private String n;

    static {
        Class clsC = f89151l;
        if (clsC == null) {
            clsC = c("org.apache.xml.security.signature.XMLSignatureInput");
            f89151l = clsC;
        }
        f89150a = LogFactory.getLog(clsC.getName());
    }

    public XMLSignatureInput(InputStream inputStream) {
        this.b = null;
        this.f89152c = null;
        this.f89153d = null;
        this.f89154e = null;
        this.f89155f = false;
        this.f89156g = false;
        this.f89157h = null;
        this.f89161m = null;
        this.n = null;
        this.f89158i = new ArrayList();
        this.f89159j = false;
        this.f89160k = null;
        this.b = inputStream;
    }

    public void a(OutputStream outputStream, boolean z) throws CanonicalizationException, IOException {
        if (outputStream == this.f89160k) {
            return;
        }
        byte[] bArr = this.f89157h;
        if (bArr != null) {
            outputStream.write(bArr);
            return;
        }
        InputStream inputStream = this.b;
        if (inputStream == null) {
            CanonicalizerBase canonicalizer11_OmitComments = z ? new Canonicalizer11_OmitComments() : new Canonicalizer20010315OmitComments();
            canonicalizer11_OmitComments.a(outputStream);
            canonicalizer11_OmitComments.b(this);
            return;
        }
        if (inputStream instanceof FileInputStream) {
            byte[] bArr2 = new byte[4096];
            while (true) {
                int i2 = this.b.read(bArr2);
                if (i2 == -1) {
                    return;
                } else {
                    outputStream.write(bArr2, 0, i2);
                }
            }
        } else {
            InputStream inputStreamO = o();
            byte[] bArr3 = this.f89157h;
            if (bArr3 != null) {
                outputStream.write(bArr3, 0, bArr3.length);
                return;
            }
            inputStreamO.reset();
            byte[] bArr4 = new byte[1024];
            while (true) {
                int i3 = inputStreamO.read(bArr4);
                if (i3 <= 0) {
                    return;
                } else {
                    outputStream.write(bArr4, 0, i3);
                }
            }
        }
    }

    public Set b(boolean z) throws ParserConfigurationException, IOException {
        Node node;
        Set set = this.f89152c;
        if (set != null) {
            return set;
        }
        if (this.b == null && (node = this.f89153d) != null) {
            if (z) {
                XMLUtils.a(XMLUtils.b(node));
            }
            HashSet hashSet = new HashSet();
            this.f89152c = hashSet;
            XMLUtils.a(this.f89153d, hashSet, this.f89154e, this.f89155f);
            return this.f89152c;
        }
        if (!h()) {
            a.s("getNodeSet() called but no input data present");
            return null;
        }
        q();
        HashSet hashSet2 = new HashSet();
        XMLUtils.a(this.f89153d, (Set) hashSet2, (Node) null, false);
        return hashSet2;
    }

    public InputStream c() {
        InputStream inputStream = this.b;
        return inputStream instanceof FileInputStream ? inputStream : o();
    }

    public InputStream d() {
        return this.b;
    }

    public byte[] e() throws CanonicalizationException, IOException {
        byte[] bArr = this.f89157h;
        if (bArr != null) {
            return bArr;
        }
        InputStream inputStreamO = o();
        if (inputStreamO == null) {
            byte[] bArrB = new Canonicalizer20010315OmitComments().b(this);
            this.f89157h = bArrB;
            return bArrB;
        }
        if (this.f89157h == null) {
            inputStreamO.reset();
            this.f89157h = JavaUtils.a(inputStreamO);
        }
        return this.f89157h;
    }

    public boolean f() {
        return (this.b == null && this.f89152c != null) || this.f89156g;
    }

    public boolean g() {
        return this.b == null && this.f89153d != null && this.f89152c == null && !this.f89156g;
    }

    public boolean h() {
        return !(this.b == null && this.f89157h == null) && this.f89152c == null && this.f89153d == null;
    }

    public boolean i() {
        return this.f89160k != null;
    }

    public boolean j() {
        return this.f89157h != null && this.f89152c == null && this.f89153d == null;
    }

    public String k() {
        return this.n;
    }

    public Node l() {
        return this.f89154e;
    }

    public Node m() {
        return this.f89153d;
    }

    public boolean n() {
        return this.f89155f;
    }

    public InputStream o() throws IOException {
        ByteArrayInputStream byteArrayInputStream;
        InputStream inputStream = this.b;
        if (inputStream instanceof ByteArrayInputStream) {
            boolean zMarkSupported = inputStream.markSupported();
            InputStream inputStream2 = this.b;
            if (zMarkSupported) {
                return inputStream2;
            }
            StringBuffer stringBuffer = new StringBuffer("Accepted as Markable but not truly been");
            stringBuffer.append(inputStream2);
            throw new RuntimeException(stringBuffer.toString());
        }
        if (this.f89157h != null) {
            byteArrayInputStream = new ByteArrayInputStream(this.f89157h);
        } else {
            if (inputStream == null) {
                return null;
            }
            if (inputStream.markSupported()) {
                f89150a.info("Mark Suported but not used as reset");
            }
            this.f89157h = JavaUtils.a(this.b);
            this.b.close();
            byteArrayInputStream = new ByteArrayInputStream(this.f89157h);
        }
        this.b = byteArrayInputStream;
        return byteArrayInputStream;
    }

    public List p() {
        return this.f89158i;
    }

    public void q() throws ParserConfigurationException, IOException {
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setValidating(false);
        documentBuilderFactoryNewInstance.setNamespaceAware(true);
        DocumentBuilder documentBuilderNewDocumentBuilder = documentBuilderFactoryNewInstance.newDocumentBuilder();
        try {
            documentBuilderNewDocumentBuilder.setErrorHandler(new IgnoreAllErrorHandler());
            this.f89153d = documentBuilderNewDocumentBuilder.parse(c());
        } catch (SAXException unused) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write("<container>".getBytes());
            byteArrayOutputStream.write(e());
            byteArrayOutputStream.write("</container>".getBytes());
            this.f89153d = documentBuilderNewDocumentBuilder.parse(new ByteArrayInputStream(byteArrayOutputStream.toByteArray())).getDocumentElement().getFirstChild().getFirstChild();
        }
        this.b = null;
        this.f89157h = null;
    }

    public String toString() {
        if (f()) {
            StringBuffer stringBuffer = new StringBuffer("XMLSignatureInput/NodeSet/");
            stringBuffer.append(this.f89152c.size());
            stringBuffer.append(" nodes/");
            stringBuffer.append(k());
            return stringBuffer.toString();
        }
        if (g()) {
            StringBuffer stringBuffer2 = new StringBuffer("XMLSignatureInput/Element/");
            stringBuffer2.append(this.f89153d);
            stringBuffer2.append(" exclude ");
            stringBuffer2.append(this.f89154e);
            stringBuffer2.append(" comments:");
            stringBuffer2.append(this.f89155f);
            stringBuffer2.append(RemoteSettings.FORWARD_SLASH_STRING);
            stringBuffer2.append(k());
            return stringBuffer2.toString();
        }
        try {
            StringBuffer stringBuffer3 = new StringBuffer("XMLSignatureInput/OctetStream/");
            stringBuffer3.append(e().length);
            stringBuffer3.append(" octets/");
            stringBuffer3.append(k());
            return stringBuffer3.toString();
        } catch (IOException unused) {
            StringBuffer stringBuffer4 = new StringBuffer("XMLSignatureInput/OctetStream//");
            stringBuffer4.append(k());
            return stringBuffer4.toString();
        } catch (CanonicalizationException unused2) {
            StringBuffer stringBuffer5 = new StringBuffer("XMLSignatureInput/OctetStream//");
            stringBuffer5.append(k());
            return stringBuffer5.toString();
        }
    }

    public XMLSignatureInput(Node node) {
        this.b = null;
        this.f89152c = null;
        this.f89153d = null;
        this.f89154e = null;
        this.f89155f = false;
        this.f89156g = false;
        this.f89157h = null;
        this.f89161m = null;
        this.n = null;
        this.f89158i = new ArrayList();
        this.f89159j = false;
        this.f89160k = null;
        this.f89153d = node;
    }

    public static Class c(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    public void a(OutputStream outputStream) throws CanonicalizationException, IOException {
        a(outputStream, false);
    }

    public Set b() {
        return b(false);
    }

    public void d(boolean z) {
        this.f89156g = z;
    }

    public XMLSignatureInput(byte[] bArr) {
        this.b = null;
        this.f89152c = null;
        this.f89153d = null;
        this.f89154e = null;
        this.f89155f = false;
        this.f89156g = false;
        this.f89157h = null;
        this.f89161m = null;
        this.n = null;
        this.f89158i = new ArrayList();
        this.f89159j = false;
        this.f89160k = null;
        this.f89157h = bArr;
    }

    public void a(String str) {
        this.f89161m = str;
    }

    public void b(OutputStream outputStream) {
        this.f89160k = outputStream;
    }

    public void a(NodeFilter nodeFilter) {
        if (h()) {
            try {
                q();
            } catch (Exception e2) {
                throw new XMLSecurityRuntimeException("signature.XMLSignatureInput.nodesetReference", e2);
            }
        }
        this.f89158i.add(nodeFilter);
    }

    public void b(String str) {
        this.n = str;
    }

    public void c(boolean z) {
        this.f89155f = z;
    }

    public void a(Node node) {
        this.f89154e = node;
    }

    public void a(boolean z) {
        this.f89159j = z;
    }

    public boolean a() {
        return this.f89159j;
    }
}
