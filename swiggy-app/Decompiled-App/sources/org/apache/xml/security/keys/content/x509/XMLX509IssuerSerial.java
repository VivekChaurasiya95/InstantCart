package org.apache.xml.security.keys.content.x509;

import in.swiggy.android.dagger.j4;
import java.math.BigInteger;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.xml.security.utils.RFC2253Parser;
import org.apache.xml.security.utils.SignatureElementProxy;

/* JADX INFO: loaded from: classes8.dex */
public class XMLX509IssuerSerial extends SignatureElementProxy implements XMLX509DataContent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Log f89091a;
    static Class b;

    static {
        Class clsA = b;
        if (clsA == null) {
            clsA = a("org.apache.xml.security.keys.content.x509.XMLX509IssuerSerial");
            b = clsA;
        }
        f89091a = LogFactory.getLog(clsA.getName());
    }

    public BigInteger a() {
        String strB = b("X509SerialNumber", "http://www.w3.org/2000/09/xmldsig#");
        if (f89091a.isDebugEnabled()) {
            Log log = f89091a;
            StringBuffer stringBuffer = new StringBuffer("X509SerialNumber text: ");
            stringBuffer.append(strB);
            log.debug(stringBuffer.toString());
        }
        return new BigInteger(strB);
    }

    public String b() {
        return RFC2253Parser.a(b("X509IssuerName", "http://www.w3.org/2000/09/xmldsig#"));
    }

    @Override // org.apache.xml.security.utils.ElementProxy
    public String e() {
        return "X509IssuerSerial";
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof XMLX509IssuerSerial)) {
            return false;
        }
        XMLX509IssuerSerial xMLX509IssuerSerial = (XMLX509IssuerSerial) obj;
        return a().equals(xMLX509IssuerSerial.a()) && b().equals(xMLX509IssuerSerial.b());
    }

    public int hashCode() {
        return b().hashCode() + ((a().hashCode() + 527) * 31);
    }

    public static Class a(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw j4.m(e2);
        }
    }
}
