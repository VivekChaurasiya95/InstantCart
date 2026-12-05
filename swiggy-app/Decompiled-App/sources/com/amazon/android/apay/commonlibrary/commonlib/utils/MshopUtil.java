package com.amazon.android.apay.commonlibrary.commonlib.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import androidx.browser.customtabs.d;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyper.constants.LogCategory;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateFactory;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: renamed from: com.amazon.android.apay.commonlibrary.commonlib.utils.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0007J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u0004J\u001b\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0002\u0010%J\u0010\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020\tH\u0007J\u0014\u0010(\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0002J\u0018\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001bH\u0002J\u0010\u0010+\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J \u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010\n\u001a\u00020\u000b2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010/R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/commonlib/utils/MshopUtil;", "", "()V", "DEBUG_BUILD_TYPE", "", "DEVO_FINGERPRINT", "PROD_FINGERPRINT", "callGetDetailsForInstrumentsUsingBoundService", "fetchMshopDetails", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/MshopPackageDetails;", LogCategory.CONTEXT, "Landroid/content/Context;", "getCertificateFromByteArray", "Ljava/security/cert/Certificate;", "certificateBytes", "", "getFingerprint", "algorithm", "data", "getMshopServiceInfo", "Landroid/content/pm/ServiceInfo;", "getMshopServiceIntent", "Landroid/content/Intent;", "getPackageManagerSignFlag", "", "getPackageSignatureInfo", "", "Landroid/content/pm/Signature;", "packageInfo", "Landroid/content/pm/PackageInfo;", "(Landroid/content/pm/PackageInfo;)[Landroid/content/pm/Signature;", "getSignatureFingerprint", "signature", "hashingAlgorithm", "isFingerprintValid", "", "signatures", "([Landroid/content/pm/Signature;)Z", "isMshopVersionCompatible", "mshopDetails", "toHexString", "validateFingerprintSignature", AnalyticsAttribute.APP_EXIT_FINGERPRINT_ATTRIBUTE, "validatePackageSignature", "validateResolvedListHasMShopService", "Landroid/content/pm/ResolveInfo;", "resolveInfoList", "", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MshopUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MshopUtil f14637a = new MshopUtil();

    /* JADX INFO: renamed from: com.amazon.android.apay.commonlibrary.commonlib.utils.b$a */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0005\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public final class a extends Lambda implements Function1<Byte, CharSequence> {
        public static final a b = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
        }
    }

    public static final d a(Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        context.getClass();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("in.amazon.mShop.android.shopping", 0);
            Objects.toString(packageInfo);
            String str5 = packageInfo.versionName;
            Integer numValueOf = null;
            List listSplit$default = str5 != null ? StringsKt__StringsKt.split$default(str5, new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null) : null;
            Integer numValueOf2 = (listSplit$default == null || (str4 = (String) listSplit$default.get(0)) == null) ? null : Integer.valueOf(Integer.parseInt(str4));
            Integer numValueOf3 = (listSplit$default == null || (str3 = (String) listSplit$default.get(1)) == null) ? null : Integer.valueOf(Integer.parseInt(str3));
            Integer numValueOf4 = (listSplit$default == null || (str2 = (String) listSplit$default.get(2)) == null) ? null : Integer.valueOf(Integer.parseInt(str2));
            if (listSplit$default != null && (str = (String) listSplit$default.get(3)) != null) {
                numValueOf = Integer.valueOf(Integer.parseInt(str));
            }
            return new d(true, numValueOf2, numValueOf3, numValueOf4, numValueOf);
        } catch (Exception unused) {
            return new d(false, (Integer) 0, (Integer) 0, (Integer) 0, (Integer) 0);
        }
    }

    public static String b(Signature signature) throws IOException, CertificateEncodingException {
        signature.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(signature.toByteArray());
        try {
            Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream);
            byteArrayInputStream.close();
            certificateGenerateCertificate.getClass();
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(certificateGenerateCertificate.getEncoded());
            if (bArrDigest != null) {
                return x.E(bArrDigest, "", a.b, 30);
            }
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.facebook.appevents.c.j(byteArrayInputStream, th);
                throw th2;
            }
        }
    }

    public static final boolean c(PackageInfo packageInfo) {
        Signature[] apkContentsSigners;
        boolean zEqualsIgnoreCase;
        packageInfo.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            apkContentsSigners = packageInfo.signingInfo.getApkContentsSigners();
            apkContentsSigners.getClass();
        } else {
            apkContentsSigners = packageInfo.signatures;
            apkContentsSigners.getClass();
        }
        if (apkContentsSigners.length != 1) {
            return false;
        }
        Signature signature = apkContentsSigners[0];
        f14637a.getClass();
        try {
            zEqualsIgnoreCase = "2f19adeb284eb36f7f07786152b9a1d14b21653203ad0b04ebbf9c73ab6d7625".equalsIgnoreCase(b(signature));
        } catch (Exception unused) {
            zEqualsIgnoreCase = false;
        }
        return zEqualsIgnoreCase;
    }
}
