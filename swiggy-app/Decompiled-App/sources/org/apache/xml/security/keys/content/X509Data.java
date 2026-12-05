package org.apache.xml.security.keys.content;

import in.swiggy.android.dagger.j4;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.utils.SignatureElementProxy;

/* JADX INFO: loaded from: classes8.dex */
public class X509Data extends SignatureElementProxy implements KeyInfoContent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89090a;
    static Class b;

    static {
        Class clsA = b;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.keys.content.X509Data");
            b = clsA;
        }
        f89090a = LogFactory.getLog(clsA.getName());
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }

    @Override // org.apache.xml.security.utils.ElementProxy
    public String e() {
        return "X509Data";
    }
}
