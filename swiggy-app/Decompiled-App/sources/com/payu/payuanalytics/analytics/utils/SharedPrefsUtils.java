package com.payu.payuanalytics.analytics.utils;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.hyper.constants.LogCategory;
import java.security.KeyStore;
import java.util.GregorianCalendar;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: renamed from: com.payu.payuanalytics.analytics.utils.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u001a\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004H\u0002J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0004J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\"\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0004J\u0018\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0004H\u0002J*\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/payu/payuanalytics/analytics/utils/SharedPrefsUtils;", "", "()V", "CIPHER_TRANSFORMATION", "", "ENCRYPTION_ALGORITHM", "KEYSTORE_PROVIDER_ANDROID_KEYSTORE", "mAlias", "createKeys", "Ljavax/crypto/SecretKey;", LogCategory.CONTEXT, "Landroid/content/Context;", "decrypt", "encryptedData", "deleteFromSharedPreferences", "", PayU3DS2Constants.KEY, HexAttribute.HEX_ATTR_FILENAME, "encrypt", "data", "getKeys", "getSharedPref", "Landroid/content/SharedPreferences;", "getStringFromSharedPreferences", "removeAllFromSharedPref", "prefName", "storeStringInSharedPreferences", "value", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class SharedPrefsUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final SharedPrefsUtils f25237a = new SharedPrefsUtils();

    public final String a(Context context, String str) {
        try {
            SecretKey secretKeyB = b(context);
            if (secretKeyB == null) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(x.t(str, "\n", "", false), 0);
            bArrDecode.getClass();
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(2, secretKeyB, new IvParameterSpec(u.j(0, bArrDecode, cipher.getBlockSize())));
            byte[] bArrDoFinal = cipher.doFinal(u.j(cipher.getBlockSize(), bArrDecode, bArrDecode.length));
            bArrDoFinal.getClass();
            return new String(bArrDoFinal, Charsets.UTF_8);
        } catch (Exception e2) {
            LogInstrumentation.d("b", Intrinsics.i(e2.getLocalizedMessage(), "decrypt:Exception"));
            return null;
        }
    }

    public final SecretKey b(Context context) {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyStore.Entry entry = keyStore.getEntry("PayUKeyAlias", null);
            KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
            SecretKey secretKey = secretKeyEntry == null ? null : secretKeyEntry.getSecretKey();
            return secretKey == null ? a(context) : secretKey;
        } catch (Exception e2) {
            LogInstrumentation.d("b", Intrinsics.i(e2.getLocalizedMessage(), "getKeys:Exception"));
            a(context);
            return null;
        }
    }

    public final SecretKey a(Context context) {
        try {
            new GregorianCalendar();
            new GregorianCalendar().add(1, 1);
            KeyGenerator keyGenerator = KeyGenerator.getInstance(CLConstants.AES_KEY_VAULT_KEY, "AndroidKeyStore");
            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("PayUKeyAlias", 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").build();
            keyGenParameterSpecBuild.getClass();
            keyGenerator.init(keyGenParameterSpecBuild);
            return keyGenerator.generateKey();
        } catch (Exception e2) {
            LogInstrumentation.d("b", Intrinsics.i(e2.getLocalizedMessage(), "createKey:Exception"));
            return null;
        }
    }
}
