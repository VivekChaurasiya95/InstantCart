package com.moengage.core.internal.debugger.crashtracker;

import android.content.Context;
import android.os.Build;
import com.facebook.appevents.internal.e;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.utils.f;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.i;
import java.util.List;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.play.core.integrity.d f24075c = new com.google.android.play.core.integrity.d(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24076a;
    public final t b;

    public c(Context context, t tVar) {
        this.f24076a = context;
        this.b = tVar;
    }

    public static List a(String str, String str2) {
        str.getClass();
        str2.getClass();
        f fVar = new f(8);
        in.swiggy.android.feature.logout.a.S(fVar, "crashId", str);
        in.swiggy.android.feature.logout.a.S(fVar, "crashTime", str2);
        e.n();
        in.swiggy.android.feature.logout.a.S(fVar, "manufacturer", Build.MANUFACTURER);
        String str3 = Build.MODEL;
        str3.getClass();
        in.swiggy.android.feature.logout.a.S(fVar, "model", str3);
        in.swiggy.android.feature.logout.a.S(fVar, AnalyticsAttribute.APP_EXIT_APP_STATE_ATTRIBUTE, com.google.android.play.core.appupdate.b.b ? "foreground" : AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME);
        return z.c(new com.moengage.core.internal.model.logging.d("meta", fVar.b().toString()));
    }

    public final void b() {
        t tVar = this.b;
        try {
            g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.userattributes.f(this, 16), 7);
            tVar.c().c(new com.moengage.core.internal.executor.e("TAG_SYNC_CRASH_LOG", true, new i(this, 16)));
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.data.userattributes.f(this, 17), 4);
        }
    }
}
