package in.org.npci.commonlibrary;

import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import org.npci.upi.security.pinactivitycomponent.q;

/* JADX INFO: loaded from: classes5.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Certificate f27798a;

    static {
        try {
            f27798a = e.a("signer.crt");
        } catch (CertificateException e2) {
            q.a("commonLibrary", e2);
        }
    }

    public static PublicKey a() {
        Certificate certificate = f27798a;
        if (certificate != null) {
            return certificate.getPublicKey();
        }
        return null;
    }
}
