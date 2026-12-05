package org.apache.xml.security.encryption;

import in.swiggy.android.dagger.j4;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* JADX INFO: loaded from: classes8.dex */
public class XMLCipherInput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Class f89080a;
    private static Log b;

    static {
        Class clsA = f89080a;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.encryption.XMLCipher");
            f89080a = clsA;
        }
        b = LogFactory.getLog(clsA.getName());
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }
}
