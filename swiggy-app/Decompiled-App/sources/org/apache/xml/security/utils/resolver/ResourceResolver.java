package org.apache.xml.security.utils.resolver;

import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.w3c.dom.Attr;

/* JADX INFO: loaded from: classes8.dex */
public class ResourceResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89234a;
    static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static List f89235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f89236d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static Class f89237f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ResourceResolverSpi f89238e;

    static {
        Class clsB = f89237f;
        if (clsB == null) {
            clsB = b("org.apache.xml.security.utils.resolver.ResourceResolver");
            f89237f = clsB;
        }
        f89234a = LogFactory.getLog(clsB.getName());
        b = false;
        f89235c = null;
        f89236d = true;
    }

    private ResourceResolver(String str) {
        this.f89238e = null;
        this.f89238e = (ResourceResolverSpi) Class.forName(str).newInstance();
    }

    public static final ResourceResolver a(Attr attr, String str) throws ResourceResolverException {
        int size = f89235c.size();
        for (int i2 = 0; i2 < size; i2++) {
            ResourceResolver resourceResolver = (ResourceResolver) f89235c.get(i2);
            try {
                ResourceResolver resourceResolver2 = (f89236d || resourceResolver.f89238e.a()) ? resourceResolver : new ResourceResolver((ResourceResolverSpi) resourceResolver.f89238e.getClass().newInstance());
                if (f89234a.isDebugEnabled()) {
                    f89234a.debug("check resolvability by class ".concat(resourceResolver.f89238e.getClass().getName()));
                }
                if (resourceResolver != null && resourceResolver2.c(attr, str)) {
                    if (i2 != 0) {
                        List list = (List) ((ArrayList) f89235c).clone();
                        list.remove(i2);
                        list.add(0, resourceResolver);
                        f89235c = list;
                    }
                    return resourceResolver2;
                }
            } catch (IllegalAccessException e2) {
                throw new ResourceResolverException("", e2, attr, str);
            } catch (InstantiationException e3) {
                throw new ResourceResolverException("", e3, attr, str);
            }
        }
        throw new ResourceResolverException("utils.resolver.noClass", new Object[]{attr != null ? attr.getNodeValue() : "null", str}, attr, str);
    }

    public static Class b(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    private boolean c(Attr attr, String str) {
        return this.f89238e.b(attr, str);
    }

    public ResourceResolver(ResourceResolverSpi resourceResolverSpi) {
        this.f89238e = resourceResolverSpi;
    }

    public static final ResourceResolver a(Attr attr, String str, List list) {
        int size;
        if (f89234a.isDebugEnabled()) {
            Log log = f89234a;
            StringBuffer stringBuffer = new StringBuffer("I was asked to create a ResourceResolver and got ");
            stringBuffer.append(list == null ? 0 : list.size());
            log.debug(stringBuffer.toString());
            Log log2 = f89234a;
            StringBuffer stringBuffer2 = new StringBuffer(" extra resolvers to my existing ");
            stringBuffer2.append(f89235c.size());
            stringBuffer2.append(" system-wide resolvers");
            log2.debug(stringBuffer2.toString());
        }
        if (list != null && (size = list.size()) > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                ResourceResolver resourceResolver = (ResourceResolver) list.get(i2);
                if (resourceResolver != null) {
                    String name = resourceResolver.f89238e.getClass().getName();
                    if (f89234a.isDebugEnabled()) {
                        f89234a.debug("check resolvability by class ".concat(name));
                    }
                    if (resourceResolver.c(attr, str)) {
                        return resourceResolver;
                    }
                }
            }
        }
        return a(attr, str);
    }

    public static void a() {
        if (b) {
            return;
        }
        f89235c = new ArrayList(10);
        b = true;
    }

    public static void a(String str) {
        a(str, false);
    }

    private static void a(String str, boolean z) {
        Log log;
        StringBuffer stringBuffer;
        try {
            ResourceResolver resourceResolver = new ResourceResolver(str);
            if (z) {
                f89235c.add(0, resourceResolver);
                f89234a.debug("registered resolver");
            } else {
                f89235c.add(resourceResolver);
            }
            if (resourceResolver.f89238e.a()) {
                return;
            }
            f89236d = false;
        } catch (Exception unused) {
            log = f89234a;
            stringBuffer = new StringBuffer("Error loading resolver ");
            stringBuffer.append(str);
            stringBuffer.append(" disabling it");
            log.warn(stringBuffer.toString());
        } catch (NoClassDefFoundError unused2) {
            log = f89234a;
            stringBuffer = new StringBuffer("Error loading resolver ");
            stringBuffer.append(str);
            stringBuffer.append(" disabling it");
            log.warn(stringBuffer.toString());
        }
    }

    public void a(Map map) {
        this.f89238e.a(map);
    }

    public XMLSignatureInput b(Attr attr, String str) {
        return this.f89238e.a(attr, str);
    }
}
