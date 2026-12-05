package org.apache.xml.security.algorithms;

import in.swiggy.android.dagger.j4;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.exceptions.AlgorithmAlreadyRegisteredException;
import org.apache.xml.security.signature.XMLSignatureException;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes8.dex */
public class SignatureAlgorithm extends Algorithm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89015a;
    static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static HashMap f89016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static ThreadLocal f89017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static ThreadLocal f89018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static ThreadLocal f89019f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static ThreadLocal f89020g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static Class f89021i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected SignatureAlgorithmSpi f89022h;
    private String q;

    static {
        Class clsB = f89021i;
        if (clsB == null) {
            clsB = b("org.apache.xml.security.algorithms.SignatureAlgorithm");
            f89021i = clsB;
        }
        f89015a = LogFactory.getLog(clsB.getName());
        b = false;
        f89016c = null;
        f89017d = new ThreadLocal() { // from class: org.apache.xml.security.algorithms.SignatureAlgorithm.1
            @Override // java.lang.ThreadLocal
            public Object initialValue() {
                return new HashMap();
            }
        };
        f89018e = new ThreadLocal() { // from class: org.apache.xml.security.algorithms.SignatureAlgorithm.2
            @Override // java.lang.ThreadLocal
            public Object initialValue() {
                return new HashMap();
            }
        };
        f89019f = new ThreadLocal() { // from class: org.apache.xml.security.algorithms.SignatureAlgorithm.3
            @Override // java.lang.ThreadLocal
            public Object initialValue() {
                return new HashMap();
            }
        };
        f89020g = new ThreadLocal() { // from class: org.apache.xml.security.algorithms.SignatureAlgorithm.4
            @Override // java.lang.ThreadLocal
            public Object initialValue() {
                return new HashMap();
            }
        };
    }

    public SignatureAlgorithm(Element element, String str) {
        super(element, str);
        this.f89022h = null;
        this.q = g();
    }

    public static void a(String str, String str2) throws AlgorithmAlreadyRegisteredException, XMLSignatureException {
        if (f89015a.isDebugEnabled()) {
            Log log = f89015a;
            StringBuffer stringBuffer = new StringBuffer("Try to register ");
            stringBuffer.append(str);
            stringBuffer.append(" ");
            stringBuffer.append(str2);
            log.debug(stringBuffer.toString());
        }
        Class clsG = g(str);
        if (clsG != null) {
            String name = clsG.getName();
            if (name.length() != 0) {
                throw new AlgorithmAlreadyRegisteredException("algorithm.alreadyRegistered", new Object[]{str, name});
            }
        }
        try {
            f89016c.put(str, Class.forName(str2));
        } catch (ClassNotFoundException e2) {
            throw new XMLSignatureException("algorithms.NoSuchAlgorithm", new Object[]{str, e2.getMessage()}, e2);
        } catch (NullPointerException e3) {
            throw new XMLSignatureException("algorithms.NoSuchAlgorithm", new Object[]{str, e3.getMessage()}, e3);
        }
    }

    private static SignatureAlgorithmSpi d(String str) throws XMLSignatureException {
        SignatureAlgorithmSpi signatureAlgorithmSpi = (SignatureAlgorithmSpi) ((Map) f89017d.get()).get(str);
        if (signatureAlgorithmSpi != null) {
            signatureAlgorithmSpi.c();
            return signatureAlgorithmSpi;
        }
        SignatureAlgorithmSpi signatureAlgorithmSpiF = f(str);
        ((Map) f89017d.get()).put(str, signatureAlgorithmSpiF);
        return signatureAlgorithmSpiF;
    }

    private static SignatureAlgorithmSpi e(String str) throws XMLSignatureException {
        SignatureAlgorithmSpi signatureAlgorithmSpi = (SignatureAlgorithmSpi) ((Map) f89018e.get()).get(str);
        if (signatureAlgorithmSpi != null) {
            signatureAlgorithmSpi.c();
            return signatureAlgorithmSpi;
        }
        SignatureAlgorithmSpi signatureAlgorithmSpiF = f(str);
        ((Map) f89018e.get()).put(str, signatureAlgorithmSpiF);
        return signatureAlgorithmSpiF;
    }

    private static SignatureAlgorithmSpi f(String str) throws XMLSignatureException {
        try {
            Class clsG = g(str);
            if (f89015a.isDebugEnabled()) {
                Log log = f89015a;
                StringBuffer stringBuffer = new StringBuffer("Create URI \"");
                stringBuffer.append(str);
                stringBuffer.append("\" class \"");
                stringBuffer.append(clsG);
                stringBuffer.append("\"");
                log.debug(stringBuffer.toString());
            }
            return (SignatureAlgorithmSpi) clsG.newInstance();
        } catch (IllegalAccessException e2) {
            throw new XMLSignatureException("algorithms.NoSuchAlgorithm", new Object[]{str, e2.getMessage()}, e2);
        } catch (InstantiationException e3) {
            throw new XMLSignatureException("algorithms.NoSuchAlgorithm", new Object[]{str, e3.getMessage()}, e3);
        } catch (NullPointerException e4) {
            throw new XMLSignatureException("algorithms.NoSuchAlgorithm", new Object[]{str, e4.getMessage()}, e4);
        }
    }

    private static Class g(String str) {
        HashMap map = f89016c;
        if (map == null) {
            return null;
        }
        return (Class) map.get(str);
    }

    public static void h() throws Throwable {
        if (f89015a == null) {
            Class clsB = f89021i;
            if (clsB == null) {
                clsB = b("org.apache.xml.security.algorithms.SignatureAlgorithm");
                f89021i = clsB;
            }
            f89015a = LogFactory.getLog(clsB.getName());
        }
        f89015a.debug("Init() called");
        if (b) {
            return;
        }
        f89016c = new HashMap(10);
        b = true;
    }

    public String b() {
        try {
            return e(this.q).a();
        } catch (XMLSignatureException unused) {
            return null;
        }
    }

    public String c() {
        try {
            return e(this.q).b();
        } catch (XMLSignatureException unused) {
            return null;
        }
    }

    public static Class b(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    public void a(byte b2) {
        this.f89022h.a(b2);
    }

    @Override // org.apache.xml.security.utils.SignatureElementProxy, org.apache.xml.security.utils.ElementProxy
    public String d() {
        return "http://www.w3.org/2000/09/xmldsig#";
    }

    @Override // org.apache.xml.security.utils.ElementProxy
    public String e() {
        return "SignatureMethod";
    }

    public void f() {
        ((Map) f89020g.get()).clear();
        ((Map) f89018e.get()).clear();
    }

    public final String g() {
        return this.f89205k.getAttributeNS(null, "Algorithm");
    }

    public void a(Key key) {
        a(false);
        Map map = (Map) f89020g.get();
        if (map.get(this.q) == key) {
            return;
        }
        map.put(this.q, key);
        this.f89022h.a(key);
    }

    private void a(boolean z) {
        String str = this.q;
        SignatureAlgorithmSpi signatureAlgorithmSpiD = z ? d(str) : e(str);
        this.f89022h = signatureAlgorithmSpiD;
        signatureAlgorithmSpiD.a(this.f89205k);
    }

    public boolean b(byte[] bArr) {
        return this.f89022h.b(bArr);
    }

    public void a(byte[] bArr) {
        this.f89022h.a(bArr);
    }

    public void a(byte[] bArr, int i2, int i3) {
        this.f89022h.a(bArr, i2, i3);
    }
}
