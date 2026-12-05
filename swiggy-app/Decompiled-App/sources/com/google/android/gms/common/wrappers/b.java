package com.google.android.gms.common.wrappers;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.view.textclassifier.TextClassification;
import androidx.core.app.a1;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.notificationkit.utils.f;
import in.swiggy.android.notificationkit.utils.g;
import in.swiggy.android.notificationkit.utils.h;
import in.swiggy.android.notificationkit.utils.i;
import kotlin.Result;
import kotlin.jvm.internal.m;
import kotlin.k;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f20905a;
    public static Boolean b;

    public static i a(DoDigitalMenuActivity doDigitalMenuActivity) {
        NotificationManager notificationManager;
        NotificationChannel notificationChannel;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33 && androidx.compose.ui.graphics.b.a(doDigitalMenuActivity, "android.permission.POST_NOTIFICATIONS") != 0) {
            return h.f60453a;
        }
        if (new a1(doDigitalMenuActivity.getApplicationContext()).b.areNotificationsEnabled()) {
            return (i2 >= 26 && (notificationManager = (NotificationManager) doDigitalMenuActivity.getApplicationContext().getSystemService(NotificationManager.class)) != null && (notificationChannel = notificationManager.getNotificationChannel("dm_live_notifications")) != null && notificationChannel.getImportance() == 0) ? g.b : f.f60450a;
        }
        return g.f60451a;
    }

    public static synchronized boolean b(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f20905a;
        if (context2 != null && (bool = b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        b = null;
        if (m.H()) {
            b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                b = Boolean.FALSE;
            }
        }
        f20905a = applicationContext;
        return b.booleanValue();
    }

    public static boolean c(Context context) {
        Object failure;
        context.getClass();
        try {
            k kVar = Result.b;
            Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            intent.addFlags(268435456);
            context.startActivity(intent);
            failure = Boolean.TRUE;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.l("LiveUpdatePerm", thA);
        }
        Boolean bool = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = bool;
        }
        return ((Boolean) failure).booleanValue();
    }

    public static void d(Context context, TextClassification textClassification) throws PendingIntent.CanceledException {
        String text = textClassification.getText();
        PendingIntent activity = PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592);
        if (Build.VERSION.SDK_INT >= 34) {
            androidx.camera.camera2.internal.compat.params.a.c(activity);
        } else {
            activity.send();
        }
    }

    public static final void e(View view, boolean z) {
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public static final void f(DlsTextView dlsTextView, boolean z) {
        dlsTextView.getClass();
        if (z) {
            Object systemService = dlsTextView.getContext().getSystemService("vibrator");
            Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
            if (vibrator == null || !vibrator.hasVibrator()) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createOneShot(200L, -1));
            } else {
                vibrator.vibrate(200L);
            }
        }
    }
}
