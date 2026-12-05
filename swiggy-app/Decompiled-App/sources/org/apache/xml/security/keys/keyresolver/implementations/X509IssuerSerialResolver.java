package org.apache.xml.security.keys.keyresolver.implementations;

import in.swiggy.android.dagger.j4;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.keys.keyresolver.KeyResolverSpi;

/* JADX INFO: loaded from: classes8.dex */
public class X509IssuerSerialResolver extends KeyResolverSpi {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static Log f89108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Class f89109d;

    static {
        Class clsA = f89109d;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.keys.keyresolver.implementations.X509IssuerSerialResolver");
            f89109d = clsA;
        }
        f89108c = LogFactory.getLog(clsA.getName());
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }
}
