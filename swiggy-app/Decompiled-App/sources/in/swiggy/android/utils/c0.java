package in.swiggy.android.utils;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.net.Network;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.StaticLayout;
import android.view.DisplayCutout;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static Handler b(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static Handler c(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static List d(DisplayCutout displayCutout) {
        return displayCutout.getBoundingRects();
    }

    public static long e(PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }

    public static Network f(JobParameters jobParameters) {
        return jobParameters.getNetwork();
    }

    public static int g(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    public static int h(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    public static int i(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    public static int j(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }

    public static final String k(Context context, String str) throws NoSuchAlgorithmException {
        byte[] byteArray;
        Signature[] signingCertificateHistory;
        context.getClass();
        str.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Signature signature = null;
        if (Build.VERSION.SDK_INT >= 28) {
            SigningInfo signingInfo = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo;
            if (signingInfo != null && signingInfo.hasMultipleSigners()) {
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                if (apkContentsSigners != null) {
                    signature = (Signature) kotlin.collections.x.C(0, apkContentsSigners);
                }
            } else if (signingInfo != null && (signingCertificateHistory = signingInfo.getSigningCertificateHistory()) != null) {
                signature = (Signature) kotlin.collections.x.C(0, signingCertificateHistory);
            }
        } else {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
            if (signatureArr != null) {
                signature = (Signature) kotlin.collections.x.C(0, signatureArr);
            }
        }
        if (signature == null || (byteArray = signature.toByteArray()) == null) {
            return "";
        }
        byte[] bArrDigest = messageDigest.digest(byteArray);
        bArrDigest.getClass();
        bArrDigest.getClass();
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[(bArrDigest.length * 3) - 1];
        int length = bArrDigest.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = bArrDigest[i2] & 255;
            int i4 = i2 * 3;
            cArr2[i4] = cArr[i3 / 16];
            cArr2[i4 + 1] = cArr[i3 % 16];
            if (i2 < bArrDigest.length - 1) {
                cArr2[i4 + 2] = ':';
            }
        }
        return new String(cArr2);
    }

    public static boolean l(Handler handler, androidx.camera.core.r rVar, long j2) {
        return handler.postDelayed(rVar, "retry_token", j2);
    }

    public static final void m(StaticLayout.Builder builder) {
        builder.setUseLineSpacingFromFallbacks(true);
    }

    public static final String n(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        messageDigest.update(bytes);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        StringBuilder sb = new StringBuilder(new BigInteger(1, bArrDigest).toString(16));
        while (sb.length() < 32) {
            sb.insert(0, '0');
        }
        return sb.toString();
    }
}
