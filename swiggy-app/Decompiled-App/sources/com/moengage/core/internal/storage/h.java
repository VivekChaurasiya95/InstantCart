package com.moengage.core.internal.storage;

import android.content.Context;
import android.content.SharedPreferences;
import com.moengage.core.internal.model.t;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.play.core.integrity.d f24596a = new com.google.android.play.core.integrity.d(2);
    public static final Lazy b = LazyKt.lazy(new c(6));

    public static com.facebook.b a(Context context) {
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences("pref_moe_common", 0);
        sharedPreferences.getClass();
        return new com.facebook.b(sharedPreferences);
    }

    public static com.moengage.core.internal.model.database.a b(Context context, t tVar) {
        context.getClass();
        tVar.getClass();
        return (com.moengage.core.internal.model.database.a) f24596a.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.g(context, tVar, 5));
    }

    public static com.moengage.core.internal.storage.preference.c c(Context context, t tVar) {
        context.getClass();
        tVar.getClass();
        return tVar.b.g().f23932a.f23923a ? new io.ktor.client.plugins.api.c(com.facebook.appevents.cloudbridge.c.w(context, "pref_moe_encrypted"), "MoEngageSharedPrefKey") : new com.facebook.b(com.facebook.appevents.cloudbridge.c.w(context, "pref_moe"));
    }
}
