package defpackage;

import android.content.Context;
import android.content.pm.Signature;
import android.os.Build;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f27416a;

    public final Signature[] a() {
        Context context = this.f27416a;
        Signature[] signatureArr = new Signature[0];
        try {
            return Build.VERSION.SDK_INT >= 28 ? context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo.getSigningCertificateHistory() : context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return signatureArr;
        }
    }
}
