package in.swiggy.android.dataencryption;

import android.security.keystore.KeyGenParameterSpec;
import in.swiggy.android.dash.timeline.list.viewModel.f;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import javax.crypto.AEADBadTagException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f41381a;
    public final Lazy b;

    public d(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f41381a = LazyKt.lazy(new f(this));
        this.b = LazyKt.lazy(new c(bVar, 0));
    }

    public static SecretKey c() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(CLConstants.AES_KEY_VAULT_KEY, "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("secret", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setUserAuthenticationRequired(false).setRandomizedEncryptionRequired(true).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        secretKeyGenerateKey.getClass();
        return secretKeyGenerateKey;
    }

    public final byte[] a(byte[] bArr) {
        bArr.getClass();
        return f(Action.DECRYPT, new b(this, bArr, 1));
    }

    public final byte[] b(byte[] bArr) {
        bArr.getClass();
        return f(Action.ENCRYPT, new b(this, bArr, 0));
    }

    public final synchronized SecretKey d() {
        SecretKey secretKeyC;
        try {
            KeyStore.Entry entry = ((KeyStore) this.f41381a.getF87262a()).getEntry("secret", null);
            KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
            if (secretKeyEntry == null || (secretKeyC = secretKeyEntry.getSecretKey()) == null) {
                secretKeyC = c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return secretKeyC;
    }

    public final a e() {
        return (a) this.b.getF87262a();
    }

    public final byte[] f(Action action, Function0 function0) throws Exception {
        try {
            return (byte[]) function0.invoke();
        } catch (Exception e2) {
            if (e2 instanceof AEADBadTagException) {
                e().a(action, e2);
                throw e2;
            }
            if (!(e2 instanceof InvalidKeyException) && !(e2 instanceof UnrecoverableKeyException) && !(e2 instanceof IllegalBlockSizeException)) {
                e().b(action, e2);
                throw e2;
            }
            a aVarE = e();
            aVarE.getClass();
            action.getClass();
            in.swiggy.android.analytics.newrelic.b bVar = aVarE.f41377a;
            Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, action.getKey());
            String strF = q.a(e2.getClass()).f();
            if (strF == null) {
                strF = "Unknown";
            }
            bVar.a("user_data_key_recovery", p0.i(pair, new Pair("exception_type", strF), new Pair("phase", "attempt")));
            try {
                synchronized (this) {
                    ((KeyStore) this.f41381a.getF87262a()).deleteEntry("secret");
                    c();
                    try {
                        Object objInvoke = function0.invoke();
                        e().d(action);
                        return (byte[]) objInvoke;
                    } catch (Exception e3) {
                        if (e3 instanceof AEADBadTagException) {
                            e().a(action, e3);
                            throw e3;
                        }
                        e().c(action, e3);
                        e().b(action, e3);
                        throw e3;
                    }
                }
            } catch (Exception e4) {
                e().c(action, e4);
                e().b(action, e4);
                throw e4;
            }
        }
    }
}
