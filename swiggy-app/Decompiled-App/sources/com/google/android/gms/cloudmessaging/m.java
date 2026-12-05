package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20561a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20562c = 0;

    public m(Context context) {
        this.f20561a = context;
    }

    public final synchronized int a() {
        PackageInfo packageInfoC;
        if (this.b == 0) {
            try {
                packageInfoC = com.google.android.gms.common.wrappers.c.a(this.f20561a).c(0, "com.google.android.gms");
            } catch (PackageManager.NameNotFoundException e2) {
                LogInstrumentation.w("Metadata", "Failed to find package ".concat(e2.toString()));
                packageInfoC = null;
            }
            if (packageInfoC != null) {
                this.b = packageInfoC.versionCode;
            }
        }
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050 A[Catch: all -> 0x002e, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0025, B:14:0x0030, B:16:0x0037, B:18:0x0049, B:26:0x006a, B:21:0x0050, B:23:0x0063, B:29:0x006e, B:33:0x007d), top: B:38:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    public final synchronized int b() {
        List<ResolveInfo> listQueryBroadcastReceivers;
        int i2 = this.f20562c;
        if (i2 != 0) {
            return i2;
        }
        Context context = this.f20561a;
        PackageManager packageManager = context.getPackageManager();
        if (((Context) com.google.android.gms.common.wrappers.c.a(context).f6878a).getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            LogInstrumentation.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i3 = 1;
        if (kotlin.jvm.internal.m.H()) {
            Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
            intent.setPackage("com.google.android.gms");
            listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers != null) {
            }
            LogInstrumentation.w("Metadata", "Failed to resolve IID implementation package, falling back");
            if (true != kotlin.jvm.internal.m.H()) {
                i3 = 2;
            }
            this.f20562c = i3;
            return i3;
        }
        Intent intent2 = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent2, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            Intent intent3 = new Intent("com.google.iid.TOKEN_REQUEST");
            intent3.setPackage("com.google.android.gms");
            listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent3, 0);
            if (listQueryBroadcastReceivers != null || listQueryBroadcastReceivers.isEmpty()) {
                LogInstrumentation.w("Metadata", "Failed to resolve IID implementation package, falling back");
                if (true != kotlin.jvm.internal.m.H()) {
                    i3 = 2;
                }
                this.f20562c = i3;
                return i3;
            }
            i3 = 2;
        }
        this.f20562c = i3;
        return i3;
    }
}
