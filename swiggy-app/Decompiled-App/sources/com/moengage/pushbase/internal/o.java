package com.moengage.pushbase.internal;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import androidx.appcompat.app.d0;
import com.moengage.core.internal.model.t;
import in.swiggy.android.network.interceptors.v;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static o f24705a;

    public static t b(Bundle bundle) {
        bundle.getClass();
        String string = bundle.getString("moe_app_id", null);
        if (string == null) {
            string = null;
        } else if (x.p(string, "_DEBUG", false)) {
            string = string.substring(0, StringsKt.R(string, "_DEBUG", 0, false, 6));
        }
        if (string == null) {
            return null;
        }
        return com.moengage.core.internal.q.b(string);
    }

    public static void e(Context context, t tVar, com.moengage.pushbase.model.d dVar, long j2) {
        context.getClass();
        tVar.getClass();
        l.c(context, tVar).e(dVar, j2);
    }

    public final void a(Context context) {
        context.getClass();
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new i(this, 29), 7);
            if (Build.VERSION.SDK_INT >= 26 && !d0.z(context, "moe_default_channel")) {
                Object systemService = context.getSystemService("notification");
                systemService.getClass();
                com.google.android.gms.common.b.b();
                NotificationChannel notificationChannelA = m.a();
                notificationChannelA.enableVibration(true);
                ((NotificationManager) systemService).createNotificationChannel(notificationChannelA);
            }
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new i(this, 29), 4);
        }
    }

    public final void c(Context context, Bundle bundle) {
        context.getClass();
        bundle.getClass();
        com.moengage.core.internal.j.c(context, bundle);
        in.swiggy.android.widget.grid.meals.view.di.a.B(bundle);
        com.moengage.core.internal.utils.d.t(bundle, "PushBase_9.5.0_PushHelper");
        t tVarB = b(bundle);
        if (tVarB == null) {
            com.google.android.play.core.appupdate.b.f22620c = com.moengage.core.internal.utils.d.p(context);
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, null, null, new i(this, 23), 6);
            v.H(new IllegalStateException("Push notification received but MoEngage SDK is not initialised"));
            return;
        }
        if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper()) || !com.moengage.core.internal.h.a(tVarB).f24509c.f24338a) {
            tVarB.c().e(new com.moengage.core.internal.executor.e("PUSH_BASE_PUSH_WORKER_TASK", false, new com.moengage.pushbase.activities.d(4, tVarB, context, bundle)));
        } else {
            l.b(tVarB).e(context, bundle);
        }
    }

    public final void d(Context context, Map map) {
        context.getClass();
        map.getClass();
        int i2 = 4;
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(4, null, new com.moengage.core.internal.data.userattributes.j(map, i2), new n(this, 7), 2);
            Bundle bundle = new Bundle();
            for (Map.Entry entry : map.entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
            c(context, bundle);
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new i(this, 22), 4);
        }
    }

    public final void f(Context context, String str) {
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new i(this, 26), 7);
            Map map = com.moengage.core.internal.q.b;
            map.getClass();
            for (t tVar : map.values()) {
                int iC = l.c(context, tVar).c();
                androidx.compose.ui.graphics.layer.a aVar = new androidx.compose.ui.graphics.layer.a(2);
                aVar.a(Build.VERSION.RELEASE, "os_version");
                aVar.a(str, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE);
                aVar.a(Integer.valueOf(iC), "request_count");
                com.moengage.core.internal.j.j(context, tVar, "MOE_NOTIFICATION_PERMISSION_REQUEST_ATTEMPTED", aVar);
            }
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new i(this, 27), 4);
        }
    }
}
