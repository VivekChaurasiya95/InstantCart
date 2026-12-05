package com.google.android.gms.common;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.core.app.x;
import androidx.core.app.z;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.t;
import com.google.android.gms.common.internal.w;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.payload.PayloadController;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;

/* JADX INFO: loaded from: classes.dex */
public class c extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f20693c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f20694d = new c();

    public static AlertDialog g(Activity activity, int i2, w wVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i2 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(t.c(activity, i2));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strE = t.e(activity, i2);
        if (strE != null) {
            if (wVar == null) {
                wVar = null;
            }
            builder.setPositiveButton(strE, wVar);
        }
        String strA = t.a(activity, i2);
        if (strA != null) {
            builder.setTitle(strA);
        }
        LogInstrumentation.w("GoogleApiAvailability", androidx.camera.camera2.internal.l.i(i2, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void j(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof FragmentActivity) {
                SupportErrorDialogFragment.u1(alertDialog, onCancelListener).show(((FragmentActivity) activity).getSupportFragmentManager(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        ErrorDialogFragment.a(alertDialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    public final AlertDialog e(Activity activity, int i2, int i3, GoogleApiActivity googleApiActivity) {
        return g(activity, i2, w.b(activity, super.b(activity, i2, PayUAnalyticsConstant.PA_CT_DATA_PARAM), i3), googleApiActivity);
    }

    public final boolean f(int i2) {
        int i3 = e.f20708e;
        return i2 == 1 || i2 == 2 || i2 == 3 || i2 == 9;
    }

    public final void h(Activity activity, com.google.android.gms.common.api.internal.l lVar, int i2, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogG = g(activity, i2, w.c(lVar, super.b(activity, i2, PayUAnalyticsConstant.PA_CT_DATA_PARAM), 2), onCancelListener);
        if (alertDialogG == null) {
            return;
        }
        j(activity, alertDialogG, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void i(Context context, int i2, PendingIntent pendingIntent) {
        int i3;
        LogInstrumentation.w("GoogleApiAvailability", androidx.camera.camera2.internal.l.j(i2, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i2 == 18) {
            new h(this, context).sendEmptyMessageDelayed(1, PayloadController.PAYLOAD_REQUEUE_PERIOD_MS);
            return;
        }
        if (pendingIntent == null) {
            if (i2 == 6) {
                LogInstrumentation.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strB = t.b(context, i2);
        String strD = t.d(context, i2);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        c0.i(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        z zVar = new z(context);
        zVar.l();
        zVar.e(true);
        zVar.i(strB);
        x xVar = new x(0);
        xVar.f(strD);
        zVar.p(xVar);
        PackageManager packageManager = context.getPackageManager();
        if (com.google.android.gms.dynamite.f.f20937c == null) {
            com.google.android.gms.dynamite.f.f20937c = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        boolean zBooleanValue = com.google.android.gms.dynamite.f.f20937c.booleanValue();
        int i4 = R.drawable.stat_sys_warning;
        if (zBooleanValue) {
            int i5 = context.getApplicationInfo().icon;
            if (i5 != 0) {
                i4 = i5;
            }
            zVar.n(i4);
            zVar.m();
            if (com.google.android.gms.dynamite.f.y0(context)) {
                zVar.a(com.google.android.gms.base.a.common_full_open_on_phone, resources.getString(com.google.android.gms.base.b.common_open_on_phone), pendingIntent);
            } else {
                zVar.g(pendingIntent);
            }
        } else {
            zVar.n(R.drawable.stat_sys_warning);
            zVar.q(resources.getString(com.google.android.gms.base.b.common_google_play_services_notification_ticker));
            zVar.r(System.currentTimeMillis());
            zVar.g(pendingIntent);
            zVar.h(strD);
        }
        if (kotlin.jvm.internal.m.H()) {
            c0.k(kotlin.jvm.internal.m.H());
            synchronized (f20693c) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(com.google.android.gms.base.b.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(b.a(string));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            zVar.f();
        }
        Notification notificationB = zVar.b();
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            e.f20705a.set(false);
            i3 = 10436;
        } else {
            i3 = 39789;
        }
        notificationManager.notify(i3, notificationB);
    }
}
