package org.apache.xml.security.utils.resolver;

import in.swiggy.android.dagger.j4;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.w3c.dom.Attr;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ResourceResolverSpi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89241a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static Class f89242c;
    protected Map b = null;

    static {
        Class clsB = f89242c;
        if (clsB == null) {
            clsB = b("org.apache.xml.security.utils.resolver.ResourceResolverSpi");
            f89242c = clsB;
        }
        f89241a = LogFactory.getLog(clsB.getName());
    }

    public static Class b(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    public abstract XMLSignatureInput a(Attr attr, String str);

    public void a(Map map) {
        if (map != null) {
            if (this.b == null) {
                this.b = new HashMap();
            }
            this.b.putAll(map);
        }
    }

    public abstract boolean b(Attr attr, String str);

    public String a(String str) {
        Map map = this.b;
        if (map == null) {
            return null;
        }
        return (String) map.get(str);
    }

    public boolean a() {
        return false;
    }
}
