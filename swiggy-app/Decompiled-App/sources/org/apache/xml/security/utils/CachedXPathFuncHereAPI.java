package org.apache.xml.security.utils;

import in.swiggy.android.dagger.j4;
import java.lang.reflect.Method;
import javax.xml.transform.ErrorListener;
import javax.xml.transform.SourceLocator;
import javax.xml.transform.TransformerException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.dtm.DTMManager;
import org.apache.xml.security.transforms.implementations.FuncHere;
import org.apache.xml.security.transforms.implementations.FuncHereContext;
import org.apache.xml.utils.PrefixResolver;
import org.apache.xml.utils.PrefixResolverDefault;
import org.apache.xpath.CachedXPathAPI;
import org.apache.xpath.XPath;
import org.apache.xpath.XPathContext;
import org.apache.xpath.compiler.FunctionTable;
import org.apache.xpath.objects.XObject;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Text;

/* JADX INFO: loaded from: classes8.dex */
public class CachedXPathFuncHereAPI {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89189a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static FunctionTable f89190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static Class f89191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static Class f89192i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static Class f89193j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static Class f89194k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static Class f89195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static Class f89196m;
    static Class n;
    static Class o;
    static Class p;
    static Class q;
    FuncHereContext b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    DTMManager f89197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    XPathContext f89198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f89199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    XPath f89200f;

