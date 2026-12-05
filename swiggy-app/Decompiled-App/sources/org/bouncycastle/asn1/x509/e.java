package org.bouncycastle.asn1.x509;

import com.payu.threedsbase.constants.APIConstants;
import org.bouncycastle.asn1.k;

/* JADX INFO: loaded from: classes8.dex */
public interface e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f89458a;
    public static final k b;

    static {
        new k("2.5.4.3").s();
        new k("2.5.4.6").s();
        new k("2.5.4.7").s();
        new k("2.5.4.8").s();
        new k("2.5.4.10").s();
        new k("2.5.4.11").s();
        new k("2.5.4.20").s();
        new k("2.5.4.41").s();
        new k("2.5.4.97").s();
        f89458a = new k("1.3.14.3.2.26").s();
        new k("1.3.36.3.2.1").s();
        new k("1.3.36.3.3.1.2").s();
        b = new k("2.5.8.1.1").s();
        k kVar = new k("1.3.6.1.5.5.7");
        new k("6.30", kVar);
        new k("6.31", kVar);
        new k("6.32", kVar);
        new k("6.33", kVar);
        new k("1", kVar);
        new k("2.5.29");
        k kVar2 = new k("48", kVar);
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar2).s();
        new k("1", kVar2).s();
    }
}
