package com.bureau.base;

import android.content.Context;
import android.content.pm.PackageInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15667a;

    public a(Context context) {
        this.f15667a = context;
    }

    public final String a() {
        PackageInfo packageInfo;
        try {
            Context context = this.f15667a;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (Throwable unused) {
                packageInfo = null;
            }
            String str = packageInfo != null ? packageInfo.versionName : null;
            if (str == null) {
                str = "";
            }
            return str + "+" + (packageInfo != null ? Integer.valueOf(packageInfo.versionCode) : "");
        } catch (Throwable unused2) {
            return "";
        }
    }
}
