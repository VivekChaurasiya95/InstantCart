package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.nio.charset.Charset;
import java.security.Key;
import java.security.KeyStore;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f91090a;
    public KeyStore b;

    static {
        Deobfuscator$devicefingerprint$Release.getString(-26510388745603L);
        Deobfuscator$devicefingerprint$Release.getString(-26600583058819L);
        Deobfuscator$devicefingerprint$Release.getString(-26677892470147L);
        Deobfuscator$devicefingerprint$Release.getString(-26725137110403L);
        Deobfuscator$devicefingerprint$Release.getString(-26793856587139L);
        Deobfuscator$devicefingerprint$Release.getString(-26931295540611L);
        Deobfuscator$devicefingerprint$Release.getString(-27047259657603L);
    }

    public s1(Context context) {
        Deobfuscator$devicefingerprint$Release.getString(-21717205243267L);
        context.getClass();
        this.f91090a = context;
    }

    public static final SecretKey b(s1 s1Var) {
        try {
            KeyStore keyStore = KeyStore.getInstance(Deobfuscator$devicefingerprint$Release.getString(-23637055624579L));
            Deobfuscator$devicefingerprint$Release.getString(-23705775101315L);
            keyStore.getClass();
            s1Var.b = keyStore;
            keyStore.load(null);
            KeyStore keyStore2 = s1Var.b;
            if (keyStore2 == null) {
                Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-23868983858563L));
                throw null;
            }
            Key key = keyStore2.getKey(Deobfuscator$devicefingerprint$Release.getString(-23907638564227L), null);
            if (key instanceof SecretKey) {
                return (SecretKey) key;
            }
            return null;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return null;
        }
    }

    public static final void d(s1 s1Var) {
        try {
            KeyStore keyStore = KeyStore.getInstance(Deobfuscator$devicefingerprint$Release.getString(-21734385112451L));
            Deobfuscator$devicefingerprint$Release.getString(-21803104589187L);
            keyStore.getClass();
            s1Var.b = keyStore;
            keyStore.load(null);
            KeyStore keyStore2 = s1Var.b;
            if (keyStore2 == null) {
                Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-21966313346435L));
                throw null;
            }
            if (keyStore2.containsAlias(Deobfuscator$devicefingerprint$Release.getString(-22004968052099L))) {
                return;
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance(Deobfuscator$devicefingerprint$Release.getString(-22052212692355L), Deobfuscator$devicefingerprint$Release.getString(-22069392561539L));
            keyGenerator.init(new KeyGenParameterSpec.Builder(Deobfuscator$devicefingerprint$Release.getString(-22138112038275L), 3).setBlockModes(Deobfuscator$devicefingerprint$Release.getString(-22185356678531L)).setEncryptionPaddings(Deobfuscator$devicefingerprint$Release.getString(-22202536547715L)).setRandomizedEncryptionRequired(false).build());
            keyGenerator.generateKey();
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
        }
    }

    public final String a(Context context, String str) {
        Deobfuscator$devicefingerprint$Release.getString(-24281300718979L);
        context.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-24315660457347L);
        str.getClass();
        try {
            String string = context.getSharedPreferences(Deobfuscator$devicefingerprint$Release.getString(-24341430261123L), 0).getString(Deobfuscator$devicefingerprint$Release.getString(-24478869214595L), null);
            Cipher cipher = Cipher.getInstance(Deobfuscator$devicefingerprint$Release.getString(-24551883658627L));
            Deobfuscator$devicefingerprint$Release.getString(-24629193069955L);
            cipher.getClass();
            cipher.init(1, b(this), new GCMParameterSpec(128, Base64.decode(string, 0)));
            Charset charsetForName = Charset.forName(Deobfuscator$devicefingerprint$Release.getString(-24912660911491L));
            Deobfuscator$devicefingerprint$Release.getString(-24938430715267L);
            charsetForName.getClass();
            byte[] bytes = str.getBytes(charsetForName);
            Deobfuscator$devicefingerprint$Release.getString(-25028625028483L);
            bytes.getClass();
            return Base64.encodeToString(cipher.doFinal(bytes), 0);
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return null;
        }
    }

    public final void c() {
        Context context = this.f91090a;
        try {
            d(this);
            SharedPreferences sharedPreferences = context.getSharedPreferences(Deobfuscator$devicefingerprint$Release.getString(-26226920904067L), 0);
            if (sharedPreferences.getString(Deobfuscator$devicefingerprint$Release.getString(-26364359857539L), null) == null) {
                String strEncodeToString = Base64.encodeToString(new SecureRandom().generateSeed(12), 0);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(Deobfuscator$devicefingerprint$Release.getString(-26437374301571L), strEncodeToString);
                editorEdit.apply();
            }
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
        }
    }
}
