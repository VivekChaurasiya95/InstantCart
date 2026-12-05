package com.swiggy.app.core.deviceid.lib.signalproviders.app;

import android.content.Context;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.swiggy.app.core.deviceid.lib.signals.app.g;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26609a;

    public b(Context context) {
        context.getClass();
        this.f26609a = context;
    }

    public final g a() {
        String installerPackageName;
        Context context = this.f26609a;
        PackageManager packageManager = context.getPackageManager();
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                InstallSourceInfo installSourceInfo = packageManager.getInstallSourceInfo(context.getPackageName());
                if (installSourceInfo == null || (installerPackageName = installSourceInfo.getInstallingPackageName()) == null) {
                    installerPackageName = packageManager.getInstallSourceInfo(context.getPackageName()).getInitiatingPackageName();
                }
            } else {
                installerPackageName = packageManager.getInstallerPackageName(context.getPackageName());
            }
        } catch (Exception unused) {
            installerPackageName = null;
        }
        return new g(installerPackageName);
    }
}
