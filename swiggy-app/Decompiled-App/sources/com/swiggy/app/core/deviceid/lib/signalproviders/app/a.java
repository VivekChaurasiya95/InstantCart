package com.swiggy.app.core.deviceid.lib.signalproviders.app;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.swiggy.app.core.deviceid.lib.signals.app.d;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26608a;

    public a(Context context) {
        context.getClass();
        this.f26608a = context;
    }

    public final d a() throws PackageManager.NameNotFoundException {
        Context context = this.f26608a;
        PackageInfo packageInfo = context.getApplicationContext().getPackageManager().getPackageInfo(context.getPackageName(), 0);
        return new d(Build.VERSION.SDK_INT >= 28 ? (int) packageInfo.getLongVersionCode() : packageInfo.versionCode);
    }
}