    static {
        Class clsA = f89191h;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.utils.CachedXPathFuncHereAPI");
            f89191h = clsA;
        }
        f89189a = LogFactory.getLog(clsA.getName());
        f89190g = null;
        a();
    }

    public CachedXPathFuncHereAPI(CachedXPathAPI cachedXPathAPI) {
        this.b = null;
        this.f89197c = null;
        this.f89198d = null;
        this.f89199e = null;
        this.f89200f = null;
        this.f89197c = cachedXPathAPI.getXPathContext().getDTMManager();
        this.f89198d = cachedXPathAPI.getXPathContext();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    private static void a() throws Throwable {
        StringBuffer stringBuffer;
        Class clsA;
        f89189a.info("Registering Here function");
        boolean z = true;
        boolean z2 = false;
        try {
            Class clsA2 = f89192i;
            if (clsA2 == null) {
                clsA2 = a("java.lang.String");
                f89192i = clsA2;
            }
            Class clsA3 = o;
            if (clsA3 == null) {
                clsA3 = a("org.apache.xpath.Expression");
                o = clsA3;
            }
            Class<?>[] clsArr = {clsA2, clsA3};
            Class clsA4 = f89196m;
            if (clsA4 == null) {
                clsA4 = a("org.apache.xpath.compiler.FunctionTable");
                f89196m = clsA4;
            }
            Method method = clsA4.getMethod("installFunction", clsArr);
            if ((method.getModifiers() & 8) != 0) {
                method.invoke(null, "here", new FuncHere());
                z2 = true;
            }
        } catch (Throwable th) {
            f89189a.debug("Error installing function using the static installFunction method", th);
        }
        if (z2) {
            z = z2;
        } else {
            try {
                f89190g = new FunctionTable();
                Class clsA5 = f89192i;
                if (clsA5 == null) {
                    clsA5 = a("java.lang.String");
                    f89192i = clsA5;
                }
                Class clsA6 = p;
                if (clsA6 == null) {
                    clsA6 = a("java.lang.Class");
                    p = clsA6;
                }
                Class<?>[] clsArr2 = {clsA5, clsA6};
                Class clsA7 = f89196m;
                if (clsA7 == null) {
                    clsA7 = a("org.apache.xpath.compiler.FunctionTable");
                    f89196m = clsA7;
                }
                Method method2 = clsA7.getMethod("installFunction", clsArr2);
                Class clsA8 = q;
                if (clsA8 == null) {
                    clsA8 = a("org.apache.xml.security.transforms.implementations.FuncHere");
                    q = clsA8;
                }
                method2.invoke(f89190g, "here", clsA8);
            } catch (Throwable th2) {
                f89189a.debug("Error installing function using the static installFunction method", th2);
                z = z2;
            }
        }
        if (f89189a.isDebugEnabled()) {
            Log log = f89189a;
            if (z) {
                stringBuffer = new StringBuffer("Registered class ");
                clsA = q;
                if (clsA == null) {
                    clsA = a("org.apache.xml.security.transforms.implementations.FuncHere");
                    q = clsA;
                }
            } else {
                stringBuffer = new StringBuffer("Unable to register class ");
                clsA = q;
                if (clsA == null) {
                    clsA = a("org.apache.xml.security.transforms.implementations.FuncHere");
                    q = clsA;
                }
            }
            stringBuffer.append(clsA.getName());
            stringBuffer.append(" for XPath function 'here()' function in internal table");
            log.debug(stringBuffer.toString());
        }
    }

    public XObject b(Node node, Node node2, String str, Node node3) {
        if (this.b == null) {
            this.b = new FuncHereContext(node2, this.f89197c);
        }
        if (node3.getNodeType() == 9) {
            node3 = ((Document) node3).getDocumentElement();
        }
        PrefixResolverDefault prefixResolverDefault = new PrefixResolverDefault(node3);
        if (str != this.f89199e) {
            if (str.indexOf("here()") > 0) {
                this.f89198d.reset();
                this.f89197c = this.f89198d.getDTMManager();
            }
            this.f89200f = a(str, prefixResolverDefault);
            this.f89199e = str;
        }
        return this.f89200f.execute(this.b, this.b.getDTMHandleFromNode(node), prefixResolverDefault);
    }

    private CachedXPathFuncHereAPI() {
        this.b = null;
        this.f89197c = null;
        this.f89198d = null;
        this.f89199e = null;
        this.f89200f = null;
    }

    public static String a(Node node) {
        Node node2;
        if (node.getNodeType() != 3) {
            if (node.getNodeType() == 2) {
                node2 = (Attr) node;
            } else {
                if (node.getNodeType() != 7) {
                    return null;
                }
                node2 = (ProcessingInstruction) node;
            }
            return node2.getNodeValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Node firstChild = node.getParentNode().getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            if (firstChild.getNodeType() == 3) {
                stringBuffer.append(((Text) firstChild).getData());
            }
        }
        return stringBuffer.toString();
    }

    private XPath a(String str, PrefixResolver prefixResolver) throws Throwable {
        XPath xPath;
        Class clsA = f89192i;
        if (clsA == null) {
            clsA = a("java.lang.String");
            f89192i = clsA;
        }
        Class cls = clsA;
        Class clsA2 = f89193j;
        if (clsA2 == null) {
            clsA2 = a("javax.xml.transform.SourceLocator");
            f89193j = clsA2;
        }
        Class cls2 = clsA2;
        Class clsA3 = f89194k;
        if (clsA3 == null) {
            clsA3 = a("org.apache.xml.utils.PrefixResolver");
            f89194k = clsA3;
        }
        Class cls3 = clsA3;
        Class clsA4 = f89195l;
        if (clsA4 == null) {
            clsA4 = a("javax.xml.transform.ErrorListener");
            f89195l = clsA4;
        }
        Class cls4 = clsA4;
        Class clsA5 = f89196m;
        if (clsA5 == null) {
            clsA5 = a("org.apache.xpath.compiler.FunctionTable");
            f89196m = clsA5;
        }
        Class<?>[] clsArr = {cls, cls2, cls3, Integer.TYPE, cls4, clsA5};
        Object[] objArr = {str, null, prefixResolver, new Integer(0), null, f89190g};
        try {
            Class clsA6 = n;
            if (clsA6 == null) {
                clsA6 = a("org.apache.xpath.XPath");
                n = clsA6;
            }
            xPath = (XPath) clsA6.getConstructor(clsArr).newInstance(objArr);
        } catch (Throwable unused) {
            xPath = null;
        }
        return xPath == null ? new XPath(str, (SourceLocator) null, prefixResolver, 0, (ErrorListener) null) : xPath;
    }

    public XObject a(Node node, Node node2, String str, PrefixResolver prefixResolver) throws TransformerException {
        if (str != this.f89199e) {
            if (str.indexOf("here()") > 0) {
                this.f89198d.reset();
                this.f89197c = this.f89198d.getDTMManager();
            }
            try {
                this.f89200f = a(str, prefixResolver);
                this.f89199e = str;
            } catch (TransformerException e2) {
                Throwable cause = e2.getCause();
                if (!(cause instanceof ClassNotFoundException) || cause.getMessage().indexOf("FuncHere") <= 0) {
                    throw e2;
                }
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(I18n.a("endorsed.jdk1.4.0"));
                stringBuffer.append(e2);
                throw new RuntimeException(stringBuffer.toString());
            }
        }
        if (this.b == null) {
            this.b = new FuncHereContext(node2, this.f89197c);
        }
        return this.f89200f.execute(this.b, this.b.getDTMHandleFromNode(node), prefixResolver);
    }

    public NodeList a(Node node, Node node2, String str, Node node3) {
        return b(node, node2, str, node3).nodelist();
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }
}
