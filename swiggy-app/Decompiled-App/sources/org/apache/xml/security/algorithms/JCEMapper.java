package org.apache.xml.security.algorithms;

import in.swiggy.android.dagger.j4;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes8.dex */
public class JCEMapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89008a;
    static Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map f89009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map f89010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f89011e;

    public static class Algorithm {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f89012a;
        String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f89013c;

        public Algorithm(Element element) {
            this.f89012a = element.getAttribute("AlgorithmClass");
            this.b = element.getAttribute("KeyLength");
            this.f89013c = element.getAttribute("RequiredKey");
        }
    }

    static {
        Class clsB = b;
        if (clsB == null) {
            clsB = b("org.apache.xml.security.algorithms.JCEMapper");
            b = clsB;
        }
        f89008a = LogFactory.getLog(clsB.getName());
        f89011e = null;
    }

    public static String a(String str) {
        if (f89008a.isDebugEnabled()) {
            Log log = f89008a;
            StringBuffer stringBuffer = new StringBuffer("Request for URI ");
            stringBuffer.append(str);
            log.debug(stringBuffer.toString());
        }
        return (String) f89009c.get(str);
    }

    public static void b(Element element) {
        Element[] elementArrA = XMLUtils.a(element.getFirstChild(), "http://www.xmlsecurity.org/NS/#configuration", "Algorithm");
        f89009c = new HashMap(elementArrA.length * 2);
        f89010d = new HashMap(elementArrA.length * 2);
        for (Element element2 : elementArrA) {
            String attribute = element2.getAttribute("URI");
            f89009c.put(attribute, element2.getAttribute("JCEName"));
            f89010d.put(attribute, new Algorithm(element2));
        }
    }

    public static String a() {
        return f89011e;
    }

    public static Class b(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    public static void a(Element element) {
        b((Element) element.getElementsByTagName("Algorithms").item(0));
    }
}
