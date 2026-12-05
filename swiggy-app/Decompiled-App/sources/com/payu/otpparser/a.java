package com.payu.otpparser;

import android.app.Activity;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.internal.p001authapiphone.zzab;
import com.google.android.gms.tasks.Task;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ComponentActivity f25143a;
    public OtpParser b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SMSReceiver f25144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FragCallback f25145d;

    public final void a() {
        if (this.f25144c == null) {
            SMSReceiver sMSReceiver = new SMSReceiver();
            sMSReceiver.f25147a = this;
            this.f25144c = sMSReceiver;
            IntentFilter intentFilter = new IntentFilter("android.provider.Telephony.SMS_RECEIVED");
            intentFilter.setPriority(999);
            androidx.compose.ui.graphics.b.n(this.f25143a, this.f25144c, intentFilter, 2);
        }
    }

    public final void b() {
        SharedPreferences.Editor editorClear;
        ComponentActivity componentActivity = this.f25143a;
        componentActivity.getClass();
        if (androidx.compose.ui.graphics.b.a(componentActivity, "android.permission.RECEIVE_SMS") == 0) {
            b.a("registerSMSReceiver");
            a();
            return;
        }
        PackageManager packageManager = componentActivity.getPackageManager();
        packageManager.getClass();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(componentActivity.getPackageName(), 4096);
            packageInfo.getClass();
            String[] strArr = packageInfo.requestedPermissions;
            if (strArr != null && strArr.length != 0 && x.u(strArr, "android.permission.RECEIVE_SMS")) {
                boolean z = false;
                try {
                    try {
                        d.C();
                        SharedPreferences sharedPreferences = componentActivity.getSharedPreferences("OTP_PARSER_PREF", 0);
                        sharedPreferences.getClass();
                        String string = sharedPreferences.getString("android.permission.RECEIVE_SMS", "");
                        String strX = string == null ? null : d.x(string);
                        if (strX != null) {
                            z = Boolean.parseBoolean(strX);
                        }
                    } catch (Exception unused) {
                        d.C();
                        SharedPreferences sharedPreferences2 = componentActivity.getSharedPreferences("OTP_PARSER_PREF", 0);
                        sharedPreferences2.getClass();
                        SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                        if (editorEdit != null && (editorClear = editorEdit.clear()) != null) {
                            editorClear.apply();
                        }
                    }
                } catch (Exception unused2) {
                }
                if (!z || componentActivity.shouldShowRequestPermissionRationale("android.permission.RECEIVE_SMS")) {
                    b.a("requestPermissions");
                    androidx.core.app.d.v(componentActivity, new String[]{"android.permission.RECEIVE_SMS"}, 1003);
                    return;
                } else {
                    c();
                    b.a("startSmsUserConsent after dont ask again");
                    return;
                }
            }
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
        }
        b.a("startSmsUserConsent");
        c();
    }

    public final void c() {
        ComponentActivity componentActivity = this.f25143a;
        if (componentActivity == null || componentActivity.isFinishing() || componentActivity.isDestroyed()) {
            return;
        }
        try {
            Task<Void> taskStartSmsUserConsent = new zzab((Activity) componentActivity).startSmsUserConsent(null);
            if (taskStartSmsUserConsent == null) {
                return;
            }
            taskStartSmsUserConsent.g(new com.google.firebase.crashlytics.internal.concurrency.b(this, 3)).d(new com.google.android.exoplayer2.extractor.mp3.d(29));
        } catch (Exception unused) {
            b.a("Default Exception ");
        } catch (NoSuchMethodError unused2) {
            b.a("Runtime Exception: NoSuchMethodError ");
        }
    }

    public final void d() {
        SMSReceiver sMSReceiver = this.f25144c;
        if (sMSReceiver != null) {
            this.f25143a.unregisterReceiver(sMSReceiver);
            this.f25144c = null;
            b.a("unregisterReceiver");
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        b.a("onDestroy");
        d();
        this.f25143a.getLifecycle().removeObserver(this);
        this.b.lifeCycleOnDestroy();
    }
}
