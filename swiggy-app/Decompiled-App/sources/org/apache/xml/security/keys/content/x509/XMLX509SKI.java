package org.apache.xml.security.keys.content.x509;

import in.swiggy.android.dagger.j4;
import java.util.Arrays;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.utils.SignatureElementProxy;

/* JADX INFO: loaded from: classes8.dex */
public class XMLX509SKI extends SignatureElementProxy implements XMLX509DataContent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89092a;
    static Class b;

    static {
        Class clsA = b;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.keys.content.x509.XMLX509SKI");
            b = clsA;
        }
        f89092a = LogFactory.getLog(clsA.getName());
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
        return "X509SKI";
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof XMLX509SKI)) {
            return false;
        }
        try {
            return Arrays.equals(((XMLX509SKI) obj).a(), a());
        } catch (XMLSecurityException unused) {
            return false;
        }
    }

    public int hashCode() {
        int i2 = 17;
        try {
            for (byte b2 : a()) {
                i2 = b2 + (i2 * 31);
            }
        } catch (XMLSecurityException unused) {
        }
        return i2;
    }

    public byte[] a() {
        return n();
    }
}
