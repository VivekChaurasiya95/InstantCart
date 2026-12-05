package in.juspay.airborne.utils;

import android.util.Base64;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J \u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\r0\f\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J+\u0010\u0017\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001cH\u0007¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lin/juspay/airborne/utils/OTAUtils;", "", "()V", "LOG_TAG", "", "sharedPool", "Ljava/util/concurrent/ThreadPoolExecutor;", "deleteRecursive", "", "fileOrDirectory", "Ljava/io/File;", "doAsync", "Ljava/util/concurrent/Future;", "V", "callable", "Ljava/util/concurrent/Callable;", "md5", "bytes", "", "runOnBackgroundThread", "", "task", "Ljava/lang/Runnable;", "validatePinning", "chain", "", "Ljava/security/cert/X509Certificate;", "validPins", "", "([Ljava/security/cert/X509Certificate;Ljava/util/Set;)Z", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class OTAUtils {

    @NotNull
    private static final String LOG_TAG = "OTAUtils";

    @NotNull
    public static final OTAUtils INSTANCE = new OTAUtils();

    @NotNull
    private static final ThreadPoolExecutor sharedPool = new ThreadPoolExecutor(6, 10, 5, TimeUnit.SECONDS, new LinkedBlockingQueue());

    private OTAUtils() {
    }

    public static final boolean deleteRecursive(@NotNull File fileOrDirectory) {
        fileOrDirectory.getClass();
        if (!fileOrDirectory.exists()) {
            return false;
        }
        if (fileOrDirectory.isDirectory()) {
            File[] fileArrListFiles = fileOrDirectory.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            for (File file : fileArrListFiles) {
                file.getClass();
                if (!deleteRecursive(file)) {
                    return false;
                }
            }
        }
        return fileOrDirectory.delete();
    }

    public static final String md5(@NotNull byte[] bytes) {
        bytes.getClass();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            bArrDigest.getClass();
            for (byte b : bArrDigest) {
                StringBuilder sb2 = new StringBuilder(Integer.toHexString(b & 255));
                while (sb2.length() < 2) {
                    sb2.insert(0, "0");
                }
                sb.append((CharSequence) sb2);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static final boolean validatePinning(@NotNull X509Certificate[] chain, @NotNull Set<String> validPins) throws CertificateException {
        chain.getClass();
        validPins.getClass();
        StringBuilder sb = new StringBuilder();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.getClass();
            if (chain.length <= 0) {
                LogInstrumentation.d(LOG_TAG, sb.toString());
                return true;
            }
            X509Certificate x509Certificate = chain[0];
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            messageDigest.update(encoded, 0, encoded.length);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 2);
            sb.append("    sha256/");
            sb.append(strEncodeToString);
            sb.append(" : ");
            sb.append(x509Certificate.getSubjectDN().toString());
            sb.append("\n");
            return !validPins.contains(strEncodeToString);
        } catch (NoSuchAlgorithmException unused) {
            throw new CertificateException("couldn't create digest");
        }
    }

    @NotNull
    public final <V> Future<V> doAsync(@NotNull Callable<V> callable) {
        callable.getClass();
        Future<V> futureSubmit = sharedPool.submit(callable);
        futureSubmit.getClass();
        return futureSubmit;
    }

    public final void runOnBackgroundThread(Runnable task) {
        sharedPool.execute(task);
    }
}
