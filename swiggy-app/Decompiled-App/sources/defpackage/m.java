package defpackage;

import android.content.Context;
import android.content.pm.InstallSourceInfo;
import android.os.Build;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import java.util.ArrayList;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f88776a;

    public final String a() {
        Context context = this.f88776a;
        try {
            if (Build.VERSION.SDK_INT < 30) {
                return context.getPackageManager().getInstallerPackageName(context.getPackageName());
            }
            InstallSourceInfo installSourceInfo = context.getPackageManager().getInstallSourceInfo(context.getPackageName());
            installSourceInfo.getClass();
            return installSourceInfo.getInstallingPackageName();
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return "";
        }
    }

    public final boolean b() {
        Context context = this.f88776a;
        try {
            ArrayList arrayList = new ArrayList(a0.j("com.android.vending", "com.google.android.feedback"));
            String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
            return installerPackageName != null && arrayList.contains(installerPackageName);
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }
}
