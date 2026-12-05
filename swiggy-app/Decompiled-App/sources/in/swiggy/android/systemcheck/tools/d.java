package in.swiggy.android.systemcheck.tools;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import in.swiggy.android.commons.utils.w;
import java.math.BigInteger;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.e;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.r;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends a {
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f66135c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(in.swiggy.android.analytics.newrelic.b bVar) {
        super(bVar);
        bVar.getClass();
        this.b = LazyKt.lazy(new c(0));
        this.f66135c = LazyKt.lazy(new c(1));
    }

    @Override // in.swiggy.android.systemcheck.tools.a
    public final boolean a() {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                byte[] bArr = new byte[32];
                ((SecureRandom) this.b.getF87262a()).nextBytes(bArr);
                KeyStore keyStore = (KeyStore) this.f66135c.getF87262a();
                if (keyStore.containsAlias("attest_key")) {
                    keyStore.deleteEntry("attest_key");
                }
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
                KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("attest_key", 12).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256").setAttestationChallenge(bArr).build();
                keyGenParameterSpecBuild.getClass();
                keyPairGenerator.initialize(keyGenParameterSpecBuild);
                keyPairGenerator.generateKeyPair();
                Certificate[] certificateChain = keyStore.getCertificateChain("attest_key");
                certificateChain.getClass();
                Object objX = x.x(certificateChain);
                objX.getClass();
                Boolean boolC = c((X509Certificate) objX, bArr);
                if (boolC != null) {
                    return boolC.booleanValue();
                }
            }
            return false;
        } catch (Exception e2) {
            w.l("HardwareStateTool", e2);
            return false;
        }
    }

    public final void b(int i2, Boolean bool, Integer num, int i3) {
        LinkedHashMap linkedHashMapI = p0.i(new Pair("is_platform_untrusted", Boolean.TRUE), new Pair("platform_check_signal", Integer.valueOf(i2)), new Pair("platform_security_level", Integer.valueOf(i3)));
        if (bool != null) {
            linkedHashMapI.put("platform_state_1", bool);
        }
        if (num != null) {
            linkedHashMapI.put("platform_state_2", Integer.valueOf(num.intValue()));
        }
        this.f66133a.a("system_health_monitor", linkedHashMapI);
    }

    public final Boolean c(X509Certificate x509Certificate, byte[] bArr) {
        int iIntValue;
        p pVarP;
        e eVar;
        boolean zE;
        try {
            byte[] extensionValue = x509Certificate.getExtensionValue("1.3.6.1.4.1.11129.2.1.17");
            if (extensionValue != null) {
                g gVar = new g(extensionValue);
                try {
                    n nVarQ = gVar.q();
                    l lVar = nVarQ instanceof l ? (l) nVarQ : null;
                    gVar.close();
                    if (lVar != null) {
                        g gVar2 = new g(lVar.f89324a);
                        try {
                            n nVarQ2 = gVar2.q();
                            p pVar = nVarQ2 instanceof p ? (p) nVarQ2 : null;
                            gVar2.close();
                            if (pVar != null) {
                                org.bouncycastle.asn1.c cVarQ = pVar.q(4);
                                l lVar2 = cVarQ instanceof l ? (l) cVarQ : null;
                                if (lVar2 != null && Arrays.equals(lVar2.f89324a, bArr)) {
                                    org.bouncycastle.asn1.c cVarQ2 = pVar.q(1);
                                    e eVar2 = cVarQ2 instanceof e ? (e) cVarQ2 : null;
                                    if (eVar2 != null && (iIntValue = new BigInteger(eVar2.f89290a).intValue()) != 0) {
                                        org.bouncycastle.asn1.c cVarQ3 = pVar.q(7);
                                        p pVar2 = cVarQ3 instanceof p ? (p) cVarQ3 : null;
                                        if (pVar2 != null) {
                                            int size = pVar2.size();
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 >= size) {
                                                    pVarP = null;
                                                    break;
                                                }
                                                org.bouncycastle.asn1.c cVarQ4 = pVar2.q(i2);
                                                r rVar = cVarQ4 instanceof r ? (r) cVarQ4 : null;
                                                if (rVar != null && rVar.f89384a == 704) {
                                                    pVarP = p.p(rVar.f89385c.c());
                                                    break;
                                                }
                                                i2++;
                                            }
                                            if (pVarP != null) {
                                                if (pVarP.size() > 1 && !(zE = Intrinsics.e(org.bouncycastle.asn1.b.p(pVarP.q(1).c()), org.bouncycastle.asn1.b.f89263c))) {
                                                    b(1, Boolean.valueOf(zE), null, iIntValue);
                                                    return Boolean.TRUE;
                                                }
                                                if (pVarP.size() > 2) {
                                                    Object objC = pVarP.q(2).c();
                                                    if (objC == null || (objC instanceof e)) {
                                                        eVar = (e) objC;
                                                    } else {
                                                        if (objC instanceof byte[]) {
                                                            try {
                                                                eVar = (e) n.l((byte[]) objC);
                                                            } catch (Exception e2) {
                                                                org.apache.commons.io.file.d.n(e2, "encoding error in getInstance: ");
                                                                eVar = null;
                                                            }
                                                        } else {
                                                            com.google.gson.internal.c.t("illegal object in getInstance: ".concat(objC.getClass().getName()));
                                                        }
                                                        eVar = null;
                                                    }
                                                    eVar.getClass();
                                                    int iIntValue2 = new BigInteger(eVar.f89290a).intValue();
                                                    if (iIntValue2 != 0) {
                                                        b(2, null, Integer.valueOf(iIntValue2), iIntValue);
                                                        return Boolean.TRUE;
                                                    }
                                                }
                                                return Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                com.facebook.appevents.c.j(gVar2, th);
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        com.facebook.appevents.c.j(gVar, th3);
                        throw th4;
                    }
                }
            }
            return null;
        } catch (Exception e3) {
            w.l("HardwareStateTool", e3);
            return null;
        }
    }
}
