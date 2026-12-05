package org.jose4j.jwk;

import in.swiggy.android.mxn.feature.dineout.entityTile.ui.g;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jose4j.jwe.h;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class PublicJsonWebKey extends JsonWebKey {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PrivateKey f90232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f90233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f90234i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f90235j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f90236k;

    public PublicJsonWebKey(Map map) throws JoseException {
        super(map);
        if (map.containsKey("x5c")) {
            List<String> list = (List) map.get("x5c");
            this.f90233h = new ArrayList(list.size());
            g gVar = new g(24);
            for (String str : list) {
                try {
                    this.f90233h.add((X509Certificate) ((CertificateFactory) gVar.b).generateCertificate(new ByteArrayInputStream(new org.jose4j.base64url.internal.apache.commons.codec.binary.a(0, false, org.jose4j.base64url.internal.apache.commons.codec.binary.a.f90150f).b(str))));
                } catch (CertificateException e2) {
                    h.j("Unable to convert ", str, " value to X509Certificate: ", e2);
                    throw null;
                }
            }
        }
        this.f90234i = JsonWebKey.c("x5t", map);
        this.f90235j = JsonWebKey.c("x5t#S256", map);
        this.f90236k = JsonWebKey.c("x5u", map);
        f("x5c", "x5t#S256", "x5t", "x5u");
    }

    public static BigInteger k(String str, Map map, boolean z) {
        return new BigInteger(1, new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null).b(JsonWebKey.d(str, map, z)));
    }

    public static void l(LinkedHashMap linkedHashMap, String str, BigInteger bigInteger) {
        linkedHashMap.put(str, new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null).d(org.jose4j.keys.a.c(bigInteger)));
    }

    public static void m(LinkedHashMap linkedHashMap, String str, BigInteger bigInteger, int i2) {
        org.jose4j.base64url.internal.apache.commons.codec.binary.a aVar = new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null);
        byte[] bArrC = org.jose4j.keys.a.c(bigInteger);
        if (i2 > bArrC.length) {
            bArrC = org.jose4j.lang.a.b(new byte[i2 - bArrC.length], bArrC);
        }
        linkedHashMap.put(str, aVar.d(bArrC));
    }

    @Override // org.jose4j.jwk.JsonWebKey
    public final void a(LinkedHashMap linkedHashMap, JsonWebKey.OutputControlLevel outputControlLevel) {
        j(linkedHashMap);
        ArrayList arrayList = this.f90233h;
        if (arrayList != null) {
            new g(24);
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    arrayList2.add(new org.jose4j.base64url.internal.apache.commons.codec.binary.a(0, false, org.jose4j.base64url.internal.apache.commons.codec.binary.a.f90150f).d(((X509Certificate) it.next()).getEncoded()));
                } catch (CertificateEncodingException e2) {
                    kotlinx.io.a.l("Unexpected problem getting encoded certificate.", e2);
                    return;
                }
            }
            linkedHashMap.put("x5c", arrayList2);
        }
        JsonWebKey.e(this.f90234i, "x5t", linkedHashMap);
        JsonWebKey.e(this.f90235j, "x5t#S256", linkedHashMap);
        JsonWebKey.e(this.f90236k, "x5u", linkedHashMap);
        if (outputControlLevel == JsonWebKey.OutputControlLevel.INCLUDE_PRIVATE) {
            i(linkedHashMap);
        }
    }

    public final void h() {
        ArrayList arrayList = this.f90233h;
        X509Certificate x509Certificate = (arrayList == null || arrayList.isEmpty()) ? null : (X509Certificate) arrayList.get(0);
        if (x509Certificate == null || x509Certificate.getPublicKey().equals((PublicKey) this.f90228f)) {
            return;
        }
        h.i("The key in the first certificate MUST match the bare public key represented by other members of the JWK. Public key = ", (PublicKey) this.f90228f, " cert = ", x509Certificate);
    }

    public abstract void i(LinkedHashMap linkedHashMap);

    public abstract void j(LinkedHashMap linkedHashMap);
}
