package org.bouncycastle.crypto.util;

import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.nist.a;
import org.bouncycastle.asn1.sec.c;
import org.bouncycastle.asn1.sec.d;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECNamedDomainParameters;
import org.bouncycastle.math.ec.h;

/* JADX INFO: loaded from: classes8.dex */
public class SSHNamedCurves {
    private static final Map<String, k> oidMap = Collections.unmodifiableMap(new HashMap<String, k>() { // from class: org.bouncycastle.crypto.util.SSHNamedCurves.1
        {
            put("nistp256", d.G);
            put("nistp384", d.z);
            put("nistp521", d.A);
            put("nistk163", d.f89399a);
            put("nistp192", d.F);
            put("nistp224", d.y);
            put("nistk233", d.r);
            put("nistb233", d.s);
            put("nistk283", d.f89409l);
            put("nistk409", d.B);
            put("nistb409", d.C);
            put("nistt571", d.D);
        }
    });
    private static final Map<String, String> curveNameToSSHName = Collections.unmodifiableMap(new HashMap<String, String>() { // from class: org.bouncycastle.crypto.util.SSHNamedCurves.2
        {
            String[][] strArr = {new String[]{"secp256r1", "nistp256"}, new String[]{"secp384r1", "nistp384"}, new String[]{"secp521r1", "nistp521"}, new String[]{"sect163k1", "nistk163"}, new String[]{"secp192r1", "nistp192"}, new String[]{"secp224r1", "nistp224"}, new String[]{"sect233k1", "nistk233"}, new String[]{"sect233r1", "nistb233"}, new String[]{"sect283k1", "nistk283"}, new String[]{"sect409k1", "nistk409"}, new String[]{"sect409r1", "nistb409"}, new String[]{"sect571k1", "nistt571"}};
            for (int i2 = 0; i2 != 12; i2++) {
                String[] strArr2 = strArr[i2];
                put(strArr2[0], strArr2[1]);
            }
        }
    });
    private static HashMap<h, String> curveMap = new HashMap<h, String>() { // from class: org.bouncycastle.crypto.util.SSHNamedCurves.3
        {
            Enumeration names = CustomNamedCurves.getNames();
            while (names.hasMoreElements()) {
                String str = (String) names.nextElement();
                put(CustomNamedCurves.getByName(str).b, str);
            }
        }
    };
    private static final Map<k, String> oidToName = Collections.unmodifiableMap(new HashMap<k, String>() { // from class: org.bouncycastle.crypto.util.SSHNamedCurves.4
        {
            for (String str : SSHNamedCurves.oidMap.keySet()) {
                put(SSHNamedCurves.oidMap.get(str), str);
            }
        }
    });

    public static k getByName(String str) {
        return oidMap.get(str);
    }

    public static String getName(k kVar) {
        return oidToName.get(kVar);
    }

    public static String getNameForParameters(ECDomainParameters eCDomainParameters) {
        return eCDomainParameters instanceof ECNamedDomainParameters ? getName(((ECNamedDomainParameters) eCDomainParameters).getName()) : getNameForParameters(eCDomainParameters.getCurve());
    }

    public static org.bouncycastle.asn1.x9.h getParameters(String str) {
        k kVar = oidMap.get(org.bouncycastle.util.h.c(str));
        Hashtable hashtable = a.f89330a;
        return c.e(kVar);
    }

    public static String getNameForParameters(h hVar) {
        return curveNameToSSHName.get(curveMap.get(hVar));
    }

    public static org.bouncycastle.asn1.x9.h getParameters(k kVar) {
        Hashtable hashtable = a.f89330a;
        return c.e(kVar);
    }
}
