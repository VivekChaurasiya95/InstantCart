package org.apache.xml.security.keys.keyresolver.implementations;

import in.swiggy.android.dagger.j4;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.keys.keyresolver.KeyResolverSpi;

/* JADX INFO: loaded from: classes8.dex */
public class EncryptedKeyResolver extends KeyResolverSpi {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static Log f89100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Class f89101d;

    static {
        Class clsA = f89101d;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.keys.keyresolver.implementations.RSAKeyValueResolver");
            f89101d = clsA;
        }
        f89100c = LogFactory.getLog(clsA.getName());
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }
}
