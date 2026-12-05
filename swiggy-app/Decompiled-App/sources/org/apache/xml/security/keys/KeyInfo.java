package org.apache.xml.security.keys;

import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.utils.SignatureElementProxy;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes8.dex */
public class KeyInfo extends SignatureElementProxy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89083a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final List f89084d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static boolean f89085g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static Class f89086h;
    List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    List f89087c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    List f89088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    List f89089f;

    static {
        Class clsA = f89086h;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.keys.KeyInfo");
            f89086h = clsA;
        }
        f89083a = LogFactory.getLog(clsA.getName());
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        f89084d = Collections.unmodifiableList(arrayList);
        f89085g = false;
    }

    public KeyInfo(Element element, String str) {
        super(element, str);
        this.b = null;
        this.f89087c = null;
        this.f89088e = null;
        this.f89089f = f89084d;
    }

    public static void a() throws Throwable {
        if (f89085g) {
            return;
        }
        if (f89083a == null) {
            Class clsA = f89086h;
            if (clsA == null) {
                clsA = a("org.apache.xml.security.keys.KeyInfo");
                f89086h = clsA;
            }
            Log log = LogFactory.getLog(clsA.getName());
            f89083a = log;
            log.error("Had to assign log in the init() function");
        }
        f89085g = true;
    }

    @Override // org.apache.xml.security.utils.ElementProxy
    public String e() {
        return "KeyInfo";
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }
}
