package com.moengage.core.internal;

import android.content.Context;
import com.moengage.core.internal.model.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.play.core.integrity.d f24118a = new com.google.android.play.core.integrity.d(2);
    public static final com.google.android.play.core.integrity.d b = new com.google.android.play.core.integrity.d(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.play.core.integrity.d f24119c = new com.google.android.play.core.integrity.d(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.play.core.integrity.d f24120d = new com.google.android.play.core.integrity.d(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.play.core.integrity.d f24121e = new com.google.android.play.core.integrity.d(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.play.core.integrity.d f24122f = new com.google.android.play.core.integrity.d(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.play.core.integrity.d f24123g = new com.google.android.play.core.integrity.d(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.android.play.core.integrity.d f24124h = new com.google.android.play.core.integrity.d(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.android.play.core.integrity.d f24125i = new com.google.android.play.core.integrity.d(2);

    public static com.moengage.core.internal.repository.b a(t tVar) {
        tVar.getClass();
        return (com.moengage.core.internal.repository.b) f24120d.f(tVar.f24462a.f24344a, new com.moengage.campaigns.core.internal.ulink.e(20));
    }

    public static com.moengage.core.internal.storage.a b(t tVar) {
        tVar.getClass();
        return (com.moengage.core.internal.storage.a) b.f(tVar.f24462a.f24344a, new com.moengage.campaigns.core.internal.ulink.e(21));
    }

    public static f c(t tVar) {
        tVar.getClass();
        return (f) f24118a.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.a(tVar, 2));
    }

    public static com.moengage.core.internal.logger.k d(Context context, t tVar) {
        context.getClass();
        tVar.getClass();
        return (com.moengage.core.internal.logger.k) f24124h.f(tVar.f24462a.f24344a, new g(context, tVar, 0));
    }

    public static com.moengage.core.internal.data.reports.m e(t tVar) {
        tVar.getClass();
        return (com.moengage.core.internal.data.reports.m) f24121e.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.a(tVar, 3));
    }

    public static com.moengage.core.internal.repository.c f(Context context, t tVar) {
        context.getClass();
        tVar.getClass();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return (com.moengage.core.internal.repository.c) f24119c.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.g(tVar, context, 2));
    }

    public static void g(String str) {
        str.getClass();
        f24118a.m(str);
        b.m(str);
        f24119c.m(str);
        f24120d.m(str);
        f24121e.m(str);
        f24122f.m(str);
        f24123g.m(str);
        f24125i.m(str);
        f24124h.m(str);
    }
}
